package com.jhlabs.math;

// Декомпилировано с демаппингом из: com/jhlabs/math/SCNoise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SCNoise implements com.jhlabs.math.Function1D, com.jhlabs.math.Function2D, com.jhlabs.math.Function3D {

    // ========== ПОЛЯ ==========
    private static java.util.Random randomGenerator;
    public short[] perm;
    private static final int TABSIZE = 256;
    private static final int TABMASK = 255;
    private static final int NIMPULSES = 3;
    private static float[] impulseTab;
    private static final int SAMPRATE = 100;
    private static final int NENTRIES = 401;
    private static float[] table;

    // ========== МЕТОДЫ ==========

    public SCNoise() {
        // Байткод инструкций: 1027
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.jhlabs.math.SCNoise.perm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float evaluate(float arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.1
        // Вызовы методов: com.jhlabs.math.SCNoise.evaluate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float evaluate(float arg0, float arg1) {
        // Байткод инструкций: 124
        // Числовые константы: 3.0
        // Вызовы методов: com.jhlabs.math.SCNoise.impulseTabInit, com.jhlabs.math.SCNoise.floor, com.jhlabs.math.SCNoise.catrom2 и другие...
        // Доступ к полям: com.jhlabs.math.SCNoise.impulseTab, com.jhlabs.math.SCNoise.perm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float evaluate(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 165
        // Числовые константы: 3.0
        // Вызовы методов: com.jhlabs.math.SCNoise.impulseTabInit, com.jhlabs.math.SCNoise.floor, com.jhlabs.math.SCNoise.catrom2 и другие...
        // Доступ к полям: com.jhlabs.math.SCNoise.impulseTab, com.jhlabs.math.SCNoise.perm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static int floor(float arg0) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float catrom2(float arg0) {
        // Байткод инструкций: 90
        // Числовые константы: 4.0, 100.0, 0.5, -5.0, 3.0 и еще 6
        // Вызовы методов: java.lang.Math.sqrt, com.jhlabs.math.SCNoise.floor и другие...
        // Доступ к полям: com.jhlabs.math.SCNoise.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float[] impulseTabInit(int arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.Random.<init>, java.util.Random.nextFloat
        // Доступ к полям: com.jhlabs.math.SCNoise.randomGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
