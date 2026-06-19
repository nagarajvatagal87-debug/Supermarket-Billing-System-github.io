import { useEffect, useState } from "react";
import axios from "axios";
function AdminDashboard() {
  const [productCount, setProductCount] = useState(0);

  useEffect(() => {
    axios
      .get("http://localhost:8080/api/admin/products")
      .then((res) => {
        setProductCount(res.data.length);
      })
      .catch((err) => {
        console.error("Error fetching products", err);
      });
  }, []);

  return (
    <>
      <Navbar />

      <div style={{ padding: "20px" }}>
        <h1>Admin Dashboard</h1>

        <div style={cardStyle}>
          <h3>Total Products</h3>
          <p>{productCount}</p>
        </div>
      </div>
    </>
  );
}

const cardStyle = {
  marginTop: "20px",
  padding: "20px",
  width: "200px",
  border: "1px solid #ccc",
  borderRadius: "8px",
  textAlign: "center",
};

export default AdminDashboard;
