package ec.edu.uce.application.interceptors;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(2)
public class MedirTiempoInterceptor {
    
    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {

        String nombreMetodo =  context.getMethod().getName();
        System.out.println("Iniciando método:" +nombreMetodo);
        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();
        
        long fin = System.currentTimeMillis(); 
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: "+ tiempoTranscurrido + " ms |||||| "+ "Nombre método: "+ nombreMetodo );
        
        return resultado; 

    }
}
