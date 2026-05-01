package triathlon.network;

public class Response {
    public String type;
    public String data;
    public String error;

    public Response(String type, String data) {
        this.type = type;
        this.data = data;
    }
}