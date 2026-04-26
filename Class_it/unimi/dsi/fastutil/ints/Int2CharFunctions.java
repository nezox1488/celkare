package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2CharFunctions.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Int2CharFunctions {

    // ========== ПОЛЯ ==========
    public static final it.unimi.dsi.fastutil.ints.Int2CharFunctions$EmptyFunction EMPTY_FUNCTION;

    // ========== МЕТОДЫ ==========

    private Int2CharFunctions() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.ints.Int2CharFunction singleton(int arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharFunctions$Singleton.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.Int2CharFunction singleton(java.lang.Integer arg0, java.lang.Character arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.intValue, java.lang.Character.charValue, it.unimi.dsi.fastutil.ints.Int2CharFunctions$Singleton.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.Int2CharFunction synchronize(it.unimi.dsi.fastutil.ints.Int2CharFunction arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharFunctions$SynchronizedFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.Int2CharFunction synchronize(it.unimi.dsi.fastutil.ints.Int2CharFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharFunctions$SynchronizedFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.Int2CharFunction unmodifiable(it.unimi.dsi.fastutil.ints.Int2CharFunction arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharFunctions$UnmodifiableFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.Int2CharFunction primitive(java.util.function.Function arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2CharFunctions$PrimitiveFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static char lambda$primitive$0(java.util.function.Function arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
