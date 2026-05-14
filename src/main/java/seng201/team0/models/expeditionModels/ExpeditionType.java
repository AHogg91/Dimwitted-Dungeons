package seng201.team0.models.expeditionModels;


/**
 * Represents the various expedition locations available in the game.
 */
public enum ExpeditionType {
    /** Forest expedition type */
    FOREST("Forest","forest.jpg", "An intro to adventuring"), //Might disable label
    /** Cave expedition type */
    CAVE("Cave","cave.jpg", "A deep descent, scary..."),
    /** Castle expedition type */
    CASTLE("Castle","castle.jpg", "A strong fortress stands before you, can you stand up before it?"),
    /** Crystal cave expedition type */
    CRYSTALCAVE("Crystal Cave","crystalcave.jpg", "A strong grasp of the essence of magic required here"),
    /** Temple expedition type */
    TEMPLE("The Temple","temple.jpg", "A treasure-laden temple, many have tried and failed to penetrate..."),
    /** Library expedition type */
    LIBRARY("The Library","library.jpg", "A bountiful source of knowledge, what kind of dangers could lurk?"),
    /** Volcano expedition type */
    VOLCANO("Volcano","volcano.jpg", "A treacherous trek, a magnificent plume of magma, ancient treasures from time forgotten...");
    /** String of the expedition type name */
    final String name;
    /** String of the filename of expedition type image */
    final String fileName;
    /** String of the label of expedition type */
    final String label;

    /**
     * Constructor for expedition type.
     * @param name, user friendly version of enum name
     * @param fileName, image file we associate with this type
     * @param label, longer form text that provides a description of this ExpeditionType
     */
    ExpeditionType(String name, String fileName, String label){
        this.name = name;
        this.fileName = fileName;
        this.label = label;
    }

    /**
     * Getter for the enum name
     * @return String which is a user-friendly version of the enum name.
     */
    public String getName() {
        return name;
    }

    /**
     * Getter for the filename of the image to display
     * @return the fileName of the image we display on this type selection button.
     */
    public String getFileName() {
        return fileName;
    }
    /**
     * Getter for the label associated with our expedition types.
     * @return String which is the text associated with our ExpeditionTypes
     */
    public String getLabel(){
        return label;
    }
}
