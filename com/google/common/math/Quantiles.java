package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/Quantiles.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Quantiles {

    // ========== МЕТОДЫ ==========

    public Quantiles() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.math.Quantiles$ScaleAndIndex median() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.math.Quantiles.scale, com.google.common.math.Quantiles$Scale.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.Quantiles$Scale quartiles() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.math.Quantiles.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.Quantiles$Scale percentiles() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.math.Quantiles.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.Quantiles$Scale scale(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.Quantiles$Scale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean containsNaN(double[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static double interpolate(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 31
        // Числовые константы: -Infinity, Infinity, NaN, -Infinity, Infinity и еще 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static void checkIndex(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Quantile indexes must be betwe..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double[] longsToDoubles(long[] arg0) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static double[] intsToDoubles(int[] arg0) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void selectInPlace(int arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.math.Quantiles.swap, com.google.common.math.Quantiles.partition и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int partition(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.math.Quantiles.movePivotToStartOfSlice, com.google.common.math.Quantiles.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void movePivotToStartOfSlice(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: com.google.common.math.Quantiles.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectAllInPlace(int[] arg0, int arg1, int arg2, double[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 75
        // Вызовы методов: com.google.common.math.Quantiles.chooseNextSelection, com.google.common.math.Quantiles.selectInPlace, com.google.common.math.Quantiles.selectAllInPlace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int chooseNextSelection(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 68
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void swap(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.Quantiles.checkIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static double[] access$400(long[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.math.Quantiles.longsToDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double[] access$500(int[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.math.Quantiles.intsToDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$600(double[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.math.Quantiles.containsNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$700(int arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.Quantiles.selectInPlace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static double access$800(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.Quantiles.interpolate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static void access$900(int[] arg0, int arg1, int arg2, double[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.math.Quantiles.selectAllInPlace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
