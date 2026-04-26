package com.mojang.datafixers.types;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/Func.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Func extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    protected final com.mojang.datafixers.types.Type first;
    protected final com.mojang.datafixers.types.Type second;

    // ========== МЕТОДЫ ==========

    public Func(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>
        // Доступ к полям: com.mojang.datafixers.types.Func.first, com.mojang.datafixers.types.Func.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 5
        // Строковые константы: "No template for function types..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 6
        // Строковые константы: "Cannot save a function", "Cannot read a function"
        // Вызовы методов: com.mojang.serialization.Encoder.error, com.mojang.serialization.Decoder.error, com.mojang.serialization.Codec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "(", " -> ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.Func.first, com.mojang.datafixers.types.Func.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.mojang.datafixers.types.Type.equals
        // Доступ к полям: com.mojang.datafixers.types.Func.first, com.mojang.datafixers.types.Func.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.Func.first, com.mojang.datafixers.types.Func.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.Type first() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.Func.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type second() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.Func.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
