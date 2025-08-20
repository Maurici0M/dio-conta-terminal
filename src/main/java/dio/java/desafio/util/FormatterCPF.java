package dio.java.desafio.util;

public class FormatterCPF {

    public String cpfFormated(String clientCpf) {
        return clientCpf.substring(0, 3) + "." +
                clientCpf.substring(3, 6) + "." +
                clientCpf.substring(6, 9) + "-" +
                clientCpf.substring(9);
    }
}
