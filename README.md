# Franquicias API

API REST construida con **Spring Boot**.

## Descripción del Proyecto

Este proyecto consiste en un sistema de gestión de franquicias donde:

- Las **franquicias** pueden tener múltiples **sucursales**
- Las **sucursales** pueden tener múltiples **productos**
- Cada producto tiene un nombre y una cantidad (stock) asociada a una sucursal específica

La API permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre estas entidades.

## Requisitos

- Docker
- Docker Compose
- Java 17
- (Opcional) Maven

## Levantar en local (primer paso)

Permite desplegar la aplicacion en un entorno local

Este comando levanta la aplicación y compila el API usando el profile `app`:

```bash
docker compoce --profile app up
```

Ingrese al http://localhost:8080

## Modo desarrollo

Para desarrollar, usa el profile `dev`. Este comando levanta la base de datos y phpMyAdmin:

```bash
docker compoce --profile dev up
```

Si necesitas ejecutar el API directamente en tu máquina:

```bash
./mvnw spring-boot:run
```

## Infraestructura (IaC)

En la carpeta `infra/` se encuentra infraestructura como código para **AWS CloudFormation**.  
Actualmente incluye el template `infra/db-stack.yml` para aprovisionar la base de datos.

### Docker

La aplicación se encuentra **dockerizada** para facilitar su **portabilidad** y ejecución consistente entre entornos.

## Como usar el API

Ingrese al http://localhost:8080

Ejemplos para usar el API

Para utilizar clientes puede usar postman o swagger

### Ejemplos

#### 1) Crear una nueva franquicia

**URL**

```text
POST http://localhost:8080/api/franquicias
```

**Body**

```json
{
  "nombre": "Franquicia Demo"
}
```

#### 2) Agregar nueva sucursal a una franquicia

**URL**

```text
POST http://localhost:8080/api/sucursales
```

**Body**

```json
{
  "nombre": "Sucursal Centro",
  "franquiciaId": 1
}
```

#### 3) Agregar un nuevo producto a una sucursal

**URL**

```text
POST http://localhost:8080/api/productos
```

**Body**

```json
{
  "nombre": "Producto Demo",
  "cantidad": 100,
  "sucursalId": 1
}
```

#### 4) Eliminar producto de una sucursal

**URL**

```text
DELETE http://localhost:8080/api/productos/{id}
```

**Ejemplo**

```text
DELETE http://localhost:8080/api/productos/1
```

#### 5) Modificar la cantidad de un producto

**URL**

```text
PUT http://localhost:8080/api/productos/{id}
```

**Body**

```json
{
  "nombre": "Producto Demo",
  "cantidad": 150,
  "sucursalId": 1
}
```

**Ejemplo**

```text
PUT http://localhost:8080/api/productos/1
```

#### 6) Actualizar el nombre de una franquicia

**URL**

```text
PUT http://localhost:8080/api/franquicias/{id}
```

**Body**

```json
{
  "nombre": "Franquicia Actualizada"
}
```

**Ejemplo**

```text
PUT http://localhost:8080/api/franquicias/1
```

#### 7) Actualizar el nombre de una sucursal

**URL**

```text
PUT http://localhost:8080/api/sucursales/{id}
```

**Body**

```json
{
  "nombre": "Sucursal Actualizada",
  "franquiciaId": 1
}
```

**Ejemplo**

```text
PUT http://localhost:8080/api/sucursales/1
```

#### 8) Actualizar el nombre de un producto

**URL**

```text
PUT http://localhost:8080/api/productos/{id}
```

**Body**

```json
{
  "nombre": "Producto Actualizado",
  "cantidad": 150,
  "sucursalId": 1
}
```

**Ejemplo**

```text
PUT http://localhost:8080/api/productos/1
```

#### 9) Consultar productos con más cantidad por sucursal de una franquicia

**URL**

```text
GET http://localhost:8080/api/franquicias/{id}/productos
```

**Ejemplo**

```text
GET http://localhost:8080/api/franquicias/1/productos
```
