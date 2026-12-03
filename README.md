# U4-ejercicio3
# Sistema de Notificaciones Omnicanal con Envío Polimórfico

## Objetivo principal del ejercicio

Desarrollar un sistema de notificaciones en Java que permita enviar mensajes mediante diferentes canales de comunicación aplicando polimorfismo.

## Descripción

El sistema permite enviar notificaciones mediante tres canales:

- **CanalEmail:** simula el envío de correos electrónicos mediante un servidor SMTP.
- **CanalSMS:** simula el envío de mensajes de texto mediante un proveedor SMS.
- **CanalPush:** simula el envío de notificaciones a dispositivos móviles.

La clase abstracta `CanalMensajeria` define el método común `enviarMensaje()`.

La clase `ServicioNotificaciones` recibe cualquier canal de mensajería y realiza el envío sin depender de una tecnología específica.

## Conceptos aplicados

- Clases abstractas.
- Herencia.
- Sobrescritura de métodos (`@Override`).
- Polimorfismo.
- Desacoplamiento entre clases.
- Simulación de servicios externos.

## Resultado

El programa permite enviar mensajes por diferentes canales utilizando un único servicio de notificaciones.

**Nota:** Las conexiones con los servidores son simuladas y no realizan envíos reales.

![U4 ejercicio3](U3%20ejercicio3.png)
