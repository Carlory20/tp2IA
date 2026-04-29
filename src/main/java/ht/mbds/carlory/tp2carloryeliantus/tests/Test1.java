package ht.mbds.carlory.tp2carloryeliantus.tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

public class Test1 {

    public static void main(String[] args) {
        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-2.5-flash")
                .temperature(0.7)
                .build();

        String question = "Quelle est la capitale de la France ?";
        System.out.println("Question : " + question);

        String reponse = model.chat(question);
        System.out.println("Réponse  : " + reponse);
    }
}
