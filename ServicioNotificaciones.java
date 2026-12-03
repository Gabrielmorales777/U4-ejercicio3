
public class ServicioNotificaciones {

    public void enviarNotificacion(CanalMensajeria canal,
                                   String destinatario,
                                   String texto) {

        System.out.println("\n================================");
        System.out.println("INICIANDO ENVIO DE NOTIFICACION");

        canal.enviarMensaje(destinatario, texto);

        System.out.println("FIN DEL ENVIO");
        System.out.println("================================");
    }
}
