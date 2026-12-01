package ru.otus.hw.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.otus.hw.Application;
import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Scope("test")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = Application.class)
@TestPropertySource(properties = {"test.fileName=questionsTest.csv"})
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

