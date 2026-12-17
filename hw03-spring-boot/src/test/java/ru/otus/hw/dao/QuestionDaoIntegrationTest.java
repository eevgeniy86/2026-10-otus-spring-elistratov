package ru.otus.hw.dao;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Scope;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.otus.hw.config.AppProperties;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Scope("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CsvQuestionDao.class})
@EnableConfigurationProperties(AppProperties.class)
public class QuestionDaoIntegrationTest {

    @Autowired
    private QuestionDao questionDao;

    @Test
    public void testReadsFromCsv() {
        Answer answer = new Answer("Answer", true);
        Question question = new Question("Question?", List.of(answer));

        assertEquals(questionDao.findAll(), List.of(question));
    }
}

