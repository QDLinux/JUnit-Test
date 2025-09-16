package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DivisibilityCheckerTest {

    private DivisibilityChecker checker;

    @BeforeEach
    void setUp() {
        checker = new DivisibilityChecker();
    }

    // --- 测试用例设计：基于路径覆盖 ---

    @Test
    @DisplayName("路径1: 能同时被3, 5, 7整除")
    void testDivisibleByAllThree() {
        // 3 * 5 * 7 = 105
        assertEquals("能够同时被3, 5, 7整除。", checker.check(105));
    }

    @Test
    @DisplayName("特殊边界值: 0能被所有数整除")
    void testZeroCase() {
        assertEquals("0能同时被3, 5, 7整除。", checker.check(0));
    }

    @Test
    @DisplayName("路径2: 只能同时被3和5整除")
    void testDivisibleBy3And5Only() {
        // 3*5=15, 15 % 7 != 0
        assertEquals("能够同时被3和5整除。", checker.check(15));
    }

    @Test
    @DisplayName("路径3: 只能同时被3和7整除")
    void testDivisibleBy3And7Only() {
        // 3*7=21, 21 % 5 != 0
        assertEquals("能够同时被3和7整除。", checker.check(21));
    }

    @Test
    @DisplayName("路径4: 只能同时被5和7整除")
    void testDivisibleBy5And7Only() {
        // 5*7=35, 35 % 3 != 0
        assertEquals("能够同时被5和7整除。", checker.check(35));
    }

    @Test
    @DisplayName("路径5: 只能被3整除")
    void testDivisibleBy3Only() {
        // 3, 6, 9... 选择一个不能被5或7整除的数
        assertEquals("只能被3整除。", checker.check(9));
    }

    @Test
    @DisplayName("路径6: 只能被5整除")
    void testDivisibleBy5Only() {
        // 5, 10, 20... 选择一个不能被3或7整除的数
        assertEquals("只能被5整除。", checker.check(10));
    }

    @Test
    @DisplayName("路径7: 只能被7整除")
    void testDivisibleBy7Only() {
        // 7, 14, 28... 选择一个不能被3或5整除的数
        assertEquals("只能被7整除。", checker.check(14));
    }

    @Test
    @DisplayName("路径8: 不能被3, 5, 7中任何一个整除")
    void testNotDivisibleByAny() {
        // 选择一个质数，例如11
        assertEquals("不能被3, 5, 7中的任何一个整除。", checker.check(11));
    }

    // --- 测试用例设计：基于边界值分析 ---

    @Test
    @DisplayName("边界值: 下限0")
    void testLowerBound() {
        assertEquals("0能同时被3, 5, 7整除。", checker.check(0));
    }

    @Test
    @DisplayName("边界值: 上限500")
    void testUpperBound() {
        // 500 % 3 != 0, 500 % 5 == 0, 500 % 7 != 0
        assertEquals("只能被5整除。", checker.check(500));
    }

    @Test
    @DisplayName("无效输入: 低于下限")
    void testInvalidInputBelowRange() {
        assertEquals("输入错误：数字必须在0到500之间。", checker.check(-1));
    }

    @Test
    @DisplayName("无效输入: 高于上限")
    void testInvalidInputAboveRange() {
        assertEquals("输入错误：数字必须在0到500之间。", checker.check(501));
    }
}