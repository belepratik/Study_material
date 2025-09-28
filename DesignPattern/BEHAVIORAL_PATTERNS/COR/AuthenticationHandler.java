package BEHAVIORAL_PATTERNS.COR;

public class AuthenticationHandler implements HandlerChain {
    String token;
    public HandlerChain nextHandler;

    private AuthenticationHandler(String token) {
        this.token = token;
    }

    @Override
    public String handleRequest(String inputHeader) {
        String outputHeader = inputHeader + " \nAuthenticationHandler: " + token;
        if(nextHandler == null)
            return outputHeader;
        else
            return nextHandler.handleRequest(outputHeader);
    }
    
}
