package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.ParseCSV;
import but_univ_lille.sae302.model.datas.classes.Iris;

public class ParsingTest {
    @Test
    void parsing_does_populate_list() throws IllegalStateException, IOException
    { 
        List<Classifiable> irisList = ParseCSV.load(new File("res/csv/iris.csv"), Iris.class);
        assertNotNull(irisList);
        assertFalse(irisList.isEmpty());
    }
}
