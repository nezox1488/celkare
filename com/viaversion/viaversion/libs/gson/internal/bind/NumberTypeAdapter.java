package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/NumberTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class NumberTypeAdapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.gson.TypeAdapterFactory LAZILY_PARSED_NUMBER_FACTORY;
    private final com.viaversion.viaversion.libs.gson.ToNumberStrategy toNumberStrategy;

    // ========== МЕТОДЫ ==========

    private NumberTypeAdapter(com.viaversion.viaversion.libs.gson.ToNumberStrategy arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter.toNumberStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.libs.gson.TypeAdapterFactory newFactory(com.viaversion.viaversion.libs.gson.ToNumberStrategy arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter.<init>, com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.TypeAdapterFactory getFactory(com.viaversion.viaversion.libs.gson.ToNumberStrategy arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter.newFactory
        // Доступ к полям: com.viaversion.viaversion.libs.gson.ToNumberPolicy.LAZILY_PARSED_NUMBER, com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter.LAZILY_PARSED_NUMBER_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: "Expecting number, got: ", "; at path "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonToken.ordinal, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.ToNumberStrategy.readNumber, java.lang.StringBuilder.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter$2.$SwitchMap$com$google$gson$stream$JsonToken, com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter.toNumberStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Number arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.NumberTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
