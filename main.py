from contextlib import asynccontextmanager
from dotenv import load_dotenv
from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware

from backend.database import init_db
from backend.routers import chat, orders, products

load_dotenv()


@asynccontextmanager
async def lifespan(app: FastAPI):
    """Initialize database tables and seed catalog data on startup."""
    init_db()
    yield


app = FastAPI(
    title="API Chatbot Penjualan AI (RAG + LLM)",
    description="REST API Backend untuk katalog produk, pesanan, dan endpoint chat RAG.",
    version="1.0.0",
    lifespan=lifespan,
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

app.include_router(chat.router)
app.include_router(products.router)
app.include_router(orders.router)


@app.get("/", tags=["Health"])
def health_check():
    """Verify that the backend service is running."""
    return {"status": "ok", "service": "Chatbot Penjualan AI Backend"}
