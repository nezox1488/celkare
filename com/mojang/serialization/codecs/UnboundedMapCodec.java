package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/UnboundedMapCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UnboundedMapCodec implements com.mojang.serialization.codecs.BaseMapCodec, com.mojang.serialization.Codec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.Codec keyCodec;
    private final com.mojang.serialization.Codec elementCodec;

    // ========== МЕТОДЫ ==========

    public UnboundedMapCodec(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.codecs.UnboundedMapCodec.keyCodec, com.mojang.serialization.codecs.UnboundedMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.Codec keyCodec() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.codecs.UnboundedMapCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec elementCodec() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.codecs.UnboundedMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMap, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.setLifecycle, com.mojang.serialization.DataResult.flatMap, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.util.Map arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicOps.mapBuilder, com.mojang.serialization.codecs.UnboundedMapCodec.encode, com.mojang.serialization.RecordBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.UnboundedMapCodec.keyCodec, com.mojang.serialization.codecs.UnboundedMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.UnboundedMapCodec.keyCodec, com.mojang.serialization.codecs.UnboundedMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "UnboundedMapCodec[", " -> "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.UnboundedMapCodec.keyCodec, com.mojang.serialization.codecs.UnboundedMapCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.UnboundedMapCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$decode$1(java.lang.Object arg0, java.util.Map arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$decode$0(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.codecs.UnboundedMapCodec.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
