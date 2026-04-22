package sorokin.dev;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
        UserMessagePrinter printer = context.getBean(UserMessagePrinter.class);
        printer.printMessage("Любое Имя");
    }
}
