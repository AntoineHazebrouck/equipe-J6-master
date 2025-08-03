package but_univ_lille.sae302.model.computing;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import com.opencsv.bean.CsvToBeanBuilder;

public abstract class ParseCSV {

    public static List<Classifiable> load(File f, Class<? extends Classifiable> elementClass)
            throws IllegalStateException, IOException {
        return new CsvToBeanBuilder<Classifiable>(Files.newBufferedReader(f.toPath()))
                .withSeparator(',').withType(elementClass).build().parse();
    }
}
