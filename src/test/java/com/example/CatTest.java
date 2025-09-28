package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {

    @Mock
    private Predator predator;

    private Cat cat;

    @Before
    public void setUp() {
        cat = new Cat(predator);
    }

    @Test
    public void testGetSound() {
        assertEquals("Звук кота должен быть 'Мяу'", "Мяу", cat.getSound());
    }

    @Test
    public void testGetFoodReturnsCorrectData() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(predator.eatMeat()).thenReturn(expectedFood);

        List<String> actualFood = cat.getFood();

        assertEquals("Еда должна совпадать", expectedFood, actualFood);
    }

    @Test
    public void testGetFoodCallsPredatorMethod() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(predator.eatMeat()).thenReturn(expectedFood);

        cat.getFood();

        verify(predator, times(1)).eatMeat();
    }

    @Test(expected = Exception.class)
    public void testGetFoodThrowsException() throws Exception {
        when(predator.eatMeat()).thenThrow(new Exception("Ошибка получения еды"));

        cat.getFood();
    }
}