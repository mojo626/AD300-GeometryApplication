package test;

import org.junit.Test;
import static org.junit.Assert.*;

import src.Triangle;

public class TriangleTest {

	@Test
	public void testCalculateArea() {
		Triangle t = new Triangle(3.0f, 4.0f, 5.0f);
		float expected = 0.5f * 3.0f * 4.0f;
		assertEquals(expected, t.calculateArea(), 1e-6f);

		t = new Triangle(6.0f, 8.0f, 10.0f);
		expected = 0.5f * 6.0f * 8.0f;
		assertEquals(expected, t.calculateArea(), 1e-6f);

		t = new Triangle(5.0f, 12.0f, 13.0f);
		expected = 0.5f * 5.0f * 12.0f;
		assertEquals(expected, t.calculateArea(), 1e-6f);
	}

	@Test
	public void testCalculatePerimeter() {
		Triangle t = new Triangle(2.5f, 3.5f, 5.0f);
		float expected = 2.5f + 3.5f + 5.0f;
		assertEquals(expected, t.calculatePerimeter(), 1e-6f);

		t = new Triangle(5.0f, 6.0f, 10.0f);
		expected = 5.0f + 6.0f + 10.0f;
		assertEquals(expected, t.calculatePerimeter(), 1e-6f);

		t = new Triangle(10.0f, 12.0f, 15.0f);
		expected = 10.0f + 12.0f + 15.0f;
		assertEquals(expected, t.calculatePerimeter(), 1e-6f);
	}

	@Test
	public void testGetName() {
		Triangle t = new Triangle(3.0f, 4.0f, 5.0f);
		assertEquals("Triangle", t.getName());
	}

}
