package sorokin.dev;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean("main-task")
    public UserMessageService task() {
        return new UserMessageService();
    }

    @Bean
    public UserMessagePrinter taskManager(UserMessageService task) {
        return new UserMessagePrinter(task);
    }
}
