package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/PixelUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PixelUtils {

    // ========== ПОЛЯ ==========
    public static final int REPLACE = 0;
    public static final int NORMAL = 1;
    public static final int MIN = 2;
    public static final int MAX = 3;
    public static final int ADD = 4;
    public static final int SUBTRACT = 5;
    public static final int DIFFERENCE = 6;
    public static final int MULTIPLY = 7;
    public static final int HUE = 8;
    public static final int SATURATION = 9;
    public static final int VALUE = 10;
    public static final int COLOR = 11;
    public static final int SCREEN = 12;
    public static final int AVERAGE = 13;
    public static final int OVERLAY = 14;
    public static final int CLEAR = 15;
    public static final int EXCHANGE = 16;
    public static final int DISSOLVE = 17;
    public static final int DST_IN = 18;
    public static final int ALPHA = 19;
    public static final int ALPHA_TO_GRAY = 20;
    private static java.util.Random randomGenerator;
    private static final float[] hsb1;
    private static final float[] hsb2;

    // ========== МЕТОДЫ ==========

    public PixelUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int clamp(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int interpolate(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.PixelUtils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int brightness(int arg0) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean nearColors(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Math.abs и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int combinePixels(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.PixelUtils.combinePixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int combinePixels(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: com.jhlabs.image.PixelUtils.combinePixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int combinePixels(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 569
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.jhlabs.image.PixelUtils.clamp, java.lang.Math.abs, java.util.Random.nextInt и другие...
        // Доступ к полям: com.jhlabs.image.PixelUtils.randomGenerator, com.jhlabs.image.PixelUtils.hsb1, com.jhlabs.image.PixelUtils.hsb2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
