package ht.mbds.carlory.tp2carloryeliantus.tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.List;
import java.util.Map;

public class Test3 {

    public static void main(String[] args) {
        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-2.5-flash")
                .temperature(0.7)
                .build();

        PromptTemplate template = PromptTemplate.from(
                "Traduis le texte suivant en anglais : {{text}}"
        );

        String texteATraduire = "Bonjour, comment allez-vous aujourd'hui ? J'espère que tout va bien.";
        Prompt prompt = template.apply(Map.of("text", texteATraduire));

        System.out.println("Texte original : " + texteATraduire);

        ChatRequest request = ChatRequest.builder()
                .messages(List.of(prompt.toUserMessage()))
                .build();
        ChatResponse response = model.chat(request);

        System.out.println("Traduction     : " + response.aiMessage().text());
    }
}
