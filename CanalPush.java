
public class CanalPush extends CanalMensajeria {

    @Override
    public void enviarMensaje(String destinatario, String texto) {

        System.out.println("\n--- CANAL PUSH ---");
        System.out.println("Conectando con servidor de notificaciones...");
        System.out.println("Dispositivo: " + destinatario);
        System.out.println("Mensaje: " + texto);
        System.out.println("Notificacion push enviada correctamente.");
    }
}
