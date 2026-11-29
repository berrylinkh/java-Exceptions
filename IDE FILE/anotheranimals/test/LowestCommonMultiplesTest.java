import anotheranimal.LowestCommonMultiples;

public class LowestCommonMultiplesTest {
        @Test
        void testThatReturnTheLowestCommonMultiples(){
            int[] numbers = {8, 10, 24};
            int expected = LowestCommonMultiples.ReturnTheLowestCommonMultiples(numbers);
            int actual = 120;

            assertEquals (actual, expected);
        }
    }
