package com.test.task3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BaseConverterTest {

    BaseConverter converter = new BaseConverter();

    @Test
    void shouldConvertCelsiusToKelvin() {
        assertEquals(273.15, converter.celsiusToKelvin(0));
        assertEquals(373.15, converter.celsiusToKelvin(100));
    }

    @Test
    void shouldConvertCelsiusToFahrenheit() {
        assertEquals(32, converter.celsiusToFahrenheit(0));
        assertEquals(212, converter.celsiusToFahrenheit(100));
    }
}