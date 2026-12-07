package fr.urn.mastersime.command;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;

@RequestScoped
public class CommandSelector {
    @Inject
    private RandomGalleryCommand randomCommand;
    @Inject
    private CustomGalleryCommand customCommand;
    private String page;
    public void setPage(String page) {
        this.page = page;
    }

    @Produces @Selected @RequestScoped
    public Command getCommand() {
        if ("select".equals(page) || "custom".equals(page)) {
            return customCommand;
        }
        return randomCommand;
    }
}