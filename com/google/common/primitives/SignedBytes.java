package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/SignedBytes.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class SignedBytes {

    // ========== ПОЛЯ ==========
    public static final byte MAX_POWER_OF_TWO = 64;

    // ========== МЕТОДЫ ==========

    private SignedBytes() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte checkedCast(long arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Out of range: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte saturatedCast(long arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 127, -128
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(byte arg0, byte arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte min(byte[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte max(byte[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String join(java.lang.String arg0, byte[] arg1) {
        // Байткод инструкций: 44
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.SignedBytes$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
