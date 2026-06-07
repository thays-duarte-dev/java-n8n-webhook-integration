import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class TesteWebhook {
    public static void main(String[] args) {
        try {
            // Endereço do seu n8n
            String urlN8n = "http://localhost:8080/webhook-test/14c4ea61-152d-401c-b427-3b3e3cfe1436";
            URL url = new URL(urlN8n);
            
            // Abrindo a conexão do jeito tradicional
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("POST");
            conexao.setRequestProperty("Content-Type", "application/json");
            conexao.setDoOutput(true);

            // O nosso texto JSON bem direto ao ponto
            String dadosCliente = "{"
                + "\"cliente\": \"Tech Solucoes Industriais\","
                + "\"setor\": \"Logistica e Transportes\","
                + "\"solicitacao\": \"Faxina de dados em planilhas\","
                + "\"prioridade\": \"Alta\""
                + "}";

            System.out.println("Enviando dados para o n8n...");

            // Escrevendo os dados na conexão
            try (OutputStream os = conexao.getOutputStream()) {
                byte[] input = dadosCliente.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // Pegando a resposta para saber se deu certo
            int status = conexao.getResponseCode();
            if (status == 200) {
                System.out.println(" Thays,Sucesso! O n8n recebeu tudo certinho rsrs.");
            } else {
                System.out.println("Ih, deu o código de erro: " + status);
            }

        } catch (Exception e) {
            System.out.println("Erro ao conectar! O Docker esta ligado?");
        }
    }
}