package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.expeditionModels.ExpeditionType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExpeditionTypeTest {
    private final ExpeditionType expeditionTypeTester = ExpeditionType.FOREST;

    // just basic getters test due to JaCoCo wanting coverage

    @Test
    void getNameTest() {
        assertEquals("Forest", expeditionTypeTester.getName());
    }

    @Test
    void getFileNameTest() {
        assertEquals("forest.jpg", expeditionTypeTester.getFileName());
    }

    @Test
    void getLabelTest() {
        assertEquals("An intro to adventuring", expeditionTypeTester.getLabel());
    }

}
