package sorokin.dev;

//@Component
public class UserMessageService {

    public String createMessage(String name) {
        return String.format("Привет, %s, добро пожаловать!", name);
    }

}
