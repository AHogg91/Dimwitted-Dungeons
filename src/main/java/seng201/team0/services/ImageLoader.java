package seng201.team0.services;

import javafx.scene.image.Image;
import javafx.scene.layout.*;
import seng201.team0.models.expeditionModels.ExpeditionType;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static Map<ExpeditionType, Background> expeditionTypeBackgrounds = new HashMap<>();
    public ImageLoader() {
        //if (expeditionTypeBackgrounds == null){loadAllExpeditionTypeBackgrounds();} we just set it above, never null *facepalm*
        if (expeditionTypeBackgrounds.isEmpty()){
            loadAllExpeditionTypeBackgrounds();
        }
    }
    /**
     * Loads all expeditionImages beforehand, because we noticed that everytime we access the hallscreen it
     * buffers for a moment, so instead of reloading every single image over and over, we load them all initially.
     */
    public void loadAllExpeditionTypeBackgrounds(){
        for (ExpeditionType type : ExpeditionType.values()){
            try (InputStream stream = getClass().getResourceAsStream("/images/" +type.getFileName())) {
                if (stream == null){
                    throw new RuntimeException("No image found at "+type.getFileName());
                }
                Image img = new Image(stream);
                BackgroundImage bImg = new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, new BackgroundSize(100,100,true,true,true,true));
                Background bg = new Background(bImg);
                expeditionTypeBackgrounds.put(type,bg);

            } catch (Exception e) {
                throw new RuntimeException("Error with stream for " +type.name(),e);
            }
        }
    }
    public Background getExpediitonTypeBackground(ExpeditionType type){
        return expeditionTypeBackgrounds.get(type);
    }
}
