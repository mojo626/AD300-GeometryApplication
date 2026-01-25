package test;

import org.junit.Test;
import static org.junit.Assert.*;

import src.Rectangle;

public class RectangleTest {

	@Test
	public void testCalculateArea() {
		Rectangle r = new Rectangle(1.0f, 2.0f);
		float expected = 1.0f * 2.0f;
		assertEquals(expected, r.calculateArea(), 1e-6f);

		r = new Rectangle(3.0f, 4.0f);
		expected = 3.0f * 4.0f;
		assertEquals(expected, r.calculateArea(), 1e-6f);

		r = new Rectangle(7.5f, 8.5f);
		expected = 7.5f * 8.5f;
		assertEquals(expected, r.calculateArea(), 1e-6f);
	}

	@Test
	public void testCalculatePerimeter() {
		Rectangle r = new Rectangle(2.5f, 3.5f);
		float expected = 2 * (2.5f + 3.5f);
		assertEquals(expected, r.calculatePerimeter(), 1e-6f);

		r = new Rectangle(5.0f, 6.0f);
		expected = 2 * (5.0f + 6.0f );
		assertEquals(expected, r.calculatePerimeter(), 1e-6f);

		r = new Rectangle(10.0f, 12.0f);
		expected = 2 * (10.0f + 12.0f);
		assertEquals(expected, r.calculatePerimeter(), 1e-6f);
	}

	@Test
	public void testGetName() {
		Rectangle r = new Rectangle(3.0f, 4.0f);
		assertEquals("Rectangle", r.getName());
	}

}
