package anotheranimal;

public class LowestCommonMultiples {

        static int ReturnTheLowestCommonMultiples (int[] numbers){
            int multiples = 1;
            int lcm =0;
            for(int number: numbers){
                int temp = number / 2;
                multiples *= temp;
            }
            lcm = multiples / 2;
            return multiples;
        }
    }
