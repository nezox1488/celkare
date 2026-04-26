package com.mojang.brigadier.arguments;

// Декомпилировано с демаппингом из: com/mojang/brigadier/arguments/FloatArgumentType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatArgumentType implements com.mojang.brigadier.arguments.ArgumentType {

    // ========== ПОЛЯ ==========
    private static final java.util.Collection EXAMPLES;
    private final float minimum;
    private final float maximum;

    // ========== МЕТОДЫ ==========

    private FloatArgumentType(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.minimum, com.mojang.brigadier.arguments.FloatArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.brigadier.arguments.FloatArgumentType floatArg() {
        // Байткод инструкций: 3
        // Числовые константы: -3.4028235E38
        // Вызовы методов: com.mojang.brigadier.arguments.FloatArgumentType.floatArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.FloatArgumentType floatArg(float arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 3.4028235E38
        // Вызовы методов: com.mojang.brigadier.arguments.FloatArgumentType.floatArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.FloatArgumentType floatArg(float arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.arguments.FloatArgumentType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float getFloat(com.mojang.brigadier.context.CommandContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.getArgument, java.lang.Float.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getMinimum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getMaximum() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Float parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 47
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.StringReader.readFloat, com.mojang.brigadier.StringReader.setCursor, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.floatTooLow, java.lang.Float.valueOf
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.minimum, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS, com.mojang.brigadier.arguments.FloatArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.maximum, com.mojang.brigadier.arguments.FloatArgumentType.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Числовые константы: 31.0
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.minimum, com.mojang.brigadier.arguments.FloatArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "float()", "float(", ")" и еще 3
        // Числовые константы: -3.4028235E38, 3.4028235E38, 3.4028235E38
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.minimum, com.mojang.brigadier.arguments.FloatArgumentType.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.brigadier.arguments.FloatArgumentType.EXAMPLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.FloatArgumentType.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
