from typing import List
from fastapi import APIRouter, Depends, HTTPException, status
from sqlalchemy.orm import Session, joinedload

from backend.database import get_db
from backend.models import Order, OrderItem, Product
from backend.schemas import OrderCreate, OrderOut, OrderStatusUpdate

router = APIRouter(prefix="/api/orders", tags=["Orders"])


@router.post("", response_model=OrderOut, status_code=status.HTTP_201_CREATED)
def create_order(payload: OrderCreate, db: Session = Depends(get_db)):
    """Create an order, validate stock, and deduct ordered quantities."""
    order_items: List[OrderItem] = []
    total_harga = 0

    for item in payload.items:
        product = db.query(Product).filter(Product.id == item.product_id).first()
        if not product:
            raise HTTPException(
                status_code=status.HTTP_404_NOT_FOUND,
                detail=f"Produk dengan id {item.product_id} tidak ditemukan",
            )
        if product.stok < item.qty:
            raise HTTPException(
                status_code=status.HTTP_400_BAD_REQUEST,
                detail=f"Stok '{product.nama}' tidak mencukupi (tersisa {product.stok})",
            )

        subtotal = product.harga * item.qty
        total_harga += subtotal
        product.stok -= item.qty

        order_items.append(
            OrderItem(
                product_id=product.id,
                nama_produk=product.nama,
                harga_satuan=product.harga,
                qty=item.qty,
                subtotal=subtotal,
            )
        )

    order = Order(
        nama_pelanggan=payload.nama_pelanggan,
        no_hp=payload.no_hp,
        alamat=payload.alamat,
        catatan=payload.catatan,
        total_harga=total_harga,
        items=order_items,
    )
    db.add(order)
    db.commit()
    db.refresh(order)
    return order


@router.get("", response_model=List[OrderOut])
def list_orders(db: Session = Depends(get_db)):
    """List all orders ordered from newest to oldest."""
    return (
        db.query(Order)
        .options(joinedload(Order.items))
        .order_by(Order.created_at.desc())
        .all()
    )


@router.get("/{order_id}", response_model=OrderOut)
def get_order(order_id: int, db: Session = Depends(get_db)):
    """Get a single order with its line items."""
    order = (
        db.query(Order)
        .options(joinedload(Order.items))
        .filter(Order.id == order_id)
        .first()
    )
    if not order:
        raise HTTPException(status_code=status.HTTP_404_NOT_FOUND, detail="Pesanan tidak ditemukan")
    return order


@router.patch("/{order_id}/status", response_model=OrderOut)
def update_order_status(order_id: int, payload: OrderStatusUpdate, db: Session = Depends(get_db)):
    """Update order status (pending/confirmed/shipped/completed/cancelled)."""
    order = (
        db.query(Order)
        .options(joinedload(Order.items))
        .filter(Order.id == order_id)
        .first()
    )
    if not order:
        raise HTTPException(status_code=status.HTTP_404_NOT_FOUND, detail="Pesanan tidak ditemukan")

    order.status = payload.status
    db.commit()
    db.refresh(order)
    return order
