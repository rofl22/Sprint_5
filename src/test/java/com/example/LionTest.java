package com.example;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class LionTest {

    @Mock
    private Feline feline;

    private Lion lion;

    @Before
    public void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);
        lion = new Lion("Самец", feline);
    }

    @Test
    public void testGetKittensReturnsCorrectValue() throws Exception {
        when(feline.getKittens()).thenReturn(2);

        int kittens = lion.getKittens();

        assertEquals("Должно возвращаться количество котят от Feline", 2, kittens);
    }

    @Test
    public void testGetKittensCallsFelineMethod() throws Exception {
        when(feline.getKittens()).thenReturn(2);

        lion.getKittens();

        verify(feline, times(1)).getKittens();
    }

    @Test
    public void testGetFoodReturnsCorrectData() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);

        List<String> actualFood = lion.getFood();

        assertEquals("Еда должна совпадать", expectedFood, actualFood);
    }

    @Test
    public void testGetFoodCallsFelineMethod() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);

        lion.getFood();

        verify(feline, times(1)).eatMeat();
    }

    @Test
    public void testInvalidSex() {
        try {
            new Lion("Неизвестный", feline);
            fail("Должно было выбросить исключение для невалидного пола");
        } catch (Exception e) {
            assertEquals("Используйте допустимые значения пола животного - самец или самка", e.getMessage());
        }
    }

    @Test(expected = Exception.class)
    public void testGetFoodThrowsException() throws Exception {
        when(feline.eatMeat()).thenThrow(new Exception("Ошибка получения еды"));

        lion.getFood();
    }

    @Test
    public void testGetFoodExceptionCallsFelineMethod() throws Exception {
        when(feline.eatMeat()).thenThrow(new Exception("Ошибка получения еды"));

        try {
            lion.getFood();
        } catch (Exception e) {
            // Исключение ожидается
        }

        verify(feline, times(1)).eatMeat();
    }
}