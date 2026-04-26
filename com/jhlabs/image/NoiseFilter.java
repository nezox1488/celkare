package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/NoiseFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NoiseFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    public static final int GAUSSIAN = 0;
    public static final int UNIFORM = 1;
    private int amount;
    private int distribution;
    private boolean monochrome;
    private float density;
    private java.util.Random randomNumbers;

    // ========== МЕТОДЫ ==========

    public NoiseFilter() {
        // Байткод инструкций: 20
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, java.util.Random.<init>
        // Доступ к полям: com.jhlabs.image.NoiseFilter.amount, com.jhlabs.image.NoiseFilter.distribution, com.jhlabs.image.NoiseFilter.monochrome, com.jhlabs.image.NoiseFilter.density, com.jhlabs.image.NoiseFilter.randomNumbers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmount(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.NoiseFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.NoiseFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDistribution(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.NoiseFilter.distribution
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDistribution() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.NoiseFilter.distribution
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMonochrome(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.NoiseFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getMonochrome() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.NoiseFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDensity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.NoiseFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDensity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.NoiseFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private int random(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Random.nextGaussian, java.util.Random.nextFloat
        // Доступ к полям: com.jhlabs.image.NoiseFilter.distribution, com.jhlabs.image.NoiseFilter.randomNumbers, com.jhlabs.image.NoiseFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 98
        // Числовые константы: -16777216
        // Вызовы методов: java.util.Random.nextFloat, java.util.Random.nextGaussian, com.jhlabs.image.PixelUtils.clamp, com.jhlabs.image.NoiseFilter.random и другие...
        // Доступ к полям: com.jhlabs.image.NoiseFilter.randomNumbers, com.jhlabs.image.NoiseFilter.density, com.jhlabs.image.NoiseFilter.monochrome, com.jhlabs.image.NoiseFilter.distribution, com.jhlabs.image.NoiseFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Add Noise..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
