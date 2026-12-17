# eStore

A full-stack product catalog and shopping app. The React frontend connects to a Spring Boot REST API backed by MySQL. The API supports product management, image uploads, and product search.

## Tech stack

- **Frontend:** React, Vite, Bootstrap
- **Backend:** Java 17+, Spring Boot, Spring Data JPA
- **Database:** MySQL

## Prerequisites

- Node.js and npm
- JDK 17 or 21
- MySQL Server

## Set up the database

Create a database for the app using MySQL:

```sql
CREATE DATABASE IF NOT EXISTS estore_demo;
```

Have a MySQL user and password ready that can access this database.

## Install dependencies

From the project root, install the root runner and frontend dependencies once:

```powershell
npm install
npm install --prefix frontend
```

## Run the frontend and backend

In PowerShell, from the project root, set your database connection details and start both services:

```powershell
$env:SPRING_DATASOURCE_URL = 'jdbc:mysql://127.0.0.1:3306/estore_demo'
$env:SPRING_DATASOURCE_USERNAME = '<mysql-user>'
$env:SPRING_DATASOURCE_PASSWORD = '<mysql-password>'
npm run dev
```

Keep the terminal open while using the app. Open **http://localhost:5173** for the frontend; the backend API runs at **http://localhost:8080**. Press `Ctrl+C` to stop both services.

The database server must be running before you start the app. The environment variables above apply only to the current PowerShell session.

## API endpoints

All endpoints are served under `/api`.

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/products` | List products |
| `GET` | `/product/{id}` | Get a product |
| `POST` | `/product` | Create a product with an image |
| `PUT` | `/product/{id}` | Update a product and image |
| `DELETE` | `/product/{id}` | Delete a product |
| `GET` | `/product/{id}/image` | Get a product image |
| `GET` | `/products/search?keyword={term}` | Search products |

For example, after starting the backend:

```powershell
curl.exe http://localhost:8080/api/products
curl.exe "http://localhost:8080/api/products/search?keyword=keyboard"
```

## Project layout

```text
backend/
  eStore/       Spring Boot application and Maven wrapper
frontend/       React application
package.json    Root scripts for starting both services
```
