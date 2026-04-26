package com.sun.pisces;

// Декомпилировано с демаппингом из: com/sun/pisces/GradientColorMap.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class GradientColorMap {

    // ========== ПОЛЯ ==========
    public static final int CYCLE_NONE = 0;
    public static final int CYCLE_REPEAT = 1;
    public static final int CYCLE_REFLECT = 2;
    int cycleMethod;
    private static final int LG_RAMP_SIZE = 8;
    private static final int RAMP_SIZE = 256;
    int[] fractions;
    int[] rgba;
    int[] colors;

    // ========== МЕТОДЫ ==========

    GradientColorMap(int[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 134
        // Числовые константы: 65536, 65536
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.arraycopy, com.sun.pisces.GradientColorMap.createRamp и другие...
        // Доступ к полям: com.sun.pisces.GradientColorMap.fractions, com.sun.pisces.GradientColorMap.rgba, com.sun.pisces.GradientColorMap.colors, com.sun.pisces.GradientColorMap.cycleMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int pad(int arg0) {
        // Байткод инструкций: 51
        // Числовые константы: 65535, 65535, 65535, 131071, 65535 и еще 1
        // Вызовы методов: java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: com.sun.pisces.GradientColorMap.cycleMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findStop(int arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: com.sun.pisces.GradientColorMap.fractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void accumColor(int arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7, int[] arg8) {
        // Байткод инструкций: 126
        // Вызовы методов: com.sun.pisces.GradientColorMap.findStop и другие...
        // Доступ к полям: com.sun.pisces.GradientColorMap.fractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getColorAA(int arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7, int[] arg8) {
        // Байткод инструкций: 116
        // Вызовы методов: com.sun.pisces.GradientColorMap.findStop, com.sun.pisces.GradientColorMap.pad, com.sun.pisces.GradientColorMap.accumColor и другие...
        // Доступ к полям: com.sun.pisces.GradientColorMap.fractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void createRamp() {
        // Байткод инструкций: 148
        // Вызовы методов: com.sun.pisces.GradientColorMap.getColorAA и другие...
        // Доступ к полям: com.sun.pisces.GradientColorMap.colors, com.sun.pisces.GradientColorMap.fractions, com.sun.pisces.GradientColorMap.rgba
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
