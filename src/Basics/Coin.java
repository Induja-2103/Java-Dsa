package Basics;

import java.util.Arrays;

class Coin {
    public static void main(String[] args) {
        int[] coins = {5, 1, 10, 2};
        int amount = 48;
        System.out.println(coins(coins, amount));
    }

    static int coins(int[] coins, int amount) {
        Arrays.sort(coins); 		
        int count = 0;

        for (int i = coins.length - 1; i >= 0; i--) {
            while (amount >= coins[i]) {
                amount -= coins[i];
                count++;
            }
        }
        return count;
    }
}
