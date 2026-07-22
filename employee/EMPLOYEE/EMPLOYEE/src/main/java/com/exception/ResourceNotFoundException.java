

public class ResourceNotFoundException {
    private String message;
    private HttpStatus status;

    public ResourceNotFoundException(String message, HttpStatus status){
        this.message = message;
        this.status = status;
    }
    public string getMessage(){
        retrun message;
    }
    public HttpStatus getStatus(){
        return status;
    }
}