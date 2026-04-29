package ht.mbds.carlory.tp2carloryeliantus.jsf;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class Bb implements Serializable {

    @Inject
    private LlmService llmService;

    private String roleSysteme;
    private boolean roleSystemeChangeable = true;
    private String question;
    private String reponse;
    private StringBuilder conversation = new StringBuilder();

    // Stocké comme String[] {role, contenu} pour la sérialisation (@ViewScoped)
    private List<String[]> messageHistory = new ArrayList<>();

    public List<String> getRolesSysteme() {
        return List.of(
                "Tu es un assistant utile et bienveillant.",
                "Tu es un traducteur professionnel.",
                "Tu es un guide touristique passionné."
        );
    }

    public void envoyer() {
        reponse = llmService.envoyer(construireMessages());

        if (roleSystemeChangeable) {
            if (roleSysteme != null && !roleSysteme.isEmpty()) {
                messageHistory.add(new String[]{"system", roleSysteme});
            }
            roleSystemeChangeable = false;
        }
        messageHistory.add(new String[]{"user", question});
        messageHistory.add(new String[]{"ai", reponse});

        afficherConversation();
    }

    public void nouveauChat() {
        try {
            FacesContext.getCurrentInstance().getExternalContext()
                    .redirect("index.xhtml");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<ChatMessage> construireMessages() {
        List<ChatMessage> messages = new ArrayList<>();

        if (messageHistory.isEmpty() && roleSysteme != null && !roleSysteme.isEmpty()) {
            messages.add(SystemMessage.from(roleSysteme));
        }

        for (String[] entry : messageHistory) {
            switch (entry[0]) {
                case "system" -> messages.add(SystemMessage.from(entry[1]));
                case "user"   -> messages.add(UserMessage.from(entry[1]));
                case "ai"     -> messages.add(AiMessage.from(entry[1]));
            }
        }

        messages.add(UserMessage.from(question));
        return messages;
    }

    private void afficherConversation() {
        conversation.append("Vous : ").append(question).append("\n\n");
        conversation.append("IA   : ").append(reponse).append("\n\n");
        conversation.append("---\n\n");
    }

    public String getRoleSysteme() { return roleSysteme; }
    public void setRoleSysteme(String roleSysteme) { this.roleSysteme = roleSysteme; }
    public boolean isRoleSystemeChangeable() { return roleSystemeChangeable; }
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
    public String getReponse() { return reponse; }
    public String getConversation() { return conversation.toString(); }
}
