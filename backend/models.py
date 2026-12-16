from datetime import datetime, timezone
from sqlalchemy import Column, DateTime, ForeignKey, Integer, String, Text
from sqlalchemy.orm import relationship

from backend.database import Base


def utcnow() -> datetime:
    return datetime.now(timezone.utc)


class Product(Base):
    """Store product catalog items."""

    __tablename__ = "products"

    id = Column(Integer, primary_key=True, index=True)
    id_kategori = Column(Integer, nullable=False, default=1)
    nama = Column(String(200), nullable=False, index=True)
    harga = Column(Integer, nullable=False)
    stok = Column(Integer, nullable=False, default=0)
    deskripsi = Column(Text, nullable=False, default="")
    created_at = Column(DateTime(timezone=True), default=utcnow)


class Order(Base):
    """Store customer orders."""

    __tablename__ = "orders"

    id = Column(Integer, primary_key=True, index=True)
    nama_pelanggan = Column(String(150), nullable=False)
    no_hp = Column(String(30), nullable=False)
    alamat = Column(Text, nullable=False)
    catatan = Column(Text, nullable=True)
    total_harga = Column(Integer, nullable=False, default=0)
    status = Column(String(30), nullable=False, default="pending")
    created_at = Column(DateTime(timezone=True), default=utcnow)

    items = relationship("OrderItem", back_populates="order", cascade="all, delete-orphan")


class OrderItem(Base):
    """Store line items for each order."""

    __tablename__ = "order_items"

    id = Column(Integer, primary_key=True, index=True)
    order_id = Column(Integer, ForeignKey("orders.id", ondelete="CASCADE"), nullable=False)
    product_id = Column(Integer, ForeignKey("products.id"), nullable=False)
    nama_produk = Column(String(200), nullable=False)
    harga_satuan = Column(Integer, nullable=False)
    qty = Column(Integer, nullable=False)
    subtotal = Column(Integer, nullable=False)

    order = relationship("Order", back_populates="items")


class ChatMessage(Base):
    """Persist chat history and RAG source chunks per session."""

    __tablename__ = "chat_messages"

    id = Column(Integer, primary_key=True, index=True)
    session_id = Column(String(100), nullable=False, index=True)
    role = Column(String(20), nullable=False)  # "user" or "assistant"
    content = Column(Text, nullable=False)
    sumber_chunk_json = Column(Text, nullable=True)
    created_at = Column(DateTime(timezone=True), default=utcnow)
