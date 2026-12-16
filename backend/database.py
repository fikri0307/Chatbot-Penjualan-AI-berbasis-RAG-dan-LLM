import os
import pandas as pd
from sqlalchemy import create_engine
from sqlalchemy.orm import declarative_base, sessionmaker

DATABASE_URL = os.getenv("DATABASE_URL", "sqlite:///./toko.db")

connect_args = {"check_same_thread": False} if DATABASE_URL.startswith("sqlite") else {}
engine = create_engine(DATABASE_URL, connect_args=connect_args)
SessionLocal = sessionmaker(autocommit=False, autoflush=False, bind=engine)
Base = declarative_base()


def get_db():
    """Provide a database session per request."""
    db = SessionLocal()
    try:
        yield db
    finally:
        db.close()


def seed_products_from_csv(csv_path: str = "data/katalog_produk.csv") -> None:
    """Seed initial products from CSV if the products table is empty."""
    from backend.models import Product

    if not os.path.exists(csv_path):
        return

    db = SessionLocal()
    try:
        if db.query(Product).first() is not None:
            return

        df = pd.read_csv(csv_path)
        for _, row in df.iterrows():
            product = Product(
                id=int(row["id_produk"]),
                id_kategori=int(row["id_kategori"]),
                nama=str(row["nama"]),
                harga=int(row["harga"]),
                stok=int(row["stok"]),
                deskripsi=str(row["deskripsi"]),
            )
            db.add(product)
        db.commit()
    finally:
        db.close()


def init_db() -> None:
    """Create database tables and seed initial catalog data."""
    import backend.models  # noqa: F401

    Base.metadata.create_all(bind=engine)
    seed_products_from_csv()
