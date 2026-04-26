package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/SparkleFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SparkleFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private int rays;
    private int radius;
    private int amount;
    private int color;
    private int randomness;
    private int width;
    private int height;
    private int centreX;
    private int centreY;
    private long seed;
    private float[] rayLengths;
    private java.util.Random randomNumbers;

    // ========== МЕТОДЫ ==========

    public SparkleFilter() {
        // Байткод инструкций: 26
        // Числовые константы: 371
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, java.util.Random.<init>
        // Доступ к полям: com.jhlabs.image.SparkleFilter.rays, com.jhlabs.image.SparkleFilter.radius, com.jhlabs.image.SparkleFilter.amount, com.jhlabs.image.SparkleFilter.color, com.jhlabs.image.SparkleFilter.randomness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SparkleFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SparkleFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRandomness(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SparkleFilter.randomness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRandomness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SparkleFilter.randomness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAmount(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SparkleFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SparkleFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRays(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SparkleFilter.rays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRays() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SparkleFilter.rays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRadius(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SparkleFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SparkleFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDimensions(int arg0, int arg1) {
        // Байткод инструкций: 63
        // Числовые константы: 100.0
        // Вызовы методов: com.jhlabs.image.PointFilter.setDimensions, java.util.Random.setSeed, java.util.Random.nextGaussian и другие...
        // Доступ к полям: com.jhlabs.image.SparkleFilter.width, com.jhlabs.image.SparkleFilter.height, com.jhlabs.image.SparkleFilter.centreX, com.jhlabs.image.SparkleFilter.centreY, com.jhlabs.image.SparkleFilter.randomNumbers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 113
        // Числовые константы: 3.1415927, 6.2831855, 1.0E-4, 50.0, 0.5
        // Вызовы методов: java.lang.Math.atan2, com.jhlabs.image.ImageMath.lerp, java.lang.Math.pow, com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.mixColors и другие...
        // Доступ к полям: com.jhlabs.image.SparkleFilter.centreX, com.jhlabs.image.SparkleFilter.centreY, com.jhlabs.image.SparkleFilter.rays, com.jhlabs.image.SparkleFilter.radius, com.jhlabs.image.SparkleFilter.rayLengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Sparkle..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
