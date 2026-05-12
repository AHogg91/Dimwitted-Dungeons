package seng201.team0.models.expeditionModels;


/**
 * Represents the various expedition locations available in the game.
 */
public enum ExpeditionType {
    FOREST("Forest","forest.jpg", "An intro to adventuring"), //Might disable label
    CAVE("Cave","cave.jpg", "A deep descent, scary..."),
    CASTLE("Castle","castle.jpg", "A strong fortress stands before you, can you stand up before it?"),
    CRYSTALCAVE("Crystal Cave","crystalcave.jpg", "A strong grasp of the essence of magic required here"),
    TEMPLE("The Temple","temple.jpg", "A treasure-laden temple, many have tried and failed to penetrate..."),
    LIBRARY("The Library","library.jpg", "A bountiful source of knowledge, what kind of dangers could lurk?"),
    VOLCANO("Volcano","volcano.jpg", "A treacherous trek, a magnificent plume of magma, ancient treasures from time forgotten...");
    final String name;
    final String fileName;
    final String label;

    /**
     * @param name, user friendly ver of enumname
     * @param fileName, image file we associate with this type
     * @param label, longer form text that provides a description of this ExpeditionType
     */
    ExpeditionType(String name, String fileName, String label){
        this.name = name;
        this.fileName = fileName;
        this.label = label;
    }

    /**
     * @return a user-friendly version of the enum name.
     * A description
     */
    public String getName() {
        return name;
    }
    /**
     * @return the fileName
     * the image we display on this type selection button.
     *
     */
    public String getFileName() {
        return fileName;
    }
    /**
     * @return the text associated with our ExpeditionTypes
     * NOTE CURRENTLY NOT USED.
     */
    public String getLabel(){
        return label;
    }
}
