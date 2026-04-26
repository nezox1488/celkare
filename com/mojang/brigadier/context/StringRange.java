package com.mojang.brigadier.context;

// Декомпилировано с демаппингом из: com/mojang/brigadier/context/StringRange.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StringRange {

    // ========== ПОЛЯ ==========
    private final int start;
    private final int end;

    // ========== МЕТОДЫ ==========

    public StringRange(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start, com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.brigadier.context.StringRange method9(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.context.StringRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.context.StringRange between(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.context.StringRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.context.StringRange encompassing(com.mojang.brigadier.context.StringRange arg0, com.mojang.brigadier.context.StringRange arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.brigadier.context.StringRange.getStart, java.lang.Math.min, com.mojang.brigadier.context.StringRange.getEnd, java.lang.Math.max, com.mojang.brigadier.context.StringRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEnd() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String get(com.mojang.brigadier.ImmutableStringReader arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.brigadier.ImmutableStringReader.getString, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start, com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start, com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start, com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getLength() {
        // Байткод инструкций: 6
        // Доступ к полям: com.mojang.brigadier.context.StringRange.end, com.mojang.brigadier.context.StringRange.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start, com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Objects.hash
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start, com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "StringRange{start=", ", end="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.context.StringRange.start, com.mojang.brigadier.context.StringRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
