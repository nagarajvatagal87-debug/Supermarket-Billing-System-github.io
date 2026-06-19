function Dashboard() {
  return (
    <div style={{ padding: "20px" }}>
      <h2>Dashboard</h2>

      <div style={{ display: "flex", gap: "20px", marginTop: "20px" }}>
        <div style={cardStyle}>
          <h3>Total Products</h3>
          <p>5</p>
        </div>

        <div style={cardStyle}>
          <h3>Total Bills</h3>
          <p>0</p>
        </div>

        <div style={cardStyle}>
          <h3>Total Sales</h3>
          <p>₹0</p>
        </div>
      </div>
    </div>
  );
}

const cardStyle = {
  border: "4px solid #ccc",
  padding: "29px",
  width: "200px",
  borderRadius: "9px",
};

export default Dashboard;
