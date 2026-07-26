package me.lel.royalehelper;

import java.net.URI;
import java.net.URL;

@SuppressWarnings("SpellCheckingInspection")
public class ClashRoyaleCard {
    private final String name;
    private final int elixerCost;
    private final URI icon;

    public static ClashRoyaleCard create(String name, int elixerCost, String icon) {
        return new ClashRoyaleCard(name, elixerCost, icon);
    }

    public ClashRoyaleCard(String name, int elixerCost, String icon) {
        this.name = name;
        this.elixerCost = elixerCost;
        this.icon = Utils.nullIfException(() -> new URI(icon));
    }

    public void deployed() {}

    public String getName() {
        return name;
    }

    public int getElixerCost() {
        return elixerCost;
    }

    public URI getIcon() {
        return icon;
    }
}
