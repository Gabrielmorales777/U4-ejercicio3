
public class CanalSMS extends CanalMensajeria {

    @Override
    public void enviarMensaje(String destinatario, String texto) {

        System.out.println("\n--- CANAL SMS ---");
        System.out.println("Conectando con proveedor SMS...");
        System.out.println("Numero destinatario: " + destinatario);
        System.out.println("Mensaje: " + texto);
        System.out.println("SMS enviado correctamente.");
    }
}
