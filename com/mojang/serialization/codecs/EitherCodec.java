package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/EitherCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EitherCodec implements com.mojang.serialization.Codec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.Codec first;
    private final com.mojang.serialization.Codec second;

    // ========== МЕТОДЫ ==========

    public EitherCodec(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.codecs.EitherCodec.first, com.mojang.serialization.codecs.EitherCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.mojang.serialization.Codec.decode, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.result, java.util.Optional.isPresent
        // Доступ к полям: com.mojang.serialization.codecs.EitherCodec.first, com.mojang.serialization.codecs.EitherCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(com.mojang.datafixers.util.Either arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.EitherCodec.first, com.mojang.serialization.codecs.EitherCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.EitherCodec.first, com.mojang.serialization.codecs.EitherCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "EitherCodec[", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.EitherCodec.first, com.mojang.serialization.codecs.EitherCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.EitherCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$encode$3(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Codec.encode
        // Доступ к полям: com.mojang.serialization.codecs.EitherCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$encode$2(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Codec.encode
        // Доступ к полям: com.mojang.serialization.codecs.EitherCodec.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$decode$1(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.mapFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$decode$0(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.mapFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
