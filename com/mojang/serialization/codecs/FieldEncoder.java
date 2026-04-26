package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/FieldEncoder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FieldEncoder extends com.mojang.serialization.MapEncoder$Implementation {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final com.mojang.serialization.Encoder elementCodec;

    // ========== МЕТОДЫ ==========

    public FieldEncoder(java.lang.String arg0, com.mojang.serialization.Encoder arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.MapEncoder$Implementation.<init>
        // Доступ к полям: com.mojang.serialization.codecs.FieldEncoder.name, com.mojang.serialization.codecs.FieldEncoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.RecordBuilder encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.Encoder.encodeStart, com.mojang.serialization.RecordBuilder.add
        // Доступ к полям: com.mojang.serialization.codecs.FieldEncoder.name, com.mojang.serialization.codecs.FieldEncoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream keys(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.createString, java.util.stream.Stream.of
        // Доступ к полям: com.mojang.serialization.codecs.FieldEncoder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.FieldEncoder.name, com.mojang.serialization.codecs.FieldEncoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.FieldEncoder.name, com.mojang.serialization.codecs.FieldEncoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "FieldEncoder[", ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.FieldEncoder.name, com.mojang.serialization.codecs.FieldEncoder.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
