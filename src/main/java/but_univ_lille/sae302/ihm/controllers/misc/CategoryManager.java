package but_univ_lille.sae302.ihm.controllers.misc;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;

import but_univ_lille.sae302.model.computing.Classifiable;

public class CategoryManager {
    public List<Classifiable> parseElements(String path, Class<? extends Classifiable> templateClass) throws IOException {
        HeaderColumnNameMappingStrategy<Classifiable> ms = new HeaderColumnNameMappingStrategy<>();
        ms.setType(templateClass);

        Reader reader = Files.newBufferedReader(Paths.get(path));
        CsvToBean<Classifiable> cb = new CsvToBeanBuilder<Classifiable>(reader).withType(templateClass)
                .withMappingStrategy(ms).build();
        return cb.parse();
    }

    public Set<Object> categories(List<Classifiable> elements) {
        Set<Object> encounteredCategories = new HashSet<>();
        for (Classifiable e : elements) {
            encounteredCategories.add(e.getToClassify());
        }
        return encounteredCategories;
    }

    public int numberOfElementsInCategory(List<Classifiable> elements, Object category) {
        int count = 0;
        for (Classifiable e : elements) {
            if (e.getToClassify().equals(category)) {
                count += 1;
            }
        }
        return count;
    }

    protected Map<Object, Integer> numberOfElementsByCategory(List<Classifiable> elements) {
        Map<Object, Integer> count = new HashMap<>();
        for (Object object : categories(elements)) {
            count.put(object, numberOfElementsInCategory(elements, object));
        }
        return count;
    }

    protected List<Object> sortedCategories(List<Classifiable> elements) {
        List<Object> sorted = new ArrayList<>();
        numberOfElementsByCategory(elements).entrySet().stream()
                .sorted(Map.Entry.comparingByValue()).forEach(entry -> sorted.add(entry.getKey()));
        return sorted;
    }

    public List<Object> categoriesMaxTen(List<Classifiable> elements) {
        if (sortedCategories(elements).size() > 10) {
            return sortedCategories(elements).subList(0, 10);
        }
        return sortedCategories(elements);
    }
}
