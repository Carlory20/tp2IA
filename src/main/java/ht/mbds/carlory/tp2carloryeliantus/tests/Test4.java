package ht.mbds.carlory.tp2carloryeliantus.tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.googleai.GoogleAiEmbeddingModel;
import dev.langchain4j.model.googleai.GoogleAiEmbeddingModel.TaskType;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;


public class Test4 {

    public static void main(String[] args) {
        String llmKey = System.getenv("GEMINI_KEY");
        if (llmKey == null) {
            System.out.println("La variable d'environnement GEMINI_KEY n'est pas définie.");
            return;
        }

        EmbeddingModel model = GoogleAiEmbeddingModel.builder()
                .apiKey(llmKey)
                .modelName("gemini-embedding-001")
                .taskType(TaskType.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(30))
                .maxRetries(3)
                .build();

        String[][] paires = {
                {"Le chat mange.", "Le félin se nourrit."},
                {"Le chat mange.", "La voiture roule vite."},
                {"Bonjour, comment ça va ?", "Hello, how are you?"},
                {"Paris est la capitale de la France.", "La Tour Eiffel se trouve en France."},
        };

        for (String[] paire : paires) {
            Response<Embedding> r1 = model.embed(paire[0]);
            Response<Embedding> r2 = model.embed(paire[1]);

            double similarite = CosineSimilarity.between(r1.content(), r2.content());
            System.out.printf("Phrase 1 : %s%n", paire[0]);
            System.out.printf("Phrase 2 : %s%n", paire[1]);
            System.out.printf("Similarité cosinus : %.4f%n%n", similarite);
        }
    }
}
