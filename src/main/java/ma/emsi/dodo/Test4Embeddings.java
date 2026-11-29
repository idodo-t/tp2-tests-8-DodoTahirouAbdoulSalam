package ma.emsi.dodo;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
// import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15q.BgeSmallEnV15QuantizedEmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;

public class Test4Embeddings {
    public static void main(String[] args) {
        String[][] couples = {
                // Même sens
                {"Le chat dort sur le canapé.", "Un chat fait la sieste sur le sofa."},
                // Sens opposés
                {"J'adore ce film.", "Je déteste ce film."},
                // Sujets différents
                {"La recette demande trois œufs.", "La fusée a décollé ce matin."},
                // Sujets proches
                {"Je prends le train pour aller à Casablanca.", "Le voyage en bus vers Rabat est long."},
                // Même sens, langues différentes
                {"Bonjour, comment allez-vous ?", "Hello, how are you?"},
                // Mêmes mots, sens différent
                {"L'avocat a plaidé au tribunal.", "J'ai mangé un avocat bien mûr."}
        };

        System.out.println("=== Modèle intégré BgeSmallEnV15 ===");
        // Ancien code, sans easy-rag :
        // afficher(new BgeSmallEnV15EmbeddingModel(), couples);
        // Version quantifiée fournie par easy-rag :
        afficher(new BgeSmallEnV15QuantizedEmbeddingModel(), couples);

        EmbeddingModel modeleGoogle = GoogleGenAiEmbeddingModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-embedding-001")
                .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(30))
                .build();

        System.out.println("=== Modèle Google gemini-embedding-001 ===");
        afficher(modeleGoogle, couples);
    }

    private static void afficher(EmbeddingModel modele, String[][] couples) {
        for (String[] couple : couples) {
            Embedding emb1 = modele.embed(couple[0]).content();
            Embedding emb2 = modele.embed(couple[1]).content();
            double similarite = CosineSimilarity.between(emb1, emb2);
            System.out.printf("%.4f | %s | %s%n", similarite, couple[0], couple[1]);
        }
    }
}