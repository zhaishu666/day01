package com.zhaishu.demo1;

import java.util.Scanner;

public class CompareTiger {
    static void main(String[] args) {
        System.out.println("请输入第一只老虎的体重");
        Scanner sc = new Scanner(System.in);
        double weight1 = sc.nextDouble();
        System.out.println("请输入第二只老虎的体重");
        double weight2 = sc.nextDouble();
        System.out.println(weight1 > weight2 ? "第一只老虎重" : "第二只老虎重");
    }
}
