package com.example.supermarket_billing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class SupermarketBillingApplication {

    public static void main(String[] args) {
        SpringApplication.run(SupermarketBillingApplication.class, args);
        System.out.println("✅ Supermarket Billing System is running!");
        System.out.println("✅ API Base URL: http://localhost:8080");
        System.out.println("✅ Available Endpoints:");
        System.out.println("   - POST http://localhost:8080/api/auth/login");
        System.out.println("   - GET  http://localhost:8080/api/admin/products");
        System.out.println("   - POST http://localhost:8080/api/cashier/bill");
    }

    @GetMapping("/")
    public String home() {
        return """
               <!DOCTYPE html>
               <html>
               <head>
                   <title>Supermarket Billing System</title>
                   <style>
                       body {
                           font-family: Arial, sans-serif;
                           margin: 40px;
                           background-color: #f5f5f5;
                       }
                       .container {
                           max-width: 800px;
                           margin: 0 auto;
                           background: white;
                           padding: 30px;
                           border-radius: 10px;
                           box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                       }
                       h1 {
                           color: #2c3e50;
                       }
                       .endpoint {
                           background: #f8f9fa;
                           padding: 10px;
                           margin: 10px 0;
                           border-left: 4px solid #3498db;
                           font-family: monospace;
                       }
                       .user {
                           background: #e8f5e8;
                           padding: 15px;
                           border-radius: 5px;
                           margin: 20px 0;
                       }
                   </style>
               </head>
               <body>
                   <div class="container">
                       <h1>✅ Supermarket Billing System Backend</h1>
                       <p>Spring Boot application is running successfully!</p>
                       
                       <div class="user">
                           <h3>🔐 Predefined Login Credentials:</h3>
                           <p><strong>Admin:</strong> username: <code>admin</code>, password: <code>admin123</code></p>
                           <p><strong>Cashier1:</strong> username: <code>cashier1</code>, password: <code>cashier123</code></p>
                           <p><strong>Cashier2:</strong> username: <code>cashier2</code>, password: <code>cashier456</code></p>
                       </div>
                       
                       <h3>📋 API Endpoints:</h3>
                       
                       <h4>Authentication:</h4>
                       <div class="endpoint">POST /api/auth/login</div>
                       
                       <h4>Admin Endpoints:</h4>
                       <div class="endpoint">GET /api/admin/products</div>
                       <div class="endpoint">POST /api/admin/products</div>
                       <div class="endpoint">PUT /api/admin/products/{id}</div>
                       <div class="endpoint">DELETE /api/admin/products/{id}</div>
                       <div class="endpoint">GET /api/admin/sales</div>
                       <div class="endpoint">GET /api/admin/sales/total</div>
                       
                       <h4>Cashier Endpoints:</h4>
                       <div class="endpoint">GET /api/cashier/products</div>
                       <div class="endpoint">POST /api/cashier/bill</div>
                       
                       <h3>📝 How to Test:</h3>
                       <p>Use Postman, curl, or any API testing tool:</p>
                       <pre>
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
                       </pre>
                   </div>
               </body>
               </html>
               """;
    }
}
