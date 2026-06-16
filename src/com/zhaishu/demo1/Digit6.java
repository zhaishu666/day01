package com.zhaishu.demo1;

import java.util.Scanner;

public class Digit6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个整数");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个整数");
        int num2 = sc.nextInt();
        boolean result = ( (num1 == 6 || num2 == 6) || ( num1 + num2)%6 == 0);
        System.out.println("输入的结果为" + result);
    }
}
