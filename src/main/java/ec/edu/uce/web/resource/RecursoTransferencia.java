package ec.edu.uce.web.resource;

import ec.edu.uce.application.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/transferencia")
public class RecursoTransferencia {

    @Inject
    private TransferenciaService transferenciaService;

    @Path("/realizarTrns")
    @POST
    public String realizarTransfererencia(TransferenciaResource transferencia){
        return this.transferenciaService.realizarTransferencia(transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(), transferencia.getMonto());
    }

        
    @Path("/realizarTrnsReactiva")
    @POST
    public String realizarTransfererenciaReactiva(TransferenciaResource transferencia){
        return this.transferenciaService.realizarTransferenciaReactiva(transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(), transferencia.getMonto());
    }
}
