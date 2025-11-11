# 🧩 CRUD App – React + Spring Boot + MySQL

Applicazione **full-stack** di esempio che realizza operazioni **CRUD** (Create, Read, Update, Delete) su entità _Person_ tramite un backend **Spring Boot** e un frontend **React**.

---

## ⚙️ Backend (Spring Boot)

API REST sviluppata in **Java** con:

- **Spring Boot**, **Spring Web**
- **Spring Data JPA** e **JDBC Template** (entrambi usati a scopo didattico)
- **MySQL** come database relazionale

### Configurazione Database

Nel file `src/main/resources/application.properties` inserire le proprie credenziali MySQL:

```properties
spring.datasource.username=tuo_username
spring.datasource.password=tua_password
```

## 💻 Frontend (React)

Frontend sviluppato in **React + TypeScript**, con:

- **React Hooks** (`useState`, custom hook `usePersons`)
- **Tailwind CSS** per lo stile
- **Fetch** per le chiamate HTTP

## 🎯 Obiettivo

Progetto creato per esercitazione:
dimostrare un’integrazione **React ↔ Spring Boot ↔ MySQL**, confrontando **Spring Data JPA** e **JDBC Template** nella gestione dei dati.
# react-java-crud-project-person
