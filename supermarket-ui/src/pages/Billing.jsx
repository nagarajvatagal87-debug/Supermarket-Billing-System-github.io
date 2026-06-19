import { useEffect, useState } from "react";
import { getProducts } from "../services/api";
import "../index.css";

function Billing() {
  const [products, setProducts] = useState([]);
  
  const [cart, setCart] = useState([]);
  const [search, setSearch] = useState("");
  const [billId, setBillId] = useState("");

  useEffect(() => {
    getProducts().then((data) => setProducts(data));
  }, []);

  const addToCart = (product) => {
    const found = cart.find((item) => item.id === product.id);

    if (found) {
      setCart(
        cart.map((item) =>
          item.id === product.id
            ? { ...item, qty: item.qty + 1 }
            : item
        )
      );
    } else {
      setCart([...cart, { ...product, qty: 1 }]);
    }
  };

  const removeFromCart = (id) => {
    const updatedCart = cart.filter(item => item.id !== id);
    setCart(updatedCart);
  };

  const total = cart.reduce((sum, item) => sum + item.price * item.qty, 0);
  const gst = total * 0.05;
  const finalAmount = total + gst;

  const filteredProducts = products.filter((p) =>
    p.name.toLowerCase().includes(search.toLowerCase())
  );

  const handlePrint = () => {
    const newId = "BILL-" + Date.now();
    setBillId(newId);

    setTimeout(() => {
      window.print();
      setCart([]);
    }, 200);
  };

  return (
    <div className="main-layout">
      {/* PRODUCTS */}
      <div className="products">
        <h2>Products</h2>

        <input
          className="search-box"
          placeholder="Search product..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />

        {filteredProducts.map((product) => (
          <div className="product-item" key={product.id}>
            <span>
              {product.name} ₹{product.price}
            </span>
            <button className="add-btn" onClick={() => addToCart(product)}>
              Add
            </button>
          </div>
        ))}
      </div>

      {/* BILL */}
      <div className="bill-print">
        <h2>Supermarket Bill</h2>
        {billId && <p className="bill-id">Bill ID: {billId}</p>}

        {cart.length === 0 && <p>No items added</p>}

        {cart.map((item) => (
          <div className="cart-item" key={item.id}>
            <span>
              {item.name} × {item.qty} = ₹{item.price * item.qty}
            </span>
            <button
              className="remove-btn"
              onClick={() => removeFromCart(item.id)}
            >
              Remove
            </button>
          </div>
        ))}

        <hr />
        <p>Total: ₹{total}</p>
        <p>GST (5%): ₹{gst.toFixed(2)}</p>
        <h3>Final Amount: ₹{finalAmount.toFixed(2)}</h3>

        <button className="print-btn" onClick={handlePrint}>
          PRINT BILL
        </button>
      </div>
    </div>
  );
}

export default Billing;
