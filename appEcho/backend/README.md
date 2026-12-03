# appEcho Backend - Spring Boot + Gradle + Apache ActiveMQ Artemis

## Requisitos
- Java 25
- GitHub Codespaces o Linux/macOS
- Apache ActiveMQ Artemis en `tcp://localhost:61616`

## 1. Iniciar Artemis
En una terminal:

```bash
~/artemis-broker/bin/artemis-service status
```

Si está detenido:

```bash
~/artemis-broker/bin/artemis-service start
```

Comprobar que la cola floral existe:

```bash
~/artemis-broker/bin/artemis queue stat --user admin --password admin
```

La cola usada por appEcho es `cola.inspeccion.floral`. Si no aparece, crearla:

```bash
~/artemis-broker/bin/artemis address create --name cola.inspeccion.floral --anycast --user admin --password admin
```

Si indica que la dirección ya existe, continuar:

```bash
~/artemis-broker/bin/artemis queue create --name cola.inspeccion.floral --address cola.inspeccion.floral --anycast --durable --user admin --password admin
```

## 2. Ejecutar el backend
Desde la carpeta backend:

```bash
cd /workspaces/repoconstruccion/appEcho/backend
chmod +x gradlew
./gradlew bootRun
```

Spring Boot queda disponible en el puerto 8080.

## 3. Enviar un reporte de inspección floral
Con el backend iniciado, desde otra terminal ubicada en `appEcho`:

```bash
cd /workspaces/repoconstruccion/appEcho
curl -X POST http://localhost:8080/api/inspecciones/enviar -H "Content-Type: application/json" -d @reporte.json
```

El consumidor escucha `cola.inspeccion.floral` y muestra en la terminal del backend los datos generales y las flores inspeccionadas.

## 4. Flujo de mensajería
1. El endpoint REST recibe el reporte floral.
2. Jackson convierte el objeto a JSON.
3. `JmsTemplate.convertAndSend()` publica el JSON en `cola.inspeccion.floral`.
4. `@JmsListener` recibe el mensaje y Jackson lo convierte a `InspeccionRequest`.
5. El consumidor imprime responsable, fecha, observación y los datos de cada flor.

Los elementos de cada flor son `nombreFlor`, `estadoConservacion` y `pedirMasFlores`.

## Puertos
| Servicio | Puerto |
|---|---:|
| Angular | 4200 |
| Spring Boot | 8080 |
| Artemis Console | 8161 |
| Artemis JMS | 61616 |
