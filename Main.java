
public class Main {

    public static void main(String[] args) {

        // Creamos los diferentes canales
        CanalMensajeria email = new CanalEmail();
        CanalMensajeria sms = new CanalSMS();
        CanalMensajeria push = new CanalPush();

        // Creamos el servicio
        ServicioNotificaciones servicio = new ServicioNotificaciones();

        // Enviamos notificaciones por diferentes canales
        servicio.enviarNotificacion(
                email,
                "usuario@gmail.com",
                "Bienvenido a nuestra plataforma."
        );

        servicio.enviarNotificacion(
                sms,
                "2611234567",
                "Su codigo de verificacion es 4582."
        );

        servicio.enviarNotificacion(
                push,
                "Dispositivo-Android-01",
                "Tiene una nueva notificacion disponible."
        );
    }
}
