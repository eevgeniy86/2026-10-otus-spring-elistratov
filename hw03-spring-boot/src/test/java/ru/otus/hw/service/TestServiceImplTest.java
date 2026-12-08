package ru.otus.hw.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.otus.hw.Application;
import ru.otus.hw.config.AppProperties;
import ru.otus.hw.dao.CsvQuestionDao;
import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;
import ru.otus.hw.domain.Student;
import ru.otus.hw.exceptions.QuestionReadException;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.inOrder;

@Scope("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {TestServiceImpl.class})
@EnableConfigurationProperties(AppProperties.class)
public class TestServiceImplTest {

    @MockitoBean
    private LocalizedIOService ioService;

    @MockitoBean
    private QuestionDao questionDao;

    @Autowired
    private TestServiceImpl testService;

    @Test
    public void testBeanExistence() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Application.class)) {
            var testServiceImpl = context.getBean(TestServiceImpl.class);
            assertNotNull(testServiceImpl);
        }
    }

    @Test
    public void testExceptionThrown() {
        var exceptionMessage = "Error";
        var exception = new QuestionReadException(exceptionMessage);
        Student studentTest = new Student("Ivan", "Ivanov");

        Mockito.when(questionDao.findAll()).thenThrow(exception);

        assertThatThrownBy(() -> testService.executeTestFor(studentTest))
                .isInstanceOf(QuestionReadException.class)
                .hasMessage(exceptionMessage);
    }

    @Test
    public void testQuestionsPrinting() {
        String answer1Text = "Answer 1";
        String answer2Text = "Answer 2";
        String questionText = "Question";
        Student studentTest = new Student("Ivan", "Ivanov");
        Answer answer1 = new Answer(answer1Text, true);
        Answer answer2 = new Answer(answer2Text, false);
        Question testQuestion = new Question(questionText, Arrays.asList(answer1, answer2));

        InOrder inOrder = inOrder(ioService);

        Mockito.when(questionDao.findAll()).thenReturn(List.of(testQuestion));
        Mockito.when(ioService.readIntForRangeWithPromptLocalized(1,
                testQuestion.answers().size(),
                "TestService.input.answer",
                "TestService.wrong.answer.input"))
                .thenReturn(1);

        testService.executeTestFor(studentTest);

        inOrder.verify(ioService).printLine("");
        inOrder.verify(ioService).printLineLocalized("TestService.answer.the.questions");
        inOrder.verify(ioService).printFormattedLine("#%s. %s", 1, questionText);
        inOrder.verify(ioService).printFormattedLine("%s) %s", 1, answer1Text);
        inOrder.verify(ioService).printFormattedLine("%s) %s", 2, answer2Text);
        inOrder.verify(ioService).printLine("");
    }

    @Test
    public void testCorrectAnswerAccept() {
        String answer1Text = "Answer 1";
        String answer2Text = "Answer 2";
        String questionText = "Question";

        Student studentTest = new Student("Ivan", "Ivanov");
        Answer answer1 = new Answer(answer1Text, true);
        Answer answer2 = new Answer(answer2Text, false);
        Question testQuestion = new Question(questionText, Arrays.asList(answer1, answer2));

        Mockito.when(questionDao.findAll()).thenReturn(List.of(testQuestion));
        Mockito.when(ioService.readIntForRangeWithPromptLocalized(1,
                testQuestion.answers().size(),
                "TestService.input.answer",
                "TestService.wrong.answer.input"))
                .thenReturn(1);

        assertEquals(testService.executeTestFor(studentTest).getRightAnswersCount(), 1);
    }
}

