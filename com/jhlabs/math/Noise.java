package com.jhlabs.math;

// Декомпилировано с демаппингом из: com/jhlabs/math/Noise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Noise implements com.jhlabs.math.Function1D, com.jhlabs.math.Function2D, com.jhlabs.math.Function3D {

    // ========== ПОЛЯ ==========
    private static java.util.Random randomGenerator;
    private static final int field61 = 256;
    private static final int BM = 255;
    private static final int field49 = 4096;
    static int[] field12;
    static float[][] field115;
    static float[][] field116;
    static float[] field117;
    static boolean start;

    // ========== МЕТОДЫ ==========

    public Noise() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float evaluate(float arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.jhlabs.math.Noise.noise1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float evaluate(float arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.jhlabs.math.Noise.noise2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float evaluate(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.jhlabs.math.Noise.noise3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float turbulence2(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.jhlabs.math.Noise.noise2, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float turbulence3(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: com.jhlabs.math.Noise.noise3, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static float sCurve(float arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 3.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float noise1(float arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 4096.0, 2.3
        // Вызовы методов: com.jhlabs.math.Noise.init, com.jhlabs.math.Noise.sCurve, com.jhlabs.math.Noise.lerp и другие...
        // Доступ к полям: com.jhlabs.math.Noise.start, com.jhlabs.math.Noise.g1, com.jhlabs.math.Noise.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float noise2(float arg0, float arg1) {
        // Байткод инструкций: 175
        // Числовые константы: 4096.0, 4096.0, 1.5
        // Вызовы методов: com.jhlabs.math.Noise.init, com.jhlabs.math.Noise.sCurve, com.jhlabs.math.Noise.lerp и другие...
        // Доступ к полям: com.jhlabs.math.Noise.start, com.jhlabs.math.Noise.p, com.jhlabs.math.Noise.g2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float noise3(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 351
        // Числовые константы: 4096.0, 4096.0, 4096.0, 1.5
        // Вызовы методов: com.jhlabs.math.Noise.init, com.jhlabs.math.Noise.sCurve, com.jhlabs.math.Noise.lerp и другие...
        // Доступ к полям: com.jhlabs.math.Noise.start, com.jhlabs.math.Noise.p, com.jhlabs.math.Noise.g3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float lerp(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static void normalize2(float[] arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void normalize3(float[] arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Math.sqrt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int random() {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: java.util.Random.nextInt
        // Доступ к полям: com.jhlabs.math.Noise.randomGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void init() {
        // Байткод инструкций: 170
        // Числовые константы: 256.0, 256.0, 256.0
        // Вызовы методов: com.jhlabs.math.Noise.random, com.jhlabs.math.Noise.normalize2, com.jhlabs.math.Noise.normalize3 и другие...
        // Доступ к полям: com.jhlabs.math.Noise.p, com.jhlabs.math.Noise.g1, com.jhlabs.math.Noise.g2, com.jhlabs.math.Noise.g3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float[] findRange(com.jhlabs.math.Function1D arg0, float[] arg1) {
        // Байткод инструкций: 47
        // Числовые константы: -100.0, 1.27139, 100.0
        // Вызовы методов: com.jhlabs.math.Function1D.evaluate, java.lang.Math.min, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[] findRange(com.jhlabs.math.Function2D arg0, float[] arg1) {
        // Байткод инструкций: 63
        // Числовые константы: -100.0, -100.0, 10.77139, 100.0, 10.35173 и еще 1
        // Вызовы методов: com.jhlabs.math.Function2D.evaluate, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
