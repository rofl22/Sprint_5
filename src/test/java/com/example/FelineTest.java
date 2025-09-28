package com.example;

import org.junit.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

public class FelineTest {

    @Test
    public void testEatMeat() throws Exception {
        Feline feline = new Feline();
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        List<String> actualFood = feline.eatMeat();

        assertEquals("Еда хищника должна совпадать", expectedFood, actualFood);
    }

    @Test
    public void testGetFamily() {
        Feline feline = new Feline();
        assertEquals("Семейство должно быть Кошачьи", "Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittensWithoutParameters() {
        Feline feline = new Feline();
        assertEquals("Должно возвращаться 1 котенок по умолчанию", 1, feline.getKittens());
    }

    @Test
    public void testGetFoodCallsSuperMethod() throws Exception {
        // Создаем шпиона и вызываем метод
        Feline feline = Mockito.spy(new Feline());
        feline.eatMeat();

        // Проверяем, что был вызван метод getFood с правильным параметром
        verify(feline, times(1)).getFood("Хищник");
    }
}