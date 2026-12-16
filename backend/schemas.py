from datetime import datetime
from typing import List, Optional
from pydantic import BaseModel, ConfigDict, Field


class ProductBase(BaseModel):
    id_kategori: int = Field(default=1, ge=1)
    nama: str = Field(..., min_length=1, max_length=200)
    harga: int = Field(..., ge=0)
    stok: int = Field(default=0, ge=0)
    deskripsi: str = Field(default="")


class ProductCreate(ProductBase):
    pass


class ProductUpdate(BaseModel):
    id_kategori: Optional[int] = Field(default=None, ge=1)
    nama: Optional[str] = Field(default=None, min_length=1, max_length=200)
    harga: Optional[int] = Field(default=None, ge=0)
    stok: Optional[int] = Field(default=None, ge=0)
    deskripsi: Optional[str] = None


class ProductOut(ProductBase):
    model_config = ConfigDict(from_attributes=True)

    id: int
    created_at: datetime


class OrderItemCreate(BaseModel):
    product_id: int = Field(..., ge=1)
    qty: int = Field(..., ge=1)


class OrderCreate(BaseModel):
    nama_pelanggan: str = Field(..., min_length=1, max_length=150)
    no_hp: str = Field(..., min_length=5, max_length=30)
    alamat: str = Field(..., min_length=3)
    catatan: Optional[str] = None
    items: List[OrderItemCreate] = Field(..., min_length=1)


class OrderStatusUpdate(BaseModel):
    status: str = Field(..., pattern="^(pending|confirmed|shipped|completed|cancelled)$")


class OrderItemOut(BaseModel):
    model_config = ConfigDict(from_attributes=True)

    id: int
    product_id: int
    nama_produk: str
    harga_satuan: int
    qty: int
    subtotal: int


class OrderOut(BaseModel):
    model_config = ConfigDict(from_attributes=True)

    id: int
    nama_pelanggan: str
    no_hp: str
    alamat: str
    catatan: Optional[str]
    total_harga: int
    status: str
    created_at: datetime
    items: List[OrderItemOut]


class ChatRequest(BaseModel):
    question: str = Field(..., min_length=1)
    session_id: str = Field(default="default", min_length=1, max_length=100)
    top_k: int = Field(default=3, ge=1, le=10)


class ChunkSourceOut(BaseModel):
    id_vektor: str
    tipe_sumber: str
    id_produk: Optional[int] = None
    id_faq: Optional[int] = None
    skor_similarity: float


class ChatResponse(BaseModel):
    session_id: str
    jawaban: str
    sumber_chunk: List[ChunkSourceOut]


class ChatMessageOut(BaseModel):
    model_config = ConfigDict(from_attributes=True)

    id: int
    session_id: str
    role: str
    content: str
    sumber_chunk: Optional[List[ChunkSourceOut]] = None
    created_at: datetime
