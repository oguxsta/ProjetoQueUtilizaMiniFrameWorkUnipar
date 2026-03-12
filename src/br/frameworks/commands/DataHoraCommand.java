package br.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DataHoraCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {

        LocalDateTime agora = LocalDateTime.now();


        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataFormatada = agora.format(formatador);

        return Response.ok("Data e Hora atual: " + dataFormatada);
    }
}