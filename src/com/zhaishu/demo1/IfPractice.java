package com.zhaishu.demo1;

import java.util.Scanner;

//这段代码要求对一个整数进行奇偶判断,奇数则输出"奇数",偶数同理
//总结:对于输入字符可以使用Scanner所带的(sc.hasNextInt())进行判断,以防非法字符影响代码运行
public class IfPractice {
    static void main(String[] args) {
        Scanner number = new Scanner(System.in);
        System.out.println("请输入一个整数");
        if (number.hasNextInt()) {
            int num = number.nextInt();
            if (num % 2 == 0) {
                System.out.println("偶数");
            } else {
                System.out.println("奇数");
            }
        } else {
            System.out.println("非法字符");
        }
    }
}
