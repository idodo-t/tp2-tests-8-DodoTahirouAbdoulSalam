package ma.emsi.dodo;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiTokenUsage;
import dev.langchain4j.model.output.TokenUsage;

public class Test2Couts {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        // Même question que pour le test 1
        UserMessage message = UserMessage.from("Traduis 'bonjour' en anglais");
        ChatResponse reponse = modele.chat(message);
        System.out.println(reponse.aiMessage().text());

        // Nombre de tokens utilisés
        TokenUsage usage = reponse.tokenUsage();
        int entree = usage.inputTokenCount();
        int sortie = usage.outputTokenCount();

        // Les tokens de réflexion sont comptés en plus de la sortie
        int reflexion = 0;
        if (usage instanceof GoogleGenAiTokenUsage u && u.thoughtsTokenCount() != null) {
            reflexion = u.thoughtsTokenCount();
        }

        // Prix en dollars par million de tokens (page du TP, 21/10/2026)
        double prixEntree = 0.30;
        double prixSortie = 2.50;
        double cout = (entree * prixEntree + (sortie + reflexion) * prixSortie) / 1_000_000;

        System.out.println("Tokens en entrée : " + entree);
        System.out.println("Tokens en sortie : " + sortie);
        System.out.println("Tokens de réflexion : " + reflexion);
        System.out.printf("Coût : %.8f $%n", cout);
        System.out.println("Requêtes pour 1 $ : " + (long) Math.ceil(1 / cout));
    }
}