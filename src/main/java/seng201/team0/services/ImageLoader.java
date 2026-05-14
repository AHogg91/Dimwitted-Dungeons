package seng201.team0.services;

import javafx.scene.image.Image;
import javafx.scene.layout.*;
import seng201.team0.models.expeditionModels.ExpeditionType;
import seng201.team0.services.expeditionServices.ExpeditionCreator;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * A class that's meant to initially load, then store all the Images we associate with our given ExpeditionTypes.
 * Note that the dictionary (map) is static, once it's loaded, it's fully loaded.
 * There are no scenarios where we 'lose' images or types, so the page won't ever need to reload.
 * Loaded in {@link seng201.team0.gui.controllers.ExpeditionController}
 */
public class ImageLoader {
    private static Map<ExpeditionType, Background> expeditionTypeBackgrounds = new HashMap<>(); /**The map indicated above */
    public ImageLoader() {
        if (expeditionTypeBackgrounds.isEmpty()){ //Will only run on the first instance of this class
            loadAllExpeditionTypeBackgrounds();
        }
    }
    /**
     * Loads all expeditionImages beforehand, because we noticed that everytime we access the hallscreen it
     * buffers for a moment, so instead of reloading every single image over and over, we load them all initially.
     * Note, I do NOT know how to test this, it would either be, creating a new JSON file to test from, or just using the already working ones?
     */
    public void loadAllExpeditionTypeBackgrounds(){
        for (ExpeditionType type : ExpeditionType.values()){ //Just iterates through enum
            InputStream stream = ImageLoader.class.getResourceAsStream("/images/" +type.getFileName());
            if (stream == null) {
                throw new RuntimeException("No image found at " + type.getFileName());
            }
            Image img = new Image(stream); //Creates image using URL
            BackgroundImage bImg = new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, new BackgroundSize(100, 100, true, true, true, true));
            Background bg = new Background(bImg);
            expeditionTypeBackgrounds.put(type, bg);
        }
    }

    /**
     * Getter for the expedition type background images
     * @param type Expedition type enum
     * @return the background image mapped with the expedition type.
     */
    public Background getExpediitonTypeBackground(ExpeditionType type){
        return expeditionTypeBackgrounds.get(type);
    }
}
