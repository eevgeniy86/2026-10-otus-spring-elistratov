package ru.otus.hw.shell;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;
import ru.otus.hw.domain.Student;
import ru.otus.hw.domain.TestResult;

@Component
@Setter
@Getter
public class TestContext {

    private Student currentStudent = null;

    private TestResult testResult = null;
}
