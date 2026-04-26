package com.mojang.brigadier.arguments;

// Декомпилировано с демаппингом из: com/mojang/brigadier/arguments/LongArgumentType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongArgumentType implements com.mojang.brigadier.arguments.ArgumentType {

    // ========== ПОЛЯ ==========
    private static final java.util.Collection EXAMPLES;
    private final long minimum;
    private final long maximum;

    // ========== МЕТОДЫ ==========

    private LongArgumentType(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.minimum, com.mojang.brigadier.arguments.LongArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.brigadier.arguments.LongArgumentType longArg() {
        // Байткод инструкций: 3
        // Числовые константы: -9223372036854775808
        // Вызовы методов: com.mojang.brigadier.arguments.LongArgumentType.longArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.LongArgumentType longArg(long arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.mojang.brigadier.arguments.LongArgumentType.longArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.LongArgumentType longArg(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.arguments.LongArgumentType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getLong(com.mojang.brigadier.context.CommandContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.getArgument, java.lang.Long.longValue
        // Доступ к полям: java.lang.Long.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMinimum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMaximum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 47
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.StringReader.readLong, com.mojang.brigadier.StringReader.setCursor, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.longTooLow, java.lang.Long.valueOf
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.minimum, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS, com.mojang.brigadier.arguments.LongArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.maximum, com.mojang.brigadier.arguments.LongArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Long.hashCode
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.minimum, com.mojang.brigadier.arguments.LongArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "longArg()", "longArg(", ")" и еще 3
        // Числовые константы: -9223372036854775808, 9223372036854775807, 9223372036854775807
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.minimum, com.mojang.brigadier.arguments.LongArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.brigadier.arguments.LongArgumentType.EXAMPLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.LongArgumentType.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
