package BEHAVIORAL_PATTERNS.COR;

public class client {
    public static void main(String[] args) {
        AuthenticationHandler authHandler = new AuthenticationHandler("12345");
        ContentTypeHandler contentTypeHandler = new ContentTypeHandler("json");
        PayloadHandler payloadHandler = new PayloadHandler("Body: {\"username\": \"admin\", \"password\": \"secret\"}");
    }

}
