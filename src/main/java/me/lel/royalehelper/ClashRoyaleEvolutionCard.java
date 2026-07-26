package me.lel.royalehelper;

import java.net.URI;
import java.net.URL;

@SuppressWarnings("SpellCheckingInspection")
public class ClashRoyaleEvolutionCard extends ClashRoyaleCard {
    private final URI evolutionIcon;

    private boolean isUnlocked;
    private int deploymentCount;

    public static ClashRoyaleCard create(String name, int elixerCost, String icon, String evolutionIcon) {
        return new ClashRoyaleEvolutionCard(name, elixerCost, icon, evolutionIcon);
    }

    public static ClashRoyaleCard fromClashRoyaleCard(ClashRoyaleCard card, String evolutionIcon) {
        if (card.getIcon() == null) {
            return new ClashRoyaleEvolutionCard(card.getName(), card.getElixerCost(), null, evolutionIcon);
        }
        return new ClashRoyaleEvolutionCard(card.getName(), card.getElixerCost(), card.getIcon().toString(), evolutionIcon);
    }

    public ClashRoyaleEvolutionCard(String name, int elixerCost, String icon, String evolutionIcon) {
        super(name, elixerCost, icon);

        this.isUnlocked = false;
        this.deploymentCount = 0;
        this.evolutionIcon = Utils.nullIfException(() -> new URI(evolutionIcon));;
    }

    @Override
    public void deployed() {
        if (!isUnlocked) {
            this.deploymentCount++;
        }
    }

    public void evolved() {
        this.isUnlocked = true;
    }

    public URI getEvolutionIcon() {
        return evolutionIcon;
    }

    public int getDeploymentCount() {
        return deploymentCount;
    }
}
