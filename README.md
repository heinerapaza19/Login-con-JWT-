# 🔐✨ Sistema de Usuarios con Spring Boot + JWT

Proyecto backend profesional desarrollado con **Spring Boot, Spring Security y JWT**, que permite autenticación segura, manejo de roles y protección de endpoints REST.

---

# 🚀 Tecnologías usadas

- ☕ Java 17+
- 🌱 Spring Boot
- 🔐 Spring Security
- 🪪 JWT (JSON Web Token)
- 🐬 MySQL
- 🧩 JPA / Hibernate
- 🧠 Lombok

---

# ⚡ Funcionalidades

✔ Registro de usuarios  
✔ Login con JWT  
✔ Autenticación con Bearer Token  
✔ 🔐 Roles (ROLE_ADMIN / ROLE_USER)  
✔ Protección de endpoints  
✔ API REST segura  

---

# 🧪 🔥 DEMO DE USO

---

## 📝 1. Registrar usuario

```http
POST http://localhost:8080/api/auth/register

📦 Body:

{
  "username": "admin",
  "password": "1234",
  "roles": ["ROLE_ADMIN"]
}
🔑 2. Login (obtener token)
POST http://localhost:8080/api/auth/login

📦 Body:

{
  "username": "admin",
  "password": "1234"
}

📤 Response:

{
  "message": "Login exitoso",
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
🛡️ 3. Usar token (API protegida)
GET http://localhost:8080/api/usuarios

📌 Header:

Authorization: Bearer TU_TOKEN
🔒 📌 Rutas del sistema
🟢 Públicas
📝 /api/auth/register → Registrar usuario
🔑 /api/auth/login → Login y obtener token
🔴 Protegidas
👤 /api/usuarios → Listar usuarios
🔍 /api/usuarios/{id} → Buscar usuario
✏️ /api/usuarios/{id} → Actualizar usuario
❌ /api/usuarios/{id} → Eliminar usuario
🧠 🔄 Flujo del sistema
Registro → Login → Token JWT → Acceso a rutas protegidas
👨‍💻 Autor

Desarrollado por Heiner Apaza 🚀
Proyecto educativo para aprender Spring Boot + JWT + Seguridad

⭐ Estado del proyecto

✔ Backend funcional
✔ JWT implementado
✔ Seguridad completa
✔ Listo para frontend (Angular / React)


---

# 💀🔥 LISTO CAUSA

✔ ya no está duplicado  
✔ ya está ordenado  
✔ ya está tipo portafolio real  
✔ ya parece proyecto de empresa  

---

Si quieres el siguiente nivel 🔥 te puedo hacer:

👉 :contentReference[oaicite:0]{index=0}  
👉 :contentReference[oaicite:1]{index=1}  
👉 o :contentReference[oaicite:2]{index=2}  

y ya quedas nivel dev full stack real 💀🚀
