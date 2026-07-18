package ec.edu.uce.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ApplicationPath;

@ApplicationScoped
@Transactional
public class MailService {

    public void enviarEmail(String destino, String asunto, String cuerpo){
        String nombreHilo = Thread.currentThread().getName();
        Long id = Thread.currentThread().getId();

        System.out.println("Nombre Hilo: " + nombreHilo+ "\nID HILO: "+id);
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Se envia un Mail: " +destino);
    }
}
