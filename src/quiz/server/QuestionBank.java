package quiz.server;

import quiz.common.Question;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {

    private static final List<Question> ALL_QUESTIONS = new ArrayList<>();

    static {
        add("O que é RMI (Remote Method Invocation) em Java?",
            new String[]{
                "Uma biblioteca para criação de interfaces gráficas",
                "Um mecanismo que permite chamar métodos de objetos em outras JVMs remotamente",
                "Um protocolo de banco de dados distribuído",
                "Uma API para comunicação via Bluetooth"
            }, 1,
            "RMI permite que um programa Java invoque métodos de objetos localizados em outra JVM, como se fossem locais.");

        add("Qual porta padrão utiliza o RMI Registry do Java?",
            new String[]{"8080", "3306", "1099", "22"},
            2, "O rmiregistry escuta na porta 1099 por padrão.");

        add("Em sistemas distribuídos, o que significa 'transparência de localização'?",
            new String[]{
                "O sistema oculta onde os recursos estão fisicamente localizados",
                "Os dados são criptografados em trânsito",
                "O usuário pode ver todos os nós da rede",
                "Os servidores ficam em locais geográficos visíveis"
            }, 0,
            "Transparência de localização significa que o usuário acessa recursos sem saber onde estão fisicamente.");

        add("Qual é a principal diferença entre RMI e RPC?",
            new String[]{
                "RMI é para C++ e RPC é para Java",
                "RMI trabalha com objetos Java orientados a objeto; RPC é procedural e agnóstico de linguagem",
                "RPC é mais recente que RMI",
                "Não há diferença; são a mesma tecnologia"
            }, 1,
            "RMI é específico do Java e orientado a objetos; RPC é mais genérico e procedural.");

        add("O que é um stub no contexto do RMI?",
            new String[]{
                "Um servidor de banco de dados",
                "Um arquivo de configuração do servidor",
                "Um proxy no cliente que representa o objeto remoto e encaminha chamadas",
                "Uma classe abstrata do servidor"
            }, 2,
            "O stub é gerado automaticamente e atua como proxy local, serializando parâmetros e enviando ao servidor.");

        add("Qual padrão arquitetural o RMI implementa fundamentalmente?",
            new String[]{"Peer-to-Peer (P2P)", "Cliente-Servidor", "Barramento de mensagens", "Microserviços"},
            1, "RMI implementa o padrão cliente-servidor: o cliente chama métodos e o servidor os executa.");

        add("O que é consistência eventual em sistemas distribuídos?",
            new String[]{
                "Todos os nós sempre têm os mesmos dados em tempo real",
                "O sistema garante que, sem novas atualizações, todos os nós convergirão para o mesmo valor",
                "Os dados são apagados eventualmente",
                "Apenas o servidor principal mantém os dados consistentes"
            }, 1,
            "Consistência eventual garante convergência dos dados, não imediatismo — comum em sistemas de alta disponibilidade.");

        add("O Teorema CAP afirma que um sistema distribuído não pode garantir simultaneamente:",
            new String[]{
                "Consistência, Autenticação e Performance",
                "Consistência, Disponibilidade e Tolerância a Partições",
                "Concorrência, Atomicidade e Persistência",
                "Cache, API e Protocolo"
            }, 1,
            "CAP: Consistency, Availability, Partition Tolerance — apenas dois dos três podem ser garantidos simultaneamente.");

        add("O que é serialização em Java no contexto do RMI?",
            new String[]{
                "Compressão de arquivos no disco",
                "Conversão de objetos em bytes para transmissão pela rede",
                "Ordenação de threads por prioridade",
                "Criptografia de dados no banco"
            }, 1,
            "Serialização converte objetos Java em streams de bytes, necessária para transportar parâmetros via RMI.");

        add("O que diferencia um sistema distribuído de um sistema paralelo?",
            new String[]{
                "Sistemas distribuídos usam múltiplos processadores no mesmo computador",
                "Sistemas distribuídos operam em máquinas interconectadas por rede; paralelos compartilham memória",
                "Sistemas paralelos são mais lentos",
                "Não há diferença entre eles"
            }, 1,
            "Sistemas distribuídos: máquinas independentes na rede. Sistemas paralelos: múltiplos processadores com memória compartilhada.");

        add("O que é uma API REST?",
            new String[]{
                "Um banco de dados relacional",
                "Uma interface que usa HTTP e segue princípios arquiteturais como statelessness e recursos identificados por URI",
                "Um sistema operacional distribuído",
                "Uma linguagem de programação web"
            }, 1,
            "REST usa HTTP, é stateless e organiza recursos por URI.");

        add("O que significa a sigla HTTP?",
            new String[]{
                "HyperText Transfer Protocol",
                "High Technology Transfer Process",
                "Hyperlink Text Transmission Platform",
                "Home Transfer Technology Protocol"
            }, 0,
            "HTTP = HyperText Transfer Protocol, o protocolo base da web.");

        add("Qual estrutura de dados é usada para implementar filas de mensagens em sistemas distribuídos?",
            new String[]{"Árvore Binária", "Fila (Queue) — FIFO", "Pilha (Stack) — LIFO", "Grafo Dirigido"},
            1, "Filas FIFO garantem ordem de processamento em message brokers como RabbitMQ e Kafka.");

        add("O que é um load balancer?",
            new String[]{
                "Um componente que distribui requisições entre múltiplos servidores",
                "Um banco de dados em memória",
                "Um protocolo de segurança de rede",
                "Uma linguagem de consulta distribuída"
            }, 0,
            "Load balancer distribui carga entre servidores para maximizar disponibilidade e evitar sobrecarga.");

        add("O que é Docker?",
            new String[]{
                "Uma linguagem de programação para microsserviços",
                "Um sistema de versionamento de código",
                "Uma plataforma de containerização que empacota aplicações com suas dependências",
                "Um banco de dados NoSQL"
            }, 2,
            "Docker cria containers isolados com tudo que a aplicação precisa, garantindo portabilidade entre ambientes.");

        add("O que é latência em redes de computadores?",
            new String[]{
                "A quantidade de dados transmitidos por segundo",
                "O tempo que um pacote leva para ir da origem ao destino",
                "O número de pacotes perdidos na transmissão",
                "A capacidade máxima do cabo de rede"
            }, 1,
            "Latência é o atraso de um pacote de dados da origem ao destino, medido em milissegundos.");

        add("O que é um deadlock em sistemas concorrentes?",
            new String[]{
                "Quando um processo usa 100% da CPU",
                "Quando dois ou mais processos ficam bloqueados esperando recursos que o outro segura",
                "Quando a memória RAM está completamente cheia",
                "Quando o servidor perde conexão com a internet"
            }, 1,
            "Deadlock: dois ou mais processos se bloqueiam mutuamente, esperando recursos que o outro detém.");

        add("O que é MapReduce?",
            new String[]{
                "Um algoritmo de ordenação para arrays",
                "Um modelo de programação para processar grandes volumes de dados em paralelo em clusters",
                "Um protocolo de comunicação entre microserviços",
                "Uma técnica de compressão de dados em disco"
            }, 1,
            "MapReduce divide tarefas em etapas Map (paralela) e Reduce (agregação), base do Hadoop.");

        add("Em Java, qual interface deve ser implementada para que um objeto seja transmissível via RMI?",
            new String[]{"Runnable", "Cloneable", "Serializable", "Comparable"},
            2, "Objetos passados como parâmetro ou retorno em chamadas RMI devem implementar java.io.Serializable.");

        add("O que é um middleware em sistemas distribuídos?",
            new String[]{
                "O servidor de banco de dados principal",
                "Software intermediário que abstrai a complexidade da rede e facilita comunicação entre aplicações",
                "O protocolo de roteamento IP",
                "A camada física dos cabos de rede"
            }, 1,
            "Middleware é a 'cola' entre aplicações distribuídas — RMI, CORBA, JMS e gRPC são exemplos.");
    }

    private static void add(String text, String[] options, int correct, String explanation) {
        ALL_QUESTIONS.add(new Question(text, List.of(options), correct, explanation));
    }

    public static List<Question> getShuffled(int count) {
        List<Question> copy = new ArrayList<>(ALL_QUESTIONS);
        Collections.shuffle(copy);
        return copy.subList(0, Math.min(count, copy.size()));
    }

    public static int totalQuestions() { return ALL_QUESTIONS.size(); }
}