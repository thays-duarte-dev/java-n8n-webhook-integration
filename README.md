Integrador de Webhooks com Java e n8n
Esse projeto nasceu da vontade de entender na prática como sistemas se conversam. Decidi construir uma integração simples em Java que envia dados reais para um fluxo automatizado no n8n e funcionou!
O que usei
Java SE para montar a conexão e enviar os dados de forma nativa, JSON para estruturar as informações do cliente, n8n para receber e processar tudo no webhook e Docker para rodar o n8n localmente.
Como funciona
O código Java monta um pacote com dados de um cliente como nome, setor, solicitação e prioridade, e dispara uma requisição HTTP POST direto para o webhook do n8n. Se o n8n responder com código 200, deu tudo certo e deu!
