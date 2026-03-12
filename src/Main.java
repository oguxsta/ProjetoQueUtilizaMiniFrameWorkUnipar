import br.frameworks.commands.DataHoraCommand;
import br.frameworks.commands.HelloCommand;
import br.frameworks.commands.InverterCommand;
import br.frameworks.commands.SomaCommand;
import br.unipar.framework.miniframework.Dispatcher;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Dispatcher dispatcher = new Dispatcher();

        dispatcher.register("Hello", new HelloCommand());
        dispatcher.register("Soma", new SomaCommand());
        dispatcher.register("Inverter", new InverterCommand());
        dispatcher.register("DataHora", new DataHoraCommand());

        Scanner scanner = new Scanner(System.in);

        System.out.println("App Inicializado! digite um comando:" + "Ex: 'Hello' ou 'soma' ou 'Datahora' ou 'Inverter' ou sair para sair");

        while (true){
            System.out.print("> ");
            String input = scanner.nextLine();

            if ("Sair".equalsIgnoreCase(input)){
                System.out.println("Encerrando a aplicacao, ate logo!");
                break;
            }

            Request request = Request.fromInput(input);
            Response response = dispatcher.dispatch(request);

            System.out.println(response);
        }
                  scanner.close();
    }

}
