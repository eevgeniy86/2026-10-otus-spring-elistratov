package ru.otus.hw.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Student;
import ru.otus.hw.domain.TestResult;

@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService {

    private static final String ERROR_MESSAGE_ANSWER_INVALID_VALUE = "Type correct answer number";

    private final IOService ioService;

    private final QuestionDao questionDao;

    @Override
    public TestResult executeTestFor(Student student) {
        ioService.printLine("");
        ioService.printFormattedLine("Please answer the questions below%n");
        var questions = questionDao.findAll();
        var testResult = new TestResult(student);
        int number = 1;
        for (var question : questions) {
            ioService.printFormattedLine("#%s. %s", number, question.text());
            int answerPoint = 1;
            for (Answer a : question.answers()) {
                ioService.printFormattedLine("%s) %s", answerPoint, a.text());
                answerPoint++;
            }
            ioService.printLine("");
            var answer = ioService.readIntForRangeWithPrompt(1,
                    question.answers().size(),
                    "Type your answer number for #%s question below".formatted(number),
                    ERROR_MESSAGE_ANSWER_INVALID_VALUE);
            var isAnswerValid = question.answers().get(answer - 1).isCorrect();
            testResult.applyAnswer(question, isAnswerValid);
            number++;
        }
        return testResult;
    }
}
