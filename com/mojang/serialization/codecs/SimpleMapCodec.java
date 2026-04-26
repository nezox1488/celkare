package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/SimpleMapCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class SimpleMapCodec extends com.mojang.serialization.MapCodec implements com.mojang.serialization.codecs.BaseMapCodec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.Codec keyCodec;
    private final com.mojang.serialization.Codec elementCodec;
    private final com.mojang.serialization.Keyable keys;

    // ========== МЕТОДЫ ==========

    public SimpleMapCodec(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1, com.mojang.serialization.Keyable arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.serialization.MapCodec.<init>
        // Доступ к полям: com.mojang.serialization.codecs.SimpleMapCodec.keyCodec, com.mojang.serialization.codecs.SimpleMapCodec.elementCodec, com.mojang.serialization.codecs.SimpleMapCodec.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.Codec keyCodec() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.codecs.SimpleMapCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec elementCodec() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.codecs.SimpleMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream keys(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Keyable.keys
        // Доступ к полям: com.mojang.serialization.codecs.SimpleMapCodec.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.codecs.BaseMapCodec.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder encode(java.util.Map arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.BaseMapCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.SimpleMapCodec.keyCodec, com.mojang.serialization.codecs.SimpleMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.SimpleMapCodec.keyCodec, com.mojang.serialization.codecs.SimpleMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "SimpleMapCodec[", " -> "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.SimpleMapCodec.keyCodec, com.mojang.serialization.codecs.SimpleMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.SimpleMapCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
