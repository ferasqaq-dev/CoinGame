package com.example.coingame;

public class Coin {
    private int value=0;

    public Coin(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }

    public void setValue(int value){
        this.value= value;
    }
}
