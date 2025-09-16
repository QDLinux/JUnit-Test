package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DivisibilityChecker checker = new DivisibilityChecker();
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入一个0到500之间的整数: ");
        try {
            int number = scanner.nextInt();
            String result = checker.check(number);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("输入无效，请输入一个整数。");
        }
        scanner.close();
    }
}