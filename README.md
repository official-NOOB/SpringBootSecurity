# Spring Boot Security – Bank Application

This is a **Spring Boot application** demonstrating **Spring Security** with
role-based authentication and authorization using **form login**.

The project simulates basic **banking operations** like viewing offers,
checking balance, and approving loans based on user roles.

---

## 🚀 Technologies Used

- Java 21
- Spring Boot 4.x
- Spring Security 6
- Maven
- JSP (View Layer)
- Embedded Tomcat

---

## 🔐 Security Features

- Form-based authentication
- Role-based authorization
- Method-level security using `@PreAuthorize`
- Session management (max 2 sessions per user)
- Custom access denied page
- BCrypt password encoding

---

## 👥 User Roles & Access

| Role | Username | Access |
|----|---------|-------|
| CUSTOMER | raja | Home, Offers, Balance |
| MANAGER | rajesh | Home, Offers, Balance, Loan Approval |
| VISITOR | ramesh | Home only |

---

## 🌐 Application Endpoints

| URL | Access |
|----|-------|
| `/` | Public (Home Page) |
| `/offer` | Authenticated users |
| `/balance` | CUSTOMER, MANAGER |
| `/approve` | MANAGER only |
| `/denied` | Access denied page |

---

## 🧠 Security Configuration Highlights

- `SecurityFilterChain` (Lambda-based configuration)
- `@EnableMethodSecurity`
- `@PreAuthorize` for method-level security
- `hasAuthority()` and `hasAnyAuthority()` usage

---

## 🏗️ Project Structure

