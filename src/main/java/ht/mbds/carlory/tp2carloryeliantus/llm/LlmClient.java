package ht.mbds.carlory.tp2carloryeliantus.llm;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;


@Dependent
public class LlmClient implements Serializable {

    private ChatMemory chatMemory;
    private Assistant assistant;

    public LlmClient() {
        String apiKey = System.getProperty("GEMINI_KEY", System.getenv("GEMINI_KEY"));
        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash")
                .temperature(0.7)
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }


    public void setSystemRole(String systemRole) {
        chatMemory.clear();
        if (systemRole != null && !systemRole.isBlank()) {
            chatMemory.add(SystemMessage.from(systemRole));
        }
    }


    public String chat(String question) {
        return assistant.chat(question);
    }
}
