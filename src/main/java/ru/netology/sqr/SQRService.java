package ru.netology.sqr;

public class SQRService {

    public long calculate(int lowerLimit, int upperLimit) {
        int count = 0;

        for (int number = 10; number <= 99; number = number + 1) {
            int square = number * number;

            if (square >= lowerLimit && square <= upperLimit) {
                count = count + 1;
                System.out.println(number);
            }
        }
        return count;
    }
}







