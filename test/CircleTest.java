package test;

import org.junit.Test;
import static org.junit.Assert.*;

import src.Circle;

public class CircleTest {

	@Test
	public void testCalculateArea() {
		Circle c = new Circle(1.0f);
		float expected = (float) (Math.PI * 1.0 * 1.0);
		assertEquals(expected, c.calculateArea(), 1e-6f);

		c = new Circle(3.0f);
		expected = (float) (Math.PI * 3.0 * 3.0);
		assertEquals(expected, c.calculateArea(), 1e-6f);

		c = new Circle(7.5f);
		expected = (float) (Math.PI * 7.5 * 7.5	);
		assertEquals(expected, c.calculateArea(), 1e-6f);
	}

	@Test
	public void testCalculatePerimeter() {
		Circle c = new Circle(2.5f);
		float expected = (float) (2 * Math.PI * 2.5);
		assertEquals(expected, c.calculatePerimeter(), 1e-6f);

		c = new Circle(5.0f);
		expected = (float) (2 * Math.PI * 5.0);
		assertEquals(expected, c.calculatePerimeter(), 1e-6f);

		c = new Circle(10.0f);
		expected = (float) (2 * Math.PI * 10.0);
		assertEquals(expected, c.calculatePerimeter(), 1e-6f);
	}

	@Test
	public void testGetName() {
		Circle c = new Circle(3.0f);
		assertEquals("Circle", c.getName());
	}

}
