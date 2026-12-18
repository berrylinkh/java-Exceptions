package task;


import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WarnUpTaskMethod {
    public static int getSecondLargestNumberInAnArray(int[] numbers) {
        int largestNumber = -1;
        int secondLargestNumber = -1;
        int count = 0;
        for (int index = 0; index < numbers.length; index++) {
            int currentNumber = numbers[index];
            if (currentNumber > largestNumber) {
                secondLargestNumber = largestNumber;
                largestNumber = numbers[index];
            } else if (currentNumber < largestNumber && currentNumber > secondLargestNumber) {
                secondLargestNumber = currentNumber;
            }
        }
        return secondLargestNumber;

    }

    public static boolean CheckIfItIsAPalindrome(String word) {
        boolean palindrome = false;
        if (word == null) {
            return true;
        }
        String convertedWord = word.toLowerCase();
        for (int index = 0; index < convertedWord.length(); index++) {
            String reversedWord = "";
            reversedWord += convertedWord.charAt(index);
        }
        return true;
    }

    public static boolean CheckIsAnagram(String firstWord, String secondWord) {
        int counter = 0;
        if (firstWord == null || secondWord == null) {
            return true;
        }
        String convertFirstWord = firstWord.toLowerCase();
        String convertSecondWord = secondWord.toLowerCase();

        if(convertFirstWord.length() == convertSecondWord.length()) {
            for (int duplicateletter = 0; duplicateletter < convertFirstWord.length(); duplicateletter++) {
                for (int index = 0; index < convertSecondWord.length(); index++) {
                    if (convertFirstWord.charAt(index) == convertSecondWord.charAt(index)) {
                        break;
                    } else {
                        for (int index2 = 0; index2 < convertFirstWord.length(); index2++) {
                            String character = String.valueOf(convertFirstWord.charAt(index2));
                            if (convertSecondWord.contains(character)) {
                                counter++;
                            }
                        }
                    }
                }
            }
        }
        return counter == convertSecondWord.length();
    }


    public static int RemoveDuplicatesInASortedArrayAndReturnNewSizeOfArray(int[] numbers) {
        if(numbers == null || numbers.length == 0) {
            return 0;
        }
        int uniqueNumber = 0;
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] != numbers[uniqueNumber]) {
                uniqueNumber++;
                numbers[uniqueNumber] = numbers[index];
            }
        }
        return uniqueNumber+1;
    }

    public static int[] GetTheIndexOfTwoSumInAnArray(int[] numbers, int target) {

        int sum = 0;
        for(int index = 0; index <numbers.length; index++){
            for(int index2 = index +1; index2 < numbers.length; index2++){
                sum = numbers[index] + numbers[index2];
                if(sum == target){
                    return new int[]{index,index2};
                }
                else{
                        return new int[]{-1,-1};
                    }
                }
            }
        if(numbers.length == 0 || numbers ==null || target ==0);return null;
    }

//    public static boolean ReturnTrueIfTheBracketsAreComplete(String bracket) {
//       boolean isBalance = false;
//       for(int index =0; index < bracket.length(); index++){
//           if(bracket.charAt(index) == '{'){}
//       }
//    }
//
//    public static String minimumWord(String[] words) {
//        String min ="";
//        for (String word: words) {
//            List.it.remove()
//        }
//    }
    static void main(){
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Ada", 30);
        ages.put("Bach", 30);


        String[] words ={"is", "this","is","a"};
        Map<String,Integer> counts = new HashMap<>();
        for(String w: words){
        if(counts.containsKey(w)){
            counts.put(w, counts.get(w)+1);
        } else {
        counts.put(w,1);
                }
            }
        System.out.println(counts.get("is"));
        }
    }


