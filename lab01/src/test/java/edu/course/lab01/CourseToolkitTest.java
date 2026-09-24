package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseToolkitTest {

    // ---------- isEven ----------

    @Test
    void returnsTrueForPositiveEvenNumber() {
        assertTrue(CourseToolkit.isEven(4));
    }

    @Test
    void returnsFalseForPositiveOddNumber() {
        assertFalse(CourseToolkit.isEven(5));
    }

    @Test
    void returnsTrueForZero() {
        assertTrue(CourseToolkit.isEven(0));
    }

    @Test
    void returnsTrueForNegativeEvenNumber() {
        assertTrue(CourseToolkit.isEven(-8));
    }

    // ---------- isPrime ----------

    @Test
    void isPrimeReturnsFalseForNumbersLessThanTwo() {
        assertFalse(CourseToolkit.isPrime(-5));
        assertFalse(CourseToolkit.isPrime(0));
        assertFalse(CourseToolkit.isPrime(1));
    }

    @Test
    void isPrimeReturnsTrueForTwo() {
        assertTrue(CourseToolkit.isPrime(2));
    }

    @Test
    void isPrimeReturnsFalseForCompositeNumbers() {
        assertFalse(CourseToolkit.isPrime(4));
        assertFalse(CourseToolkit.isPrime(9));
        assertFalse(CourseToolkit.isPrime(15));
    }

    @Test
    void isPrimeHandlesSquaresOfPrimes() {
        assertFalse(CourseToolkit.isPrime(49));
        assertFalse(CourseToolkit.isPrime(121));
    }

    @Test
    void isPrimeReturnsTrueForLargePrime() {
        assertTrue(CourseToolkit.isPrime(97));
    }

    // ---------- isPalindrome ----------

    @Test
    void isPalindromeReturnsTrueForSimplePalindrome() {
        assertTrue(CourseToolkit.isPalindrome("radar"));
    }

    @Test
    void isPalindromeIsCaseSensitive() {
        assertFalse(CourseToolkit.isPalindrome("Radar"));
    }

    @Test
    void isPalindromeConsidersSpaces() {
        assertFalse(CourseToolkit.isPalindrome("а роза"));
    }

    @Test
    void isPalindromeThrowsForNull() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.isPalindrome(null));
    }

    // ---------- average ----------

    @Test
    void averageReturnsCorrectValue() {
        assertEquals(3.0, CourseToolkit.average(new int[]{1, 2, 3, 4, 5}), 1e-9);
    }

    @Test
    void averageWorksWithNegativeNumbers() {
        assertEquals(-2.0, CourseToolkit.average(new int[]{-1, -2, -3}), 1e-9);
    }

    @Test
    void averageThrowsForNull() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(null));
    }

    @Test
    void minReturnsSmallestValue() {
        assertEquals(-3, CourseToolkit.min(new int[]{1, -3, 5, 0}));
    }

    @Test
    void maxReturnsLargestValue() {
        assertEquals(5, CourseToolkit.max(new int[]{1, -3, 5, 0}));
    }

    @Test
    void minThrowsForEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.min(new int[]{}));
    }

    @Test
    void maxThrowsForNull() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.max(null));
    }


    @Test
    void averageThrowsForEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(new int[]{}));
    }

    @Test
    void averageDoesNotModifyArray() {
        int[] original = {1, 2, 3};
        int[] copy = original.clone();
        CourseToolkit.average(original);
        assertArrayEquals(copy, original);
    }
}