package com.example.coingame;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

import static java.lang.Math.*;

public class DP {
    public static int[][] DPT=new int[100][100];
    public static Coin[] coins = new Coin[100];

    public static void main(String[] args) {
        int len=0;

        File rn = new File("C:\\Users\\feras\\Downloads\\random_300_values.txt");
        for(int i=0;i<100;++i){
            coins[i] = new Coin(0);
        }

        for(int i=0;i<100;++i){
            for(int j=0;j<100;++j){
                DPT[i][j] = -1;
            }
        }

        try {
            Scanner s = new Scanner(rn);
            int i=0;
            String values = s.nextLine();
            System.out.println(values);
            String[] array = values.split(",");
            for(int j=0;j< array.length;++j) {
                array[j]=array[j].trim();
                coins[j].setValue(Integer.parseInt(array[j]));
                System.out.print(coins[j].getValue()+",,");
                ++len;
            }
            System.out.println(coins[len-1].getValue());
        }catch(Exception e) {
            e.printStackTrace();
        }
        int n = find_best_result(0, len-1,coins,DPT);
        System.out.println(n);
        int k = len;
    for (int i = 0; i < k; i++) {
        for (int j = 0; j < k; j++) {
            if(i==j){
                System.out.print(coins[i].getValue()+" ");
            } else {
                System.out.print(DPT[i][j] + " ");
            }
        }
        System.out.println();  // Move to the next line after each row
    }
        System.out.println();
    }


    public static int find_best_result(int i, int j, Coin[] coins, int[][] DPT) {
        if (DPT[i][j] != -1) {
            return DPT[i][j];
        }

        if (i == j) {
            DPT[i][j] = coins[i].getValue();
        } else if (j == i + 1) {
            DPT[i][j] = Math.max(coins[i].getValue(), coins[j].getValue());
        } else if (i > j) {
            DPT[i][j] = 0;
        } else {
            int leftResult = pickLeftCoin(i, j, coins, DPT);
            int rightResult = pickRightCoin(i, j, coins, DPT);
            DPT[i][j] = Math.max(leftResult, rightResult);
        }
        return DPT[i][j];
    }

    public static int pickLeftCoin(int i, int j, Coin[] coins, int[][] DPT) {
        if (i + 2 <= j && DPT[i + 2][j] == -1) {
            DPT[i + 2][j] = find_best_result(i + 2, j, coins, DPT);
        }
        if (i + 1 <= j - 1 && DPT[i + 1][j - 1] == -1) {
            DPT[i + 1][j - 1] = find_best_result(i + 1, j - 1, coins, DPT);
        }

        return coins[i].getValue() + Math.min(DPT[i + 2][j], DPT[i + 1][j - 1]);
    }

    public static int pickRightCoin(int i, int j, Coin[] coins, int[][] DPT) {
        if (i + 1 <= j - 1 && DPT[i + 1][j - 1] == -1) {
            DPT[i + 1][j - 1] = find_best_result(i + 1, j - 1, coins, DPT);
        }
        if (i <= j - 2 && DPT[i][j - 2] == -1) {
            DPT[i][j - 2] = find_best_result(i, j - 2, coins, DPT);
        }

        return coins[j].getValue() + Math.min(DPT[i + 1][j - 1], DPT[i][j - 2]);
    }


}
