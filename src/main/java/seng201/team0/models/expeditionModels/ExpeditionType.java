package seng201.team0.models.expeditionModels;

public enum ExpeditionType {
    FOREST("Forest","forest.jpg"),
    CAVE("Cave","cave.jpg"),
    CASTLE("Castle","castle.jpg"),
    CRYSTAL_CAVE("Crystal Cave","crystal_cave.jpg");
    final String name;
    final String path;
    ExpeditionType(String name, String path){
        this.name = name;
        this.path = path;
    }
    public String getName() {
        return name;
    }
    public String getPath() {
        return path;
    }
}
