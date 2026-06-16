package com.zhaishu.demo1;

public class CompareHeight {
    //利用三元运算符比较三个身高分别为150cm 210cm 165cm的和尚,找出最高身高
    static void main(String[] args) {
        int height1 = 150;
        int height2 = 210;
        int height3 = 165;
        int result0 = height1 > height2 ? height1 : height2;
        int result = height3 > result0 ? height3 : result0;
        System.out.println(result);
    }
}
//CTRL + alt + L 可以自动格式化代码
