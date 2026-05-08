package seng201.team0.models.expeditionModels;

public enum ExpeditionType {
    FOREST("Forest","forest.jpg", "An intro to adventuring"),
    CAVE("Cave","cave.jpg", "A deep descent, scary..."),
    CASTLE("Castle","castle.jpg", "A strong fortress stands before you, can you stand up before it?"),
    CRYSTAL_CAVE("Crystal Cave","crystal_cave.jpg", "A strong grasp of the essence of magic required here"),
    TEMPLE("The Temple","temple.jpg", "A treasure-laden temple, many have tried and failed to bolster..."),
    LIBRARY("The Library","library.jpg", "A bountiful source of knowledge, what kind of dangers could lurk?"),
    VOLCANO("Volcano","volcano.jpg", "A treacherous trek, a magnificent plume of magma, ancient treasures from time forgotten...");
    final String name;
    final String path;
    final String label;
    ExpeditionType(String name, String path, String Label){
        this.name = name;
        this.path = path;
        this.label = "";
    }
    public String getName() {
        return name;
    }
    public String getPath() {
        return path;
    }
}
