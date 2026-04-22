package sorokin.dev;

//@Component("main-task")
public class UserMessageService {

    public String createMessage(String name) {
        return String.format("Привет, %s, добро пожаловать!", name);
    }

}
