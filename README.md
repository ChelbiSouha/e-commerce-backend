#  E-Commerce Backend (Spring Boot + MongoDB + JWT)

Simple backend API for an e-commerce app.

---

## Tech Stack

* Spring Boot
* Spring Security + JWT
* MongoDB
* Lombok

---

##  Run

```bash
mvn spring-boot:run
```

---

## ⚙ application.properties

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/ecommerce
app.jwt.secret=your-secret-key
app.jwt.expiration=86400000
```

---

##  Auth

| Method | Endpoint             |
| ------ | -------------------- |
| POST   | `/api/auth/register` |
| POST   | `/api/auth/login`    |
| GET    | `/api/auth/me`       |

---

## Products

| Method | Endpoint                      |
| ------ | ----------------------------- |
| GET    | `/api/products`               |
| GET    | `/api/products/{id}`          |
| GET    | `/api/categories`             |
| GET    | `/api/products/category/{id}` |

---

## Reviews

| Method | Endpoint                           |
| ------ | ---------------------------------- |
| GET    | `/api/reviews/product/{productId}` |
| POST   | `/api/reviews` *(Auth)*            |
| PUT    | `/api/reviews/{id}` *(Auth)*       |
| DELETE | `/api/reviews/{id}` *(Auth)*       |

---

## Cart

| Method | Endpoint                                |
| ------ | --------------------------------------- |
| GET    | `/api/cart/{userId}`                    |
| POST   | `/api/cart/{userId}/add`                |
| PUT    | `/api/cart/{userId}/update/{productId}` |
| DELETE | `/api/cart/{userId}/remove/{productId}` |

---


