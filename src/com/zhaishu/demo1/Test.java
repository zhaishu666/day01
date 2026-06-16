package com.zhaishu.demo1;

public class Test {
     public static void main(String[] args) {
        String [] string = new String[3];
        string[0] = "我";
        string[1] = "爱";
        string[2] = "Java";
        for( int i = 0 ; i < string.length ; i++){
            System.out.printf(string[i]);
        }
    }
}
