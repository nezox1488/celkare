package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/EitherMapCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EitherMapCodec extends com.mojang.serialization.MapCodec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.MapCodec first;
    private final com.mojang.serialization.MapCodec second;

    // ========== МЕТОДЫ ==========

    public EitherMapCodec(com.mojang.serialization.MapCodec arg0, com.mojang.serialization.MapCodec arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.MapCodec.<init>
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.first, com.mojang.serialization.codecs.EitherMapCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.mojang.serialization.MapCodec.decode, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.result, java.util.Optional.isPresent
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.first, com.mojang.serialization.codecs.EitherMapCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder encode(com.mojang.datafixers.util.Either arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.first, com.mojang.serialization.codecs.EitherMapCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.first, com.mojang.serialization.codecs.EitherMapCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "EitherMapCodec[", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.first, com.mojang.serialization.codecs.EitherMapCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream keys(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.MapCodec.keys, java.util.stream.Stream.concat
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.first, com.mojang.serialization.codecs.EitherMapCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.EitherMapCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.RecordBuilder lambda$encode$1(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.RecordBuilder arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.MapCodec.encode
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.RecordBuilder lambda$encode$0(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.RecordBuilder arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.MapCodec.encode
        // Доступ к полям: com.mojang.serialization.codecs.EitherMapCodec.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
