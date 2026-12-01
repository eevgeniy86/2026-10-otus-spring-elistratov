package ru.otus.hw;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.service.TestRunnerService;

@ComponentScan
@Configuration
@PropertySource("classpath:application.properties")
public class Application {
    public static void main(String[] args) {

        //Создать контекст на основе Annotation/Java конфигурирования
        ApplicationContext context = new AnnotationConfigApplicationContext(Application.class);
        var a = context.getBean(QuestionDao.class);

        System.out.println(a.findAll());




        var testRunnerService = context.getBean(TestRunnerService.class);
        testRunnerService.run();

    }
}