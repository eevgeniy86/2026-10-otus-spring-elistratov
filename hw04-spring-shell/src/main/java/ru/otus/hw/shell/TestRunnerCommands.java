package ru.otus.hw.shell;

import lombok.RequiredArgsConstructor;
import org.springframework.shell.command.annotation.Command;
import ru.otus.hw.service.LocalizedMessagesService;
import ru.otus.hw.service.ResultService;
import ru.otus.hw.service.StudentService;
import ru.otus.hw.service.TestService;

@Command(description = "Commands for testing")
@RequiredArgsConstructor
public class TestRunnerCommands {

    private final TestService testService;

    private final StudentService studentService;

    private final ResultService resultService;

  private final LocalizedMessagesService messagesService;

    private final TestContext testContext;

    @Command(description = "Login command", command = "login")
    public String login() {
        testContext.setCurrentStudent(studentService.determineCurrentStudent());
        testContext.setTestResult(null);
        return messagesService.getMessage("Shell.prompt.after.logon", testContext.getCurrentStudent().getFullName());
    }

    @Command(description = "Start testing for current user command", command = "test")
    public String test() {
        if (testContext.getCurrentStudent() == null) {
            return messagesService.getMessage("Shell.prompt.not.logged.in");
        }
        testContext.setTestResult(testService.executeTestFor(testContext.getCurrentStudent()));
        return messagesService.getMessage("Shell.prompt.test.finished");
    }

    @Command(description = "Get testing results for current user command", command = "result")
    public String result() {
        if (testContext.getTestResult() == null) {
            return messagesService.getMessage("Shell.prompt.no.test.results");
        }
        resultService.showResult(testContext.getTestResult());
        return messagesService.getMessage("Shell.prompt.test.end");
    }

    @Command(description = "Logout command", command = "logout")
    public String logout() {
        testContext.setCurrentStudent(null);
        testContext.setTestResult(null);
        return messagesService.getMessage("Shell.prompt.logout");
    }
}
