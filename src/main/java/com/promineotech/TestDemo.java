package com.promineotech;
import java.util.Random;


public class TestDemo {

  /**
   * Adds two positive integers.
   * @param a first number
   * @param b second number
   * @return sum of a and b
   * @throws IllegalArgumentException if either number is <= 0
   */
  public int addPositive(int a, int b) {
    if (a <= 0 || b <= 0) {
      throw new IllegalArgumentException("Both parameters must be positive!");
    }
    return a + b;
  }


/**
 * Multiplies two numbers.
 */
public int multiply(int a, int b) {
  return a * b;
}
int getRandomInt() {
	  Random random = new Random();
	  return random.nextInt(10) + 1;
	}

	public int randomNumberSquared() {
	  int value = getRandomInt();
	  return value * value;
	}

}