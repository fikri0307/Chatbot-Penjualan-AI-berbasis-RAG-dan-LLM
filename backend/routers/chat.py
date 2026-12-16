import json
import os
from typing import List
from fastapi import APIRouter, Depends, HTTPException, status
from sqlalchemy.orm import Session

from backend.database import get_db
from backend.models import ChatMessage
from backend.schemas import ChatMessageOut, ChatRequest, ChatResponse

router = APIRouter(prefix="/api/chat", tags=["Chat"])


@router.post("", response_model=ChatResponse)
def post_chat(payload: ChatRequest, db: Session = Depends(get_db)):
    """Send a customer question to the RAG chatbot and persist the conversation."""
    if not os.getenv("GEMINI_API_KEY"):
        raise HTTPException(
            status_code=status.HTTP_503_SERVICE_UNAVAILABLE,
            detail="GEMINI_API_KEY belum diatur di file .env",
        )

    try:
        from rag.chatbot import get_answer
        hasil = get_answer(
            question=payload.question,
            session_id=payload.session_id,
            top_k=payload.top_k,
        )
    except Exception as exc:
        raise HTTPException(
            status_code=status.HTTP_500_INTERNAL_SERVER_ERROR,
            detail=f"Gagal memproses RAG chatbot: {exc}",
        ) from exc

    user_msg = ChatMessage(
        session_id=payload.session_id,
        role="user",
        content=payload.question,
    )
    bot_msg = ChatMessage(
        session_id=payload.session_id,
        role="assistant",
        content=hasil["jawaban"],
        sumber_chunk_json=json.dumps(hasil.get("sumber_chunk", [])),
    )
    db.add(user_msg)
    db.add(bot_msg)
    db.commit()

    return hasil


@router.get("/history/{session_id}", response_model=List[ChatMessageOut])
def get_chat_history(session_id: str, db: Session = Depends(get_db)):
    """Return persisted chat messages for a given session_id."""
    rows = (
        db.query(ChatMessage)
        .filter(ChatMessage.session_id == session_id)
        .order_by(ChatMessage.id.asc())
        .all()
    )

    result: List[ChatMessageOut] = []
    for row in rows:
        chunks = json.loads(row.sumber_chunk_json) if row.sumber_chunk_json else None
        result.append(
            ChatMessageOut(
                id=row.id,
                session_id=row.session_id,
                role=row.role,
                content=row.content,
                sumber_chunk=chunks,
                created_at=row.created_at,
            )
        )
    return result


@router.delete("/history/{session_id}", status_code=status.HTTP_204_NO_CONTENT)
def clear_chat_history(session_id: str, db: Session = Depends(get_db)):
    """Delete persisted chat history for a given session_id."""
    db.query(ChatMessage).filter(ChatMessage.session_id == session_id).delete()
    db.commit()
