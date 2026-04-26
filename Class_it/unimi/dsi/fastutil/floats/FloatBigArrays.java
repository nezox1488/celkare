package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatBigArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class FloatBigArrays {

    // ========== ПОЛЯ ==========
    public static final float[][] EMPTY_BIG_ARRAY;
    public static final float[][] DEFAULT_EMPTY_BIG_ARRAY;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;
    private static final int SMALL = 7;
    private static final int MEDIUM = 40;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 4;

    // ========== МЕТОДЫ ==========

    private FloatBigArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float get(float[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void set(float[][] arg0, long arg1, float arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void add(float[][] arg0, long arg1, float arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(float[][] arg0, long arg1, float arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(float[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(float[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(float[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(float[][] arg0, long arg1, float[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 155
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(float[][] arg0, long arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(float[] arg0, int arg1, float[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 53
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float[][] newBigArray(long arg0) {
        // Байткод инструкций: 67
        // Числовые константы: 134217727, 134217727, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] wrap(float[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.newBigArray, it.unimi.dsi.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] ensureCapacity(float[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] forceCapacity(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] ensureCapacity(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] grow(float[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] grow(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] trim(float[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.floats.FloatArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] setLength(float[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.trim, it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] copy(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.floats.FloatBigArrays.newBigArray, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] copy(float[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[F.clone, [F.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(float[][] arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(float[][] arg0, long arg1, long arg2, float arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(float[][] arg0, float[][] arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.Float.floatToIntBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(float[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void vecSwap(float[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(float[][] arg0, long arg1, long arg2, long arg3, it.unimi.dsi.fastutil.floats.FloatComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, it.unimi.dsi.fastutil.floats.FloatComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(float[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.floats.FloatComparator arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, it.unimi.dsi.fastutil.floats.FloatComparator.compare, it.unimi.dsi.fastutil.floats.FloatBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(float[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.floats.FloatComparator arg3) {
        // Байткод инструкций: 247
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.selectionSort, it.unimi.dsi.fastutil.floats.FloatBigArrays.med3, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, it.unimi.dsi.fastutil.floats.FloatComparator.compare, it.unimi.dsi.fastutil.floats.FloatBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(float[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.Float.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(float[][] arg0, it.unimi.dsi.fastutil.floats.FloatComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 238
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.selectionSort, it.unimi.dsi.fastutil.floats.FloatBigArrays.med3, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(float[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long binarySearch(float[][] arg0, long arg1, long arg2, float arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(float[][] arg0, float arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(float[][] arg0, long arg1, long arg2, float arg3, it.unimi.dsi.fastutil.floats.FloatComparator arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, it.unimi.dsi.fastutil.floats.FloatComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(float[][] arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static final long fixFloat(float arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Float.floatToRawIntBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void radixSort(float[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 307
        // Числовые константы: 40, 255
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.floats.FloatBigArrays.selectionSort, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, it.unimi.dsi.fastutil.floats.FloatBigArrays.fixFloat, it.unimi.dsi.fastutil.bytes.ByteBigArrays.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(float[][] arg0, float[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatBigArrays.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(float[][] arg0, float[][] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(float[][] arg0, float[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 357
        // Строковые константы: "Array size mismatch."
        // Числовые константы: 40, 255
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.floats.FloatBigArrays.selectionSort, it.unimi.dsi.fastutil.floats.FloatBigArrays.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float[][] shuffle(float[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, it.unimi.dsi.fastutil.floats.FloatBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] shuffle(float[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.util.Random.nextLong, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, it.unimi.dsi.fastutil.floats.FloatBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
