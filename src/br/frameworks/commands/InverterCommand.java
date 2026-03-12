package br.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class InverterCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {
        if (request.getArgs().isEmpty()) {
            return Response.badRequest("Uso: Inverter <texto>");
        }


        String textoOriginal = String.join(" ", request.getArgs());


        String textoInvertido = new StringBuilder(textoOriginal).reverse().toString();

        return Response.ok("Texto invertido: " + textoInvertido);
    }
}