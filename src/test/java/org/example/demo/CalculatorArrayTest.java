package org.example.demo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorArrayTest {
    CalculatorArray sumArray;
    @BeforeEach
    void setUp() {
        sumArray = new CalculatorArray();
    }

//    tuong duong khong hop le
    @Test
    public void testSumArrayException() {
        assertThrows(IllegalArgumentException.class, () -> {
            int[] arr = {-6,2,4};
            sumArray.array(arr);
        });
    }

//    tuong duong hop le
    @Test
    public void testSumArrayTrue() {
        int [] arr = {2,3,5};
        assertEquals(10, sumArray.array(arr));
    }
    
//    Bien duoi
    @Test
    public void testSumArray_BienDuoi() {
        assertEquals(6,  sumArray.array(new int[]{0,1,2,3}));
    }

//    Bien duoi - true
    @Test
    public void testSumArray_CanBienDuoiTrue() {
        assertEquals(6,  sumArray.array(new int[]{1,2,3}));
    }

//    Bine duoi - false
    @Test
    public void testSumArray_CanBienDuoiFalse() {
        assertThrows(IllegalArgumentException.class, () -> {
            int[] arr = {-1,2,4};
            sumArray.array(arr);
        });
    }

    //    Bien tren
    @Test
    public void testSumArray_BienTren() {
        assertEquals(1006,  sumArray.array(new int[]{1000,1,2,3}));
    }

    //    Bien tren - true
    @Test
    public void testSumArray_CanBienTrenTrue() {
        assertEquals(1004,  sumArray.array(new int[]{999,2,3}));
    }

    //    Bine tren - false
    @Test
    public void testSumArray_CanBienTrenFalse() {
        assertThrows(IllegalArgumentException.class, () -> {
            int[] arr = {1001,2,4};
            sumArray.array(arr);
        });
    }

    @AfterEach
    void tearDown() {
        sumArray = null;
    }
}