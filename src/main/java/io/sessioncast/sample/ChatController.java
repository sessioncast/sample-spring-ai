package io.sessioncast.sample;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST API that uses Spring AI's ChatClient with SessionCast as the ChatModel.
 *
 * Prompts are sent through the SessionCast relay to the CLI agent,
 * which forwards them to the user's local LLM (Bring Your Own AI).
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    /**
     * POST /api/chat
     * Body: { "message": "What is Spring Boot?" }
     */
    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> body) {
        String message = body.get("message");

        String response = chatClient.prompt(message)
                .call()
                .content();

        return Map.of("response", response);
    }

    /**
     * POST /api/chat/code-review
     * Body: { "code": "public class Foo { ... }" }
     */
    @PostMapping("/code-review")
    public Map<String, String> codeReview(@RequestBody Map<String, String> body) {
        String code = body.get("code");

        String response = chatClient.prompt()
                .system("You are a senior code reviewer. Review the code for bugs, style, and best practices.")
                .user(code)
                .call()
                .content();

        return Map.of("review", response);
    }
}
