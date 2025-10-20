```markdown
# Spring Boot CRUD sample (Item)

This is a minimal Spring Boot sample that demonstrates CRUD operations using:
- Spring Web
- Spring Data JPA
- H2 in-memory database

Package: com.skmehta2384.springbootsample

## Run locally

Requirements: JDK 17+, Maven

1. Build
   mvn clean package

2. Run
   mvn spring-boot:run
   or
   java -jar target/springBootSample-0.0.1-SNAPSHOT.jar

3. API
   - GET    /api/items         -> list items
   - GET    /api/items/{id}    -> get item
   - POST   /api/items         -> create item (JSON body)
   - PUT    /api/items/{id}    -> update item (JSON body)
   - DELETE /api/items/{id}    -> delete item

Example POST body:
{
  "name": "Sample item",
  "description": "A demo item"
}

4. H2 Console
   Access http://localhost:8080/h2-console
   JDBC URL: jdbc:h2:mem:testdb
   User: sa
   Password: (empty)

## Add to repository

Create a new branch, add the files from this sample, commit and push:

git checkout -b feature/spring-boot-crud
# copy files into repo
git add .
git commit -m "Add Spring Boot CRUD sample"
git push -u origin feature/spring-boot-crud

Then open a PR on GitHub.
```