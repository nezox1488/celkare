package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleBigArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class DoubleBigArrays {

    // ========== ПОЛЯ ==========
    public static final double[][] EMPTY_BIG_ARRAY;
    public static final double[][] DEFAULT_EMPTY_BIG_ARRAY;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;
    private static final int SMALL = 7;
    private static final int MEDIUM = 40;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 8;

    // ========== МЕТОДЫ ==========

    private DoubleBigArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double get(double[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void set(double[][] arg0, long arg1, double arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void add(double[][] arg0, long arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(double[][] arg0, long arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(double[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(double[][] arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(double[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(double[][] arg0, long arg1, double[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 155
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(double[][] arg0, long arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(double[] arg0, int arg1, double[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 53
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double[][] newBigArray(long arg0) {
        // Байткод инструкций: 67
        // Числовые константы: 134217727, 134217727, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] wrap(double[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.newBigArray, it.unimi.dsi.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] ensureCapacity(double[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] forceCapacity(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] ensureCapacity(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] grow(double[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] grow(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] trim(double[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.doubles.DoubleArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] setLength(double[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.trim, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] copy(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.newBigArray, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] copy(double[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[D.clone, [D.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(double[][] arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(double[][] arg0, long arg1, long arg2, double arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(double[][] arg0, double[][] arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.Double.doubleToLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(double[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void vecSwap(double[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(double[][] arg0, long arg1, long arg2, long arg3, it.unimi.dsi.fastutil.doubles.DoubleComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(double[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.doubles.DoubleComparator arg3) {
        // Байткод инструкций: 247
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.med3, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(double[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[][] arg0, it.unimi.dsi.fastutil.doubles.DoubleComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 238
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.med3, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(double[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long binarySearch(double[][] arg0, long arg1, long arg2, double arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(double[][] arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(double[][] arg0, long arg1, long arg2, double arg3, it.unimi.dsi.fastutil.doubles.DoubleComparator arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(double[][] arg0, double arg1, it.unimi.dsi.fastutil.doubles.DoubleComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static final long fixDouble(double arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Double.doubleToRawLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void radixSort(double[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 307
        // Числовые константы: 40, 255
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.fixDouble, it.unimi.dsi.fastutil.bytes.ByteBigArrays.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(double[][] arg0, double[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[][] arg0, double[][] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(double[][] arg0, double[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 357
        // Строковые константы: "Array size mismatch."
        // Числовые константы: 40, 255
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.selectionSort, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double[][] shuffle(double[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] shuffle(double[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.util.Random.nextLong, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
