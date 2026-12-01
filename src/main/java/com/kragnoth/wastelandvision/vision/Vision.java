package com.kragnoth.wastelandvision.vision;

import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.Map;

/**
 * A parsed vision folder: config/wastelandvision/visions/<id>/vision.json (+ assets/).
 * Rules and atmosphere stay as JSON here and are compiled on the client when the vision is used,
 * because rules reference tags, which only exist once a world is loaded.
 */
public record Vision(String id, String displayName, String description, Path folder, JsonObject json,
                     Map<String, StandIn> standins, Map<String, VisionItem> items) {
    /** {@code "lock_only": true}: never picked by the toggle/cycle keys, only shown while a server lock holds it on
     *  (e.g. visions another mod switches on and off). 0.24.6. */
    public boolean lockOnly() {
        return json != null && json.has("lock_only") && json.get("lock_only").isJsonPrimitive() && json.get("lock_only").getAsBoolean();
    }
}
