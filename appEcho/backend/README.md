# Ejecución del proyecto AppEcho – Spring Boot + Angular + ActiveMQ Artemis

## 1. Requisitos

- Java 25 (java --install)
- Maven (sudo apt update && sudo apt install -y maven)
- Node.js y Angular CLI ()
- Apache ActiveMQ Artemis

## 2. Iniciar los servicios

Se deben abrir **3 terminales en GitHub Codespaces**.

### Terminal 1: Apache ActiveMQ Artemis

Crear dirección :
```bash
~/artemis-broker/bin/artemis address create \
--name cola.inspeccion.floral \
--anycast \
--user admin \
--password admin
```
Crear cola: 
```bash
~/artemis-broker/bin/artemis queue create \
--name cola.inspeccion.floral \
--address cola.inspeccion.floral \
--anycast \
--durable \
--user admin \
--password admin
Comprobar si está iniciado:
```

```bash
~/artemis-broker/bin/artemis-service status
```

Si está detenido, iniciar:

```bash
~/artemis-broker/bin/artemis-service start
```

Comprobar que existe la cola:

```bash
~/artemis-broker/bin/artemis queue stat --user admin --password admin
```

Buscar la cola:

```text
cola.inspeccion.floral
```

### Terminal 2: Backend – Spring Boot

Ingresar a la carpeta:

```bash
cd /workspaces/repoconstruccion/appEcho/backend
```

Ejecutar:

```bash
mvn spring-boot:run
```

Esperar el mensaje:

```text
Started BackendApplication
```

Backend disponible en el puerto **8080**.

### Terminal 3: Frontend – Angular

Ingresar a la carpeta:

```bash
cd /workspaces/repoconstruccion/appEcho
```

Ejecutar:

```bash
ng serve --host 0.0.0.0
```

Abrir el puerto **4200** desde la pestaña PORTS de Codespaces.

## 3. Probar el envío de mensajes MQ

Abrir una cuarta terminal y ejecutar:

```bash
curl -X POST http://localhost:8080/api/inspecciones/enviar -H "Content-Type: application/json" -d @reporte.json
```

## 4. Puertos utilizados

| Servicio | Puerto |
|---|---:|
| Angular | 4200 |
| Spring Boot | 8080 |
| Artemis Web Console | 8161 |
| Artemis MQ | 61616 |

