package ma.emsi.dodo;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;

public class Test3Traducteur {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        // Template avec 1 variable : le texte à traduire
        PromptTemplate template1 = PromptTemplate.from(
                "Traduis le texte suivant en anglais : {{texte}}");
        Prompt prompt1 = template1.apply(Map.of(
                "texte", "J'étudie l'intelligence artificielle à Rabat."));
        System.out.println(modele.chat(prompt1.text()));

        // Template avec 2 variables : la langue et le texte
        PromptTemplate template2 = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}");
        Prompt prompt2 = template2.apply(Map.of(
                "langue", "espagnol",
                "texte", "J'étudie l'intelligence artificielle à Rabat."));
        System.out.println(modele.chat(prompt2.text()));
    }
}