package ec.edu.uce.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

    public BigDecimal agregaMonto(String numeroCuenta, BigDecimal monto){

        String nombreHilo = Thread.currentThread().getName();
        Long id = Thread.currentThread().getId();

        System.out.println("Nombre Hilo: " + nombreHilo+ "\nID HILO: "+id);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
        BigDecimal saldo = BigDecimal.valueOf(1000);
        saldo = saldo.add(saldo);
        return saldo;
    }

    public BigDecimal restaMonto(String numeroCuenta, BigDecimal monto){

        String nombreHilo = Thread.currentThread().getName();
        Long id = Thread.currentThread().getId();

        System.out.println("Nombre Hilo: " + nombreHilo+ "\nID HILO: "+id);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
    }

    //CLASE UNI PARA PROMESA. BigDecimal es la promesa de respuesta
    public Uni<BigDecimal> agregaMontoPromesa(String numeroCuenta, BigDecimal monto){
        return Uni.createFrom().item(this.agregaMonto(numeroCuenta, monto));
    }

    public Uni<BigDecimal> restaMontoPromesa(String numeroCuenta, BigDecimal monto){
        return Uni.createFrom().item(()-> {

        String nombreHilo = Thread.currentThread().getName();
        Long id = Thread.currentThread().getId();

        System.out.println("Nombre Hilo: " + nombreHilo+ "\nID HILO: "+id);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
        });
    }

}
