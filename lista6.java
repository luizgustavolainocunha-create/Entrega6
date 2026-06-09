import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//  Parte 1 — Interface
interface Notificacao {
    void enviar(String mensagem);
}

//  Parte 2 — Notificação por E-mail
class NotificacaoEmail implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail: " + mensagem);
    }
}

//  Parte 3 — Notificação por SMS
class NotificacaoSms implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}

//  Parte 4 — Notificação por WhatsApp
class NotificacaoWhatsApp implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando WhatsApp: " + mensagem);
    }
}

//  Parte 5 — Classe de Serviço
class ServicoNotificacao {

    public void notificarCliente(Notificacao notificacao, String mensagem) {
        notificacao.enviar(mensagem);
    }
}

//  Parte 6 — Classe Main
@SuppressWarnings("unused")
class Main {

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Notificacao> notificacoes = new ArrayList<>();

        notificacoes.add(new NotificacaoEmail());
        notificacoes.add(new NotificacaoSms());
        notificacoes.add(new NotificacaoWhatsApp());

        System.out.println("Escolha o tipo de notificação:");
        System.out.println("1 - E-mail ");
        System.out.println("2 - SMS ");
        System.out.println("3 - WhatsApp ");

        int opcao = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        System.out.print("Digite a mensagem: ");
        String mensagem = scanner.nextLine();

        ServicoNotificacao servico = new ServicoNotificacao();

        switch (opcao) {
            case 1 -> servico.notificarCliente(notificacoes.get(0), mensagem);

            case 2 -> servico.notificarCliente(notificacoes.get(1), mensagem);

            case 3 -> servico.notificarCliente(notificacoes.get(2), mensagem);

            default -> System.out.println("Opção inválida!");
        }

        scanner.close();
    }
}