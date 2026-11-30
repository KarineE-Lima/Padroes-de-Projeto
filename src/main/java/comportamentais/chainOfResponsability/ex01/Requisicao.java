package comportamentais.chainOfResponsability.ex01;

public class Requisicao {
    private String token;
    private String ip;
    private String payload;
    private boolean admin;

    public Requisicao(boolean admin, String ip, String payload, String token) {
        this.admin = admin;
        this.ip = ip;
        this.payload = payload;
        this.token = token;
    }

    public boolean isAdmin() {
        return admin;
    }

    public String getIp() {
        return ip;
    }

    public String getPayload() {
        return payload;
    }

    public String getToken() {
        return token;
    }
}
