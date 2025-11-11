# 🧩 CRUD App – React + Spring Boot + MySQL

Applicazione **full-stack** di esempio che realizza operazioni **CRUD** (Create, Read, Update, Delete) su entità _Person_ tramite un backend **Spring Boot** e un frontend **React**.
Il progetto è stato realizzato a scopo didattico, con particolare attenzione all’uso di **Docker e Docker Compose** per la gestione dell’intera infrastruttura.

---

## ⚙️ Backend (Spring Boot)

API REST sviluppata in **Java**, con le seguenti caratteristiche:

- **Spring Boot** e **Spring Web**
- **Spring Data JPA** e **JDBC Template** (entrambi utilizzati a scopo didattico per confrontare approcci diversi nella gestione dei dati)
- **MySQL** come database relazionale

### Configurazione Database

Nel file `src/main/resources/application.properties` è necessario inserire le proprie credenziali MySQL:

```properties
spring.datasource.username=tuo_username
spring.datasource.password=tua_password
```

---

## 💻 Frontend (React)

Frontend sviluppato in **React + TypeScript**, con:

- **React Hooks** (`useState` e custom hook `usePersons`)
- **Tailwind CSS** per uno styling moderno e reattivo
- **Fetch API** per le chiamate HTTP verso il backend

---

## 🐳 Docker & Docker Compose

L’elemento principale dell’esercitazione è stata la containerizzazione completa dell’applicazione:

- **Docker** viene utilizzato per containerizzare sia il backend che il frontend
- **Docker Compose** gestisce l’avvio simultaneo dei servizi

---

## 🎯 Obiettivo

Progetto creato a scopo didattico per:

- Dimostrare l’integrazione **React ↔ Spring Boot ↔ MySQL**
- Confrontare due modalità di accesso ai dati in Spring: **Spring Data JPA** e **JDBC Template**
- Sperimentare la **containerizzazione completa** tramite **Docker e Docker Compose**, al fine di rendere l’infrastruttura facilmente replicabile e indipendente dall’ambiente locale
