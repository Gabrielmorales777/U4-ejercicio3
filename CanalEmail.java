
public class CanalEmail extends CanalMensajeria {

    @Override
    public void enviarMensaje(String destinatario, String texto) {

        System.out.println("\n--- CANAL EMAIL ---");
        System.out.println("Conectando con servidor SMTP...");
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Mensaje: " + texto);
        System.out.println("Email enviado correctamente.");
    }
}
