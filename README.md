# eStore Backend

My first Spring Boot project: a MySQL-backed product catalog API. It supports product CRUD, image uploads, and case-insensitive search across product names, descriptions, brands, and categories. The backend uses controller, service, and repository layers. The companion frontend was generated with Antigravity.

## Run the backend

Prerequisites: JDK 17 or 21 and a running MySQL server. Create a dedicated local schema with an account that has access to it:

```sql
CREATE DATABASE IF NOT EXISTS estore_demo;
```

From the repository root, run this in PowerShell, replacing the placeholders with your local MySQL credentials:

```powershell
cd .\eStore\eStore
$env:SPRING_DATASOURCE_URL = 'jdbc:mysql://127.0.0.1:3306/estore_demo'
$env:SPRING_DATASOURCE_USERNAME = '<mysql-user>'
$env:SPRING_DATASOURCE_PASSWORD = '<mysql-password>'
$env:SERVER_ADDRESS = '127.0.0.1'
$env:SERVER_PORT = '8081'
.\mvnw.cmd spring-boot:run
```

On macOS or Linux, export the same environment variables and run `./mvnw spring-boot:run`.

## Try the API

In a second terminal, run these read-only requests:

```powershell
curl.exe -i http://127.0.0.1:8081/api/products
curl.exe -i "http://127.0.0.1:8081/api/products/search?keyword=keyboard"
curl.exe -i http://127.0.0.1:8081/api/product/999999
```

With an empty schema, the first two return `200 OK` with `[]`. The last returns `404 Not Found` for a product ID that doesn’t exist.
