package ht.mbds.carlory.tp2carloryeliantus.tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

public class Test1 {

    public static void main(String[] args) {
        String llmKey = System.getenv("GEMINI_KEY");
        if (llmKey == null) {
            System.out.println("La variable d'environnement GEMINI_KEY n'est pas définie.");
            return;
        }

        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(llmKey)
                .modelName("gemini-2.5-flash")
                .temperature(0.7)
                .maxRetries(5)
                .build();

        String question = "Quelle est la capitale de la France ?";
        System.out.println("Question : " + question);

        String reponse = model.chat(question);
        System.out.println("Réponse  : " + reponse);
    }
}
