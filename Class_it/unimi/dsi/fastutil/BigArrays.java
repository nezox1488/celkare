package it.unimi.dsi.fastutil;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/BigArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BigArrays {

    // ========== ПОЛЯ ==========
    public static final int SEGMENT_SHIFT = 27;
    public static final int SEGMENT_SIZE = 134217728;
    public static final int SEGMENT_MASK = 134217727;
    private static final int SMALL = 7;
    private static final int MEDIUM = 40;

    // ========== МЕТОДЫ ==========

    protected BigArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int segment(long arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int displacement(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 134217727
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long start(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long index(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void ensureFromTo(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Start index (", ") is negative", "Start index (" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Offset (", ") is negative", "Length (" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureLength(long arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Negative big-array size: ", "Big-array size too big: "
        // Числовые константы: 288230376017494016
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void inPlaceMerge(long arg0, long arg1, long arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3, it.unimi.dsi.fastutil.BigSwapper arg4) {
        // Байткод инструкций: 170
        // Числовые константы: 2, 2, 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare, it.unimi.dsi.fastutil.BigSwapper.swap, it.unimi.dsi.fastutil.BigArrays.lowerBound, it.unimi.dsi.fastutil.BigArrays.upperBound, it.unimi.dsi.fastutil.BigArrays.inPlaceMerge и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long lowerBound(long arg0, long arg1, long arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 41
        // Числовые константы: 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long med3(long arg0, long arg1, long arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void mergeSort(long arg0, long arg1, it.unimi.dsi.fastutil.longs.LongComparator arg2, it.unimi.dsi.fastutil.BigSwapper arg3) {
        // Байткод инструкций: 81
        // Числовые константы: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare, it.unimi.dsi.fastutil.BigSwapper.swap, it.unimi.dsi.fastutil.BigArrays.mergeSort, it.unimi.dsi.fastutil.BigArrays.inPlaceMerge и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(long arg0, long arg1, it.unimi.dsi.fastutil.longs.LongComparator arg2, it.unimi.dsi.fastutil.BigSwapper arg3) {
        // Байткод инструкций: 316
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare, it.unimi.dsi.fastutil.BigSwapper.swap, it.unimi.dsi.fastutil.BigArrays.med3, java.lang.Math.min, it.unimi.dsi.fastutil.BigArrays.vecSwap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long upperBound(long arg0, long arg1, long arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 41
        // Числовые константы: 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void vecSwap(it.unimi.dsi.fastutil.BigSwapper arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.BigSwapper.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void main(java.lang.String[] arg0) {
        // Байткод инструкций: 204
        // Строковые константы: "Single loop: ", "ms", "Double loop: " и еще 3
        // Вызовы методов: java.lang.Integer.parseInt, it.unimi.dsi.fastutil.ints.IntBigArrays.newBigArray, java.lang.System.currentTimeMillis, it.unimi.dsi.fastutil.ints.IntBigArrays.length, it.unimi.dsi.fastutil.ints.IntBigArrays.get и другие...
        // Доступ к полям: java.lang.System.err, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
