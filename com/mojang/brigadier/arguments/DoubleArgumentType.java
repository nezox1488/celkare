package com.mojang.brigadier.arguments;

// Декомпилировано с демаппингом из: com/mojang/brigadier/arguments/DoubleArgumentType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DoubleArgumentType implements com.mojang.brigadier.arguments.ArgumentType {

    // ========== ПОЛЯ ==========
    private static final java.util.Collection EXAMPLES;
    private final double minimum;
    private final double maximum;

    // ========== МЕТОДЫ ==========

    private DoubleArgumentType(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.minimum, com.mojang.brigadier.arguments.DoubleArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.brigadier.arguments.DoubleArgumentType doubleArg() {
        // Байткод инструкций: 3
        // Числовые константы: -1.7976931348623157E308
        // Вызовы методов: com.mojang.brigadier.arguments.DoubleArgumentType.doubleArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.DoubleArgumentType doubleArg(double arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: com.mojang.brigadier.arguments.DoubleArgumentType.doubleArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.DoubleArgumentType doubleArg(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.arguments.DoubleArgumentType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double getDouble(com.mojang.brigadier.context.CommandContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.getArgument, java.lang.Double.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMinimum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMaximum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Double parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 47
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.StringReader.readDouble, com.mojang.brigadier.StringReader.setCursor, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.doubleTooLow, java.lang.Double.valueOf
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.minimum, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS, com.mojang.brigadier.arguments.DoubleArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.maximum, com.mojang.brigadier.arguments.DoubleArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Числовые константы: 31.0
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.minimum, com.mojang.brigadier.arguments.DoubleArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "double()", "double(", ")" и еще 3
        // Числовые константы: -1.7976931348623157E308, 1.7976931348623157E308, 1.7976931348623157E308
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.minimum, com.mojang.brigadier.arguments.DoubleArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.brigadier.arguments.DoubleArgumentType.EXAMPLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.DoubleArgumentType.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
