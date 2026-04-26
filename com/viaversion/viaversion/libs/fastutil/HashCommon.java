package com.viaversion.viaversion.libs.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/HashCommon.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class HashCommon {

    // ========== ПОЛЯ ==========
    private static final int INT_PHI = -1640531527;
    private static final int INV_INT_PHI = 340573321;
    private static final long LONG_PHI = -7046029254386353131;
    private static final long INV_LONG_PHI = -1018231460777725123;

    // ========== МЕТОДЫ ==========

    protected HashCommon() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int murmurHash3(int arg0) {
        // Байткод инструкций: 28
        // Числовые константы: -2048144789, -1028477387
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long murmurHash3(long arg0) {
        // Байткод инструкций: 28
        // Числовые константы: -49064778989728563, -4265267296055464877
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int mix(int arg0) {
        // Байткод инструкций: 10
        // Числовые константы: -1640531527
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int invMix(int arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 340573321
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long mix(long arg0) {
        // Байткод инструкций: 16
        // Числовые константы: -7046029254386353131
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long invMix(long arg0) {
        // Байткод инструкций: 20
        // Числовые константы: -1018231460777725123
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int float2int(float arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Float.floatToRawIntBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int double2int(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Double.doubleToRawLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int long2int(long arg0) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nextPowerOfTwo(int arg0) {
        // Байткод инструкций: 38
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nextPowerOfTwo(long arg0) {
        // Байткод инструкций: 49
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int maxFill(int arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Math.ceil, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long maxFill(long arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Math.ceil, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int arraySize(int arg0, float arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Too large (", " expected elements with load f...", ")"
        // Числовые константы: 2, 1073741824
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long bigArraySize(long arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
