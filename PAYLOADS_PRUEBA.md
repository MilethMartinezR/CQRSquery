# Payloads para Prueba de CQRS - Customer, Login y Order

## 1. CUSTOMER - Alta (Create)
**Tópico Kafka:** `add-customer-topic`
**Endpoint Producer (POST):** `/customers/create`

```json
{
  "document": "1001",
  "firstname": "Juan",
  "lastname": "Pérez",
  "address": "Calle 10 #100",
  "phone": "3001234567",
  "email": "juan.perez@mail.com",
  "password": "SecurePass123"
}
```

### Verificación en Consumer:
- **GET** `http://localhost:12080/allcustomers` → Verifica que el Customer esté guardado
- **GET** `http://localhost:12080/findcustomerbyid?id=1001` → Busca por documento
- **GET** `http://localhost:12080/alllogins` → Verifica que el Login se creó automáticamente

---

## 2. CUSTOMER - Actualización (Update)
**Tópico Kafka:** `update-customer-topic`
**Endpoint Producer (PUT):** `/customers/update`

```json
{
  "document": "1001",
  "firstname": "Juan Carlos",
  "lastname": "Pérez García",
  "address": "Calle 15 #200",
  "phone": "3009876543",
  "email": "juan.carlos@mail.com"
}
```

### Verificación:
- **GET** `http://localhost:12080/findcustomerbyid?id=1001` → Debe mostrar datos actualizados

---

## 3. CUSTOMER - Borrado (Delete)
**Tópico Kafka:** `delete-customer-topic`
**Endpoint Producer (DELETE):** `/customers/delete/{document}`

```json
{
  "document": "1001",
  "firstname": "Juan Carlos",
  "lastname": "Pérez García",
  "address": "Calle 15 #200",
  "phone": "3009876543",
  "email": "juan.carlos@mail.com"
}
```

### Verificación:
- **GET** `http://localhost:12080/allcustomers` → El Customer 1001 no debe aparecer

---

## 4. LOGIN - Alta (Create)
**Tópico Kafka:** `add-login-topic`
*Nota: Se crea automáticamente cuando se alta un Customer con password. Pero si quieres probarlo directamente:*

```json
{
  "document": "1002",
  "username": "carlos.lopez@mail.com",
  "password": "Pass456"
}
```

### Verificación:
- **GET** `http://localhost:12080/alllogins` → Verifica que el Login esté guardado
- **GET** `http://localhost:12080/findloginbyid?document=1002` → Busca por documento

---

## 5. LOGIN - Actualización (Update)
**Tópico Kafka:** `update-login-topic`

```json
{
  "document": "1002",
  "username": "carlos.updated@mail.com",
  "password": "NewPass789"
}
```

### Verificación:
- **GET** `http://localhost:12080/findloginbyid?document=1002` → Debe mostrar password actualizada

---

## 6. LOGIN - Borrado (Delete)
**Tópico Kafka:** `delete-login-topic`

```json
{
  "document": "1002",
  "username": "carlos.updated@mail.com",
  "password": "NewPass789"
}
```

### Verificación:
- **GET** `http://localhost:12080/alllogins` → El Login 1002 no debe aparecer

---

## 7. ORDER - Alta (Create)
**Tópico Kafka:** `add-order-topic`
**Endpoint Producer (POST):** `/orders/create`

```json
{
  "orderId": "ORD-2026-001",
  "customerDocument": "1001",
  "orderDate": "2026-04-26",
  "total": 150.50,
  "status": "PENDING"
}
```

### Verificación:
- **GET** `http://localhost:12080/allorders` → Verifica que la Order esté guardada
- **GET** `http://localhost:12080/findorderbyid?orderId=ORD-2026-001` → Busca por orderId

---

## 8. ORDER - Actualización (Update)
**Tópico Kafka:** `update-order-topic`
**Endpoint Producer (PUT):** `/orders/update`

```json
{
  "orderId": "ORD-2026-001",
  "customerDocument": "1001",
  "orderDate": "2026-04-26",
  "total": 175.75,
  "status": "SHIPPED"
}
```

### Verificación:
- **GET** `http://localhost:12080/findorderbyid?orderId=ORD-2026-001` → Debe mostrar total y status actualizados

---

## 9. ORDER - Borrado (Delete)
**Tópico Kafka:** `delete-order-topic`
**Endpoint Producer (DELETE):** `/orders/delete/{orderId}`

```json
{
  "orderId": "ORD-2026-001",
  "customerDocument": "1001",
  "orderDate": "2026-04-26",
  "total": 175.75,
  "status": "SHIPPED"
}
```

### Verificación:
- **GET** `http://localhost:12080/allorders` → La Order ORD-2026-001 no debe aparecer

---

## Flujo de Prueba Completo Recomendado

1. **Levanta ambos microservicios:**
   - Producer en puerto 8080 (asumiendo)
   - Consumer en puerto 12080

2. **Prueba Customer + Login Automático:**
   - POST /customers/create con payload #1
   - GET /allcustomers
   - GET /alllogins (debe haber 1 login con el email del customer)

3. **Prueba Order:**
   - POST /orders/create con payload #7
   - GET /allorders
   - GET /findorderbyid?orderId=ORD-2026-001

4. **Prueba Actualización:**
   - PUT /customers/update con payload #2
   - GET /findcustomerbyid?id=1001 (verifica cambios)

5. **Prueba Borrado:**
   - DELETE /customers/delete/1001 con payload #3
   - GET /allcustomers (no debe aparecer el customer 1001)

---

## Notas Importantes

- Los payloads están configurados para que el consumer los reciba correctamente.
- El campo `password` en Customer es **CRÍTICO** para que se cree el Login automáticamente.
- En Login, se usa el `email` del Customer como `username`.
- En Order, `customerDocument` vincula la orden al cliente.
- Todos los JSON deben llegar sin doble serialización (StringSerializer en producer).
