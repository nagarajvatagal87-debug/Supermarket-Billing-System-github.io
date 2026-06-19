import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Login() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleLogin = (e) => {
  e.preventDefault();

  // ADMIN
  if (username === "admin" && password === "admin123") {
    localStorage.setItem("isLoggedIn", "true");
    localStorage.setItem("role", "ADMIN");
    navigate("/admin/dashboard");
  }

  // CASHIER
  else if (username === "cashier" && password === "cashier123") {
    localStorage.setItem("isLoggedIn", "true");
    localStorage.setItem("role", "CASHIER");
    navigate("/billing");
  }

  else {
    alert("Invalid credentials");
  }
};


  return (
    <div style={styles.container}>
      <div style={styles.card}>
      <h3 style={{ textAlign: "center", color: "#007bff" }}>
  Supermarket Billing System
</h3>

        <h2 style={styles.title}>Login</h2>

        <form  style={styles.form} onSubmit={handleLogin}>
          <input
            type="text"
            placeholder="Username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            style={styles.input}
          />

          <input
            type="password"
            placeholder="Password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            style={styles.input}
          />

          <button type="submit" style={styles.button}>
            Login
          </button>
        </form>
      </div>
    </div>
  );
}

/* ✅ STYLES — MUST BE OUTSIDE THE FUNCTION */
const styles = {
  container: {
    height: "100vh",
    width:"99vw",
    "box-sizing":"border-box",
  
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    background: "#f2f2f2",
  },
  card: {

    display:"flex",
    "flex-direction": "column",
    "flex-wrap":"no-wrap",
    
    alignItems:"center",
    justifyContent:"center",
    width:"25vw",
    padding:"10px",
    background: "#fff",
    borderRadius: "8px",
    boxShadow: "0 0 10px rgba(0,0,0,0.1)",
    
  },
  form:{
    margin:"auto",
    display:"flex",
    "flex-direction":"column",
    width:"100%",
    gap:"10px"
  },
  title: {
    textAlign: "center",
  },
  input: {
    width: "90%",
    padding: "8px",
    
    margin: "auto",
  },
  button: {
    width: "100%",
    padding: "10px",
    background: "blue",
    color: "#fff",
    border: "none",
    cursor: "pointer",
  },
};

export default Login;
