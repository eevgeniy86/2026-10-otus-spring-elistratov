package ru.otus.hw.shell;

import lombok.RequiredArgsConstructor;
import org.jline.utils.AttributedString;
import org.springframework.shell.jline.PromptProvider;
import org.springframework.stereotype.Component;
import ru.otus.hw.service.LocalizedMessagesService;

@Component
@RequiredArgsConstructor
public class TestRunnerPromptProvider implements PromptProvider {

    private final LocalizedMessagesService messagesService;

    @Override
    public AttributedString getPrompt() {
        return new AttributedString("%s\n%s".formatted(
                messagesService.getMessage("Shell.prompt.command.input.wait"),
                "test:>")
        );
    }
}
