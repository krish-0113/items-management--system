# Item Management REST API

A simple Java Spring Boot backend application for managing a collection of items.  
This project implements a RESTful API for CRUD operations with in-memory storage (ArrayList).

---

## **Features**

- Create an item
- Get a single item by ID
- Get all items
- Update an item
- Delete an item
- Input validation to ensure required fields are present

---

## **Technologies Used**

- Java 17+
- Spring Boot
- Maven
- Lombok
- In-memory data store (ArrayList)

---

## **Project Structure**

com.Item.management.ItemManagement
│
├── controller/ # REST controllers
├── service/ # Service interfaces
├── service/imple/ # Service implementations
├── dtos/ # Request and Response DTOs
├── entity/ # Item entity
├── exception/ # Custom exceptions
└── ItemManagementApplication.java


---

## **API Endpoints**

### Create Item
- **POST** `/items`
- **Body Example:**
```json
{
  "name": "Laptop",
  "description": "High-performance gaming laptop",
  "price": 1500.0
}
Response Example:

{
  "id": 1,
  "name": "Laptop",
  "description": "High-performance gaming laptop",
  "price": 1500.0
}
Get All Items
GET /items

Response Example:

[
  {
    "id": 1,
    "name": "Laptop",
    "description": "High-performance gaming laptop",
    "price": 1500.0
  }
]
Get Item by ID
GET /items/{id}

Update Item
PUT /items/{id}

Body Example:

{
  "name": "Gaming Laptop",
  "description": "Ultra high-performance laptop",
  "price": 1800.0
}
Delete Item
DELETE /items/{id}

How to Run Locally
Clone the repository:

git clone <your-repo-link>
Navigate to project folder:

cd ItemManagement
Build the project using Maven:

mvn clean install
Run the Spring Boot application:

mvn spring-boot:run
Open Postman or browser to test:

http://localhost:8080/items
Deployment
You can deploy the Spring Boot application using Heroku, Railway, or Render (free cloud hosting).

Example: Deploy on Railway
Go to Railway

Create a new project → Deploy from GitHub

Select your repository

Set the Java 17 environment

Deploy

Railway will give you a public URL like:

https://your-app-name.up.railway.app/items


./mvnw clean install
Start command:

java -jar target/ItemManagement-0.0.1-SNAPSHOT.jar
Deploy and get the public URL

Author
Krishna Maroti Jadhav
