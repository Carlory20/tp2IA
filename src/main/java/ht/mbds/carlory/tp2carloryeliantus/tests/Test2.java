package ht.mbds.carlory.tp2carloryeliantus.tests;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.output.TokenUsage;

import java.util.List;

public class Test2 {

    private static final double COUT_INPUT_PAR_MILLION  = 0.10;
    private static final double COUT_OUTPUT_PAR_MILLION = 0.40;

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

        ChatRequest request = ChatRequest.builder()
                .messages(List.of(UserMessage.from(question)))
                .build();

        ChatResponse response = model.chat(request);

        System.out.println("Question : " + question);
        System.out.println("Réponse  : " + response.aiMessage().text());

        TokenUsage tokens = response.tokenUsage();
        int input  = tokens.inputTokenCount();
        int output = tokens.outputTokenCount();
        int total  = tokens.totalTokenCount();

        System.out.println("\n--- Utilisation des tokens ---");
        System.out.println("Tokens d'entrée  : " + input);
        System.out.println("Tokens de sortie : " + output);
        System.out.println("Total            : " + total);

        double coutInput  = (input  / 1_000_000.0) * COUT_INPUT_PAR_MILLION;
        double coutOutput = (output / 1_000_000.0) * COUT_OUTPUT_PAR_MILLION;
        double coutTotal  = coutInput + coutOutput;

        System.out.printf("%n--- Coût estimé (gemini-2.5-flash) ---%n");
        System.out.printf("Coût entrée      : $%.8f%n", coutInput);
        System.out.printf("Coût sortie      : $%.8f%n", coutOutput);
        System.out.printf("Coût total       : $%.8f%n", coutTotal);
        System.out.printf("Nb requêtes / 1$ : %.0f%n",  1.0 / coutTotal);
    }
}
