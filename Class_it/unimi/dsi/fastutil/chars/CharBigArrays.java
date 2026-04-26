package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharBigArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CharBigArrays {

    // ========== ПОЛЯ ==========
    public static final char[][] EMPTY_BIG_ARRAY;
    public static final char[][] DEFAULT_EMPTY_BIG_ARRAY;
    public static final it.unimi.dsi.fastutil.Hash$Strategy HASH_STRATEGY;
    private static final int SMALL = 7;
    private static final int MEDIUM = 40;
    private static final int DIGIT_BITS = 8;
    private static final int DIGIT_MASK = 255;
    private static final int DIGITS_PER_ELEMENT = 2;

    // ========== МЕТОДЫ ==========

    private CharBigArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char get(char[][] arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static void set(char[][] arg0, long arg1, char arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void swap(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void add(char[][] arg0, long arg1, char arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mul(char[][] arg0, long arg1, char arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void incr(char[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void decr(char[][] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long length(char[][] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(char[][] arg0, long arg1, char[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 155
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFromBig(char[][] arg0, long arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToBig(char[] arg0, int arg1, char[][] arg2, long arg3, long arg4) {
        // Байткод инструкций: 53
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char[][] newBigArray(long arg0) {
        // Байткод инструкций: 67
        // Числовые константы: 134217727, 134217727, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] wrap(char[] arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.newBigArray, it.unimi.dsi.fastutil.BigArrays.start, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrays.EMPTY_BIG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] ensureCapacity(char[][] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] forceCapacity(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 134217728, 134217727, 134217727, 134217728, 134217728 и еще 4
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.chars.CharBigArrays.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] ensureCapacity(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.forceCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] grow(char[][] arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] grow(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.chars.CharBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] trim(char[][] arg0, long arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 134217727, 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureLength, it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.util.Arrays.copyOf, it.unimi.dsi.fastutil.chars.CharArrays.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] setLength(char[][] arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.trim, it.unimi.dsi.fastutil.chars.CharBigArrays.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] copy(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.chars.CharBigArrays.newBigArray, it.unimi.dsi.fastutil.chars.CharBigArrays.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] copy(char[][] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: [[C.clone, [C.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void fill(char[][] arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fill(char[][] arg0, long arg1, long arg2, char arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(char[][] arg0, char[][] arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(char[][] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "null", "[]", ", "
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.chars.CharBigArrays.get, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureFromTo(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureFromTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ensureOffsetLength(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.BigArrays.ensureOffsetLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void vecSwap(char[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(char[][] arg0, long arg1, long arg2, long arg3, it.unimi.dsi.fastutil.chars.CharComparator arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharComparator.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(char[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharComparator.compare, it.unimi.dsi.fastutil.chars.CharBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[][] arg0, long arg1, long arg2, it.unimi.dsi.fastutil.chars.CharComparator arg3) {
        // Байткод инструкций: 247
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.selectionSort, it.unimi.dsi.fastutil.chars.CharBigArrays.med3, it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharComparator.compare, it.unimi.dsi.fastutil.chars.CharBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long med3(char[][] arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get, java.lang.Character.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void selectionSort(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[][] arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 238
        // Числовые константы: 7, 2, 7, 40, 8 и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.selectionSort, it.unimi.dsi.fastutil.chars.CharBigArrays.med3, it.unimi.dsi.fastutil.chars.CharBigArrays.get, java.lang.Character.compare, it.unimi.dsi.fastutil.chars.CharBigArrays.swap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void quickSort(char[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.quickSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long binarySearch(char[][] arg0, long arg1, long arg2, char arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(char[][] arg0, char arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(char[][] arg0, long arg1, long arg2, char arg3, it.unimi.dsi.fastutil.chars.CharComparator arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long binarySearch(char[][] arg0, char arg1, it.unimi.dsi.fastutil.chars.CharComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void radixSort(char[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 296
        // Числовые константы: 40
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.chars.CharBigArrays.selectionSort, it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.bytes.ByteBigArrays.set, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void selectionSort(char[][] arg0, char[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 91
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharBigArrays.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[][] arg0, char[][] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrays.radixSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void radixSort(char[][] arg0, char[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 346
        // Строковые константы: "Array size mismatch."
        // Числовые константы: 40
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.chars.CharBigArrays.selectionSort, it.unimi.dsi.fastutil.chars.CharBigArrays.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static char[][] shuffle(char[][] arg0, long arg1, long arg2, java.util.Random arg3) {
        // Байткод инструкций: 48
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Random.nextLong, it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] shuffle(char[][] arg0, java.util.Random arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 9223372036854775807
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.util.Random.nextLong, it.unimi.dsi.fastutil.chars.CharBigArrays.get, it.unimi.dsi.fastutil.chars.CharBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
