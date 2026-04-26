package com.mojang.brigadier.arguments;

// Декомпилировано с демаппингом из: com/mojang/brigadier/arguments/IntegerArgumentType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntegerArgumentType implements com.mojang.brigadier.arguments.ArgumentType {

    // ========== ПОЛЯ ==========
    private static final java.util.Collection EXAMPLES;
    private final int minimum;
    private final int maximum;

    // ========== МЕТОДЫ ==========

    private IntegerArgumentType(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.minimum, com.mojang.brigadier.arguments.IntegerArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.brigadier.arguments.IntegerArgumentType integer() {
        // Байткод инструкций: 3
        // Числовые константы: -2147483648
        // Вызовы методов: com.mojang.brigadier.arguments.IntegerArgumentType.integer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.IntegerArgumentType integer(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: com.mojang.brigadier.arguments.IntegerArgumentType.integer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.IntegerArgumentType integer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.arguments.IntegerArgumentType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getInteger(com.mojang.brigadier.context.CommandContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.getArgument, java.lang.Integer.intValue
        // Доступ к полям: java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinimum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaximum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 45
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.StringReader.readInt, com.mojang.brigadier.StringReader.setCursor, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.integerTooLow, java.lang.Integer.valueOf
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.minimum, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS, com.mojang.brigadier.arguments.IntegerArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.maximum, com.mojang.brigadier.arguments.IntegerArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.minimum, com.mojang.brigadier.arguments.IntegerArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 45
        // Строковые константы: "integer()", "integer(", ")" и еще 3
        // Числовые константы: -2147483648, 2147483647, 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.minimum, com.mojang.brigadier.arguments.IntegerArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.brigadier.arguments.IntegerArgumentType.EXAMPLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.IntegerArgumentType.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
