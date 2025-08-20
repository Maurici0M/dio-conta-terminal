package dio.java.desafio.randomNumbers;

import java.util.Random;

public class GeneratedNumbers {
    private final Random random = new Random();
    private int numberRandom;

    public int generated(int beginningOfThePeriod, int endOfThePeriod) {
        numberRandom = beginningOfThePeriod + random.nextInt(endOfThePeriod);

        return numberRandom;
    }

}
