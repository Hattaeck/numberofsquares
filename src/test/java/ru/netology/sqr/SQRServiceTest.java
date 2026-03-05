package ru.netology.sqr;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SQRServiceTest {



    @ParameterizedTest
    @CsvSource(
            value = {
                    "'range 10-99', 10, 99, 2",
                    "'bottom limit', 100, 100, 1",
                    "'top limit', 9801, 9801, 1",
                    "'outside range', 0, 99, 0"
            },
            delimiter = ','
            
    )
    void countCalculate(String test, int lowerLimit, int upperLimit, int expected) {
        SQRService service = new SQRService();
        long actual = service.calculate(lowerLimit, upperLimit);
        assertEquals(expected, actual);
    }

}




