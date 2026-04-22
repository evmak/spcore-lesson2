package sorokin.dev;

//@Component
public class UserMessagePrinter {

    private final UserMessageService messageService;

    public UserMessagePrinter(UserMessageService messageService) {
        this.messageService = messageService;
    }

    public void printMessage(String name) {
        System.out.println(messageService.createMessage(name));
    }
}
