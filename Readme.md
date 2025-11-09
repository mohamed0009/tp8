# TP8 - Spring REST API

A RESTful API for managing bank accounts (Comptes) built with Spring Boot, supporting both JSON and XML formats.

## Screenshots

### Application Overview
![Screenshot 1](images/image1.png)

### API Endpoints
![Screenshot 2](images/image2.png)

### Database Console
![Screenshot 3](images/image3.png)

### Swagger Documentation
![Screenshot 4](images/image4.png)

### JSON Response
![Screenshot 5](images/image5.png)

### XML Response
![Screenshot 6](images/image6.png)

### CRUD Operations
![Screenshot 7](images/image7.png)

### Testing
![Screenshot 8](images/image8.png)


## API Endpoints

### Base URL: `/banque`

| Method | Endpoint | Description | Consumes | Produces |
|--------|----------|-------------|----------|----------|
| GET | `/comptes` | Get all accounts | - | JSON, XML |
| GET | `/comptes/{id}` | Get account by ID | - | JSON, XML |
| POST | `/comptes` | Create new account | JSON, XML | JSON, XML |
| PUT | `/comptes/{id}` | Update account | JSON, XML | JSON, XML |
| DELETE | `/comptes/{id}` | Delete account | - | - |

## Project Structure

```
src/main/java/ma/rest/spring/
├── Application.java              # Main application entry point
├── controllers/
│   └── CompteController.java     # REST controller for accounts
├── entities/
│   ├── Compte.java               # Account entity
│   └── TypeCompte.java           # Account type enum
└── repositories/
    └── CompteRepository.java     # JPA repository
```




4. **Access the API**
   - API Base URL: `http://localhost:8080/banque`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - H2 Console: `http://localhost:8080/h2-console`

