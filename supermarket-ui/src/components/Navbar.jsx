import { Link, useNavigate } from "react-router-dom";

function Navbar() {
  const navigate = useNavigate();
  const isLoggedIn = localStorage.getItem("isLoggedIn");

  // 🔐 Hide navbar if not logged in
  if (!isLoggedIn) {
    return null;
  }

  const handleLogout = () => {
    localStorage.removeItem("isLoggedIn");
    navigate("/");
  };

  return (
    <nav style={{ padding: "10px", background: "pink", width:"100vw" , boxSizing:"border-box", display:"flex", alignItems:"center" , justifyContent:"space-between"}}>
     
     <h3 style={{background:"yellow",width:"50px",}}>Logo</h3>

      <ul style={{ listStyle: "none", display: "flex", gap: "20px" }}>
        <li>
          <Link to="/dashboard">Dashboard</Link>
        </li>
        <li>
          <Link to="/billing">Billing</Link>
        </li>
        <li>
          <button
  onClick={handleLogout}
  style={{
    backgroundColor: "#dc3545",
    color: "white",
    border: "none",
    padding: "6px 14px",
    borderRadius: "5px",
    cursor: "pointer",
  }}
>
  Logout
</button>

        </li>
      </ul>
    </nav>
  );
}

export default Navbar;
