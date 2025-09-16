package com.example;

public class DivisibilityChecker {

    /**
     * 检查一个在0-500之间的整数能否被3, 5, 7整除，并返回相应信息。
     * @param number 要检查的整数
     * @return 描述整除情况的字符串
     */
    public String check(int number) {
        // 1. 输入验证
        if (number < 0 || number > 500) {
            return "输入错误：数字必须在0到500之间。";
        }

        // 2. 使用布尔标志提高代码可读性
        boolean by3 = (number % 3 == 0);
        boolean by5 = (number % 5 == 0);
        boolean by7 = (number % 7 == 0);

        // 特殊情况：0能被任何非零整数整除
        if (number == 0) {
            return "0能同时被3, 5, 7整除。";
        }

        // 3. 逻辑判断 (从最具体到最不具体的顺序)
        if (by3 && by5 && by7) {
            return "能够同时被3, 5, 7整除。";
        } else if (by3 && by5) {
            return "能够同时被3和5整除。";
        } else if (by3 && by7) {
            return "能够同时被3和7整除。";
        } else if (by5 && by7) {
            return "能够同时被5和7整除。";
        } else if (by3) {
            return "只能被3整除。";
        } else if (by5) {
            return "只能被5整除。";
        } else if (by7) {
            return "只能被7整除。";
        } else {
            return "不能被3, 5, 7中的任何一个整除。";
        }
    }
}