package but_univ_lille.sae302.ihm.controllers.misc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.datas.contained_classes.IrisContainer;

class CategoryManagerTest {
    Classifier model;
    CategoryManager categoryManager;
    List<Object> categories;

    @BeforeEach
    void setUp()
    {
        model = new Classifier();
        model.setCurrentClass(new IrisContainer());
        
        categoryManager = new CategoryManager();
        Set<Object> temp = new HashSet<>();
        for (Classifiable object : model.getDatas()) {
            temp.add(object.getToClassify());
        }
        categories = new ArrayList<>(temp);

    }

    @Test
    void there_are_three_categories()
    {
        assertEquals(3, categories.size());
        assertEquals(3, categoryManager.categories(model.getDatas()).size());
    }
    
    @Test
    void categories_should_list_all_categories()
    {
        assertNotNull(categoryManager.categories(model.getDatas()));
        assertFalse(categoryManager.categories(model.getDatas()).isEmpty());

        assertTrue(categoryManager.categories(model.getDatas()).containsAll(categories));
    }

    @Test
    void number_of_elements_by_category()
    {
        assertEquals(50, categoryManager.numberOfElementsInCategory(model.getDatas(), categories.get(0)));
        assertEquals(50, categoryManager.numberOfElementsInCategory(model.getDatas(), categories.get(1)));
        assertEquals(50, categoryManager.numberOfElementsInCategory(model.getDatas(), categories.get(2)));
    }
}
