package ma.enset.chatbotservice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatBotController {

    private final ChatClient chatClient;

    public ChatBotController(ChatClient.Builder builder, ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = builder
                .defaultSystem("Tu es un assistant bancaire intelligent. Utilise les outils MCP disponibles pour consulter les bénéficiaires et les virements et réponds de manière claire et concise en français.")
                .defaultToolCallbacks(toolCallbackProvider)
                .build();
    }

    @GetMapping
    public String chat(@RequestParam(defaultValue = "Liste tous les bénéficiaires") String query) {
        return chatClient.prompt()
                .user(query)
                .call()
                .content();
    }
}
