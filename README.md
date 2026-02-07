# Item Management System 🛒

A simple **Spring Boot REST API** for managing items with full **CRUD operations**.  
This project demonstrates clean RESTful design using Spring Boot, Maven, and JSON-based APIs.

---

## 🚀 Features

- Create a new item
- Retrieve all items
- Get item by ID
- Update item details
- Delete an item
- RESTful API design
- Easy to test using Postman

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Maven
- REST API
- JSON

---

## 📌 API Endpoints

### ➕ Create Item
**POST** `/items`

**Request Body**
```json
{
  "name": "Laptop",
  "description": "High-performance gaming laptop",
  "price": 1500.0
}
Response

{
  "id": 1,
  "name": "Laptop",
  "description": "High-performance gaming laptop",
  "price": 1500.0
}
📄 Get All Items
GET /items

Response

[
  {
    "id": 1,
    "name": "Laptop",
    "description": "High-performance gaming laptop",
    "price": 1500.0
  }
]
🔍 Get Item by ID
GET /items/{id}

✏️ Update Item
PUT /items/{id}

Request Body

{
  "name": "Gaming Laptop",
  "description": "Ultra high-performance laptop",
  "price": 1800.0
}
❌ Delete Item
DELETE /items/{id}

▶️ How to Run Locally
1️⃣ Clone the repository
git clone <your-repo-link>
2️⃣ Navigate to project directory
cd ItemManagement
3️⃣ Build the project
mvn clean install
4️⃣ Run the application
mvn spring-boot:run
5️⃣ Test the API
Open browser or Postman:

http://localhost:8080/items
☁️ Deployment
You can deploy this Spring Boot application on:

Railway

Render

Heroku

🚆 Example: Deploy on Railway
Go to Railway

Create a new project → Deploy from GitHub

Select your repository

Set Java 17 environment

Deploy 🚀

Railway will provide a public URL like:

[https://your-app-name.up.railway.app/items](https://items-management-system-production.up.railway.app/)
⚙️ Build Commands (Production)
./mvnw clean install
Start Command

java -jar target/ItemManagement-0.0.1-SNAPSHOT.jar
👨‍💻 Author
Krishna Maroti Jadhav
Java | Spring Boot | Full Stack Developer
