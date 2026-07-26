package me.lel.royalehelper;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("SpellCheckingInspection")
public class ClashRoyaleCardDeserializer implements JsonDeserializer<ClashRoyaleCard> {

    @Override
    @SuppressWarnings("unchecked")
    public ClashRoyaleCard deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject jsonCardObject = json.getAsJsonObject();
        Map<String, String> icons = new Gson().fromJson(jsonCardObject.get("iconUrls"), Map.class);

        ClashRoyaleCard card = ClashRoyaleCard.create(
                jsonCardObject.get("name").getAsString(),
                (jsonCardObject.get("elixirCost") == null) ? -1 : jsonCardObject.get("elixirCost").getAsInt(),
                icons.get("medium"));

        return (jsonCardObject.get("maxEvolutionLevel") != null) ? card : ClashRoyaleEvolutionCard.fromClashRoyaleCard(card, icons.get("evolutionMedium"));
    }
}
