package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Point;

class PointTest {
	Point p;
	
	@BeforeEach
	void init() {
		this.p = new Point(20.0, 30.0, "Versicolor");
	}

	@Test
	void test_get_and_set_x() {
		assertEquals(20.0, p.getX());
		p.setX(25.0);
		assertEquals(25.0, p.getX());
	}
	
	@Test
	void test_get_and_set_y() {
		assertEquals(30.0, p.getY());
		p.setY(35.0);
		assertEquals(35.0, p.getY());
	}
	
	@Test
	void test_get_and_set_subject() {
		assertEquals("Versicolor", p.getSubject());
		p.setSubject("Autre");
		assertEquals("Autre", p.getSubject());
	}

}
