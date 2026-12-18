package tasktest;

import org.junit.jupiter.api.Test;
import task.WarnUpTaskMethod;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WarnUpTaskMethodTest {

    @Test
    public void testThatGetTheSecondLargestNumberInAnArray() {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int actual = WarnUpTaskMethod.getSecondLargestNumberInAnArray(numbers);
        int  expected = 9;

        assertEquals(actual, expected);

    }
    @Test
    public void testThatReturnminusOneAsSecondLargestNumberInAnArray() {
        int[] numbers = {5,5,5,5,5,5,5,5};
        int actual = WarnUpTaskMethod.getSecondLargestNumberInAnArray(numbers);
        int  expected = -1;

        assertEquals(actual, expected);
    }
    @Test
    public void testThatReturnZeroAsSecondLargestNumberInAnArray() {
        int[] numbers = {-1, -2, -3, -4, -5, -6, -7, -8, 1, 0};
        int actual = WarnUpTaskMethod.getSecondLargestNumberInAnArray(numbers);
        int expected = 0;

        assertEquals(actual, expected);
    }
    @Test
    public void testThatReturnFalseIfItContainNoneLetterForPalindrome(){
        String word = " ";
        boolean actual = WarnUpTaskMethod.CheckIfItIsAPalindrome(word);
        boolean expected = true;
        assertEquals(actual, expected);
    }
    @Test
    public void testThatCheckIfItIsAPalindrome(){
        String word = "madam";
        boolean actual = WarnUpTaskMethod.CheckIfItIsAPalindrome(word);
        boolean expected = true;
        assertEquals(actual, expected);
    }

    @Test
    public void testThatCheckIsAnagram(){
        String firstWord = "listen";
        String secondWord = "silent";
        boolean actual = WarnUpTaskMethod.CheckIsAnagram(firstWord, secondWord);
        boolean expected = true;
        assertEquals(actual, expected);
    }
    @Test
    public void testThatCheckAndReturnFalseNotIsAnagram(){
        String firstWord = "car";
        String secondWord = "rat";
        boolean actual = WarnUpTaskMethod.CheckIsAnagram(firstWord, secondWord);
        boolean expected = false;
        assertEquals(actual, expected);
    }
    @Test
    public void testThatReturnFalseNotIsAnagram(){
        String firstWord = "aab";
        String secondWord = "abb";
        boolean actual = WarnUpTaskMethod.CheckIsAnagram(firstWord, secondWord);
        boolean expected = false;
        assertEquals(actual, expected);
    }
    @Test
    public void testThatRemoveDuplicatesInASortedArrayAndReturnNewSizeOfArray(){
        int[] numbers = {1,1,2,3,3,3,4};
        int actual = WarnUpTaskMethod.RemoveDuplicatesInASortedArrayAndReturnNewSizeOfArray(numbers);
        int expected = 4;
        assertEquals(actual, expected);
    }
    @Test
    public void testThatReturnZeroWhenElementIsNullInDuplicatesInASortedArray(){
        int[] numbers = null;
        int actual = WarnUpTaskMethod.RemoveDuplicatesInASortedArrayAndReturnNewSizeOfArray(numbers);
        int expected = 0;
        assertEquals(actual, expected);
    }
    @Test
    public void testThatReturnZeroWhenArrayLengthIsZero(){
        int[] numbers = {};
        int actual = WarnUpTaskMethod.RemoveDuplicatesInASortedArrayAndReturnNewSizeOfArray(numbers);
        int expected = 0;
        assertEquals(actual, expected);
    }
    @Test
    public void testThatGetTheIndexOfTwoSumInAnArray(){
        int[] numbers = {2,7,11,15,19};
        int target = 9;
        int[] actual = WarnUpTaskMethod.GetTheIndexOfTwoSumInAnArray(numbers, target);
        int[] expected = {0,1};
        assertArrayEquals(actual, expected);
    }
    @Test
    public void testThatReturnsMinusOneWhenTargetIsNotFoundInTwoSumInAnArray(){
        int[] numbers = {1,2};
        int target = 10;
        int[] actual = WarnUpTaskMethod.GetTheIndexOfTwoSumInAnArray(numbers, target);
        int[] expected = {-1,-1};
        assertArrayEquals(actual, expected);
    }

    @Test
    public void testThatReturnsNullWhenTargetOrArrayIsEmptyTwoSumInAnArray(){
        int[] numbers = {};
        int target = 0;
        int[] actual = WarnUpTaskMethod.GetTheIndexOfTwoSumInAnArray(numbers, target);
        int[] expected = null;
        assertArrayEquals(actual, expected);
    }
    @Test
    public void testThatTrueIfTheBracketsAreComplete(){
        String bracket ="{[()]}";
        boolean actual = WarnUpTaskMethod.ReturnTrueIfTheBracketsAreComplete(bracket);
        boolean expected = true;
        assertEquals(actual, expected);
    }

    @Test
    public void testThatGetTheMin(){
        String[] words={"car", "race","Juggle","meedl"};
        String actual = WarnUpTaskMethod.minimumWord(words);
        String expected = "car";
        assertEquals(actual, expected);
    }

}
