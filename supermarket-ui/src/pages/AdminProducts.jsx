import { useState, useEffect } from "react";
import axios from "axios";

function AdminProducts() {
  const [products, setProducts] = useState([]);

  // ✅ Fetch products from backend
  const fetchProducts = async () => {
    try {
      const res = await axios.get(
        "http://localhost:8080/api/admin/products"
      );
      setProducts(res.data);
    } catch (error) {
      console.error("Error fetching products", error);
    }
  };

  // ✅ Run once when page loads
  useEffect(() => {
    fetchProducts();
  }, []);

  return (
    <div>
      <h2>Admin Products</h2>

      {products.length === 0 ? (
        <p>No products found</p>
      ) : (
        products.map((p) => (
          <div key={p.id}>
            {p.name} - ₹{p.price}
          </div>
        ))
      )}
    </div>
  );
}

export default AdminProducts;
