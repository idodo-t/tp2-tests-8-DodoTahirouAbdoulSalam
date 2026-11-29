package ma.emsi.dodo;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

import java.time.Duration;

public class Test1 {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        // Création du modèle avec un builder
        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .timeout(Duration.ofSeconds(60))
                .build();

        poser(modele, "Traduis 'bonjour' en anglais");
        poser(modele, "Quelle heure est-il ?");
        // Deux questions indépendantes : aucune mémoire
        poser(modele, "Bonjour, je m'appelle Abdoul Salam.");
        poser(modele, "Quel est mon nom ?");
    }

    private static void poser(ChatModel modele, String question) {
        System.out.println("\nQuestion : " + question);
        System.out.println("Réponse : " + modele.chat(question));
    }
}