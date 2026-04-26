package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/FieldDecoder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class FieldDecoder extends com.mojang.serialization.MapDecoder$Implementation {

    // ========== ПОЛЯ ==========
    protected final java.lang.String name;
    private final com.mojang.serialization.Decoder elementCodec;

    // ========== МЕТОДЫ ==========

    public FieldDecoder(java.lang.String arg0, com.mojang.serialization.Decoder arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.MapDecoder$Implementation.<init>
        // Доступ к полям: com.mojang.serialization.codecs.FieldDecoder.name, com.mojang.serialization.codecs.FieldDecoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "No key ", " in "
        // Вызовы методов: com.mojang.serialization.MapLike.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // Доступ к полям: com.mojang.serialization.codecs.FieldDecoder.name, com.mojang.serialization.codecs.FieldDecoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream keys(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.createString, java.util.stream.Stream.of
        // Доступ к полям: com.mojang.serialization.codecs.FieldDecoder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.FieldDecoder.name, com.mojang.serialization.codecs.FieldDecoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.FieldDecoder.name, com.mojang.serialization.codecs.FieldDecoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "FieldDecoder[", ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.FieldDecoder.name, com.mojang.serialization.codecs.FieldDecoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
