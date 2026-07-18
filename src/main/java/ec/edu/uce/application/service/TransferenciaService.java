package ec.edu.uce.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ApplicationPath;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaService cuentaBancariaService;
    @Inject
    private MailService mailService;
    @Inject 
    private AuditoriaService auditoriaService;

    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto){

        //ID HILO
        String nombreHilo = Thread.currentThread().getName();
        Long id = Thread.currentThread().getId();

        System.out.println("Nombre Hilo: " + nombreHilo+ "\nID HILO: "+id);

        long inicio = System.currentTimeMillis();

        BigDecimal saldoDestino = this.cuentaBancariaService.agregaMonto(cuentaDestino, monto);
        BigDecimal saldoOrigen = this.cuentaBancariaService.restaMonto(cuentaOrigen, monto);
        this.mailService.enviarEmail("Se realizó una transferencia a su cuenta","Se realizó una transferencia desde su cuenta", "TRANSFERENCIA");
        this.auditoriaService.guardar("Auditoria realizada");
        String mensaje = "Se realizó con éxito. Su saldo destino es: "+ saldoDestino + "\nSu saldo origen es: " + saldoOrigen;
       
        long fin = System.currentTimeMillis(); 
        long tiempoTranscurrido = fin - inicio;
       
        System.out.println("Tiempo demora:" + tiempoTranscurrido + "ms");
        return mensaje;
    }

        public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto){

        //ID HILO
        String nombreHilo = Thread.currentThread().getName();
        Long id = Thread.currentThread().getId();

        System.out.println("Nombre Hilo: " + nombreHilo+ "\nID HILO: "+id);

        long inicio = System.currentTimeMillis();

        Uni<BigDecimal> saldoDestino = this.cuentaBancariaService.agregaMontoPromesa(cuentaDestino, monto);
        Uni<BigDecimal> saldoOrigen = this.cuentaBancariaService.restaMontoPromesa(cuentaOrigen, monto);

        this.mailService.enviarEmail("Se realizó una transferencia a su cuenta","Se realizó una transferencia desde su cuenta", "TRANSFERENCIA");
        this.auditoriaService.guardar("Auditoria realizada");

        String mensajeFinal = 
        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map((resultado) -> {
        String mensaje = "Se realizó con éxito. Su saldo destino es: "+ resultado.getItem1() + "\nSu saldo origen es: " + resultado.getItem2();
        System.out.println(mensaje);
        return mensaje;
        }).toString();
        

        long fin = System.currentTimeMillis(); 
        long tiempoTranscurrido = fin - inicio;
       
        System.out.println("Tiempo demora:" + tiempoTranscurrido + "ms");
        return "Finalizado";
    }


}
