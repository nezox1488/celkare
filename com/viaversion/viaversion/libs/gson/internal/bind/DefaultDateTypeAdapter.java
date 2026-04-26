package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/DefaultDateTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DefaultDateTypeAdapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SIMPLE_NAME = "DefaultDateTypeAdapter";
    private final com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType dateType;
    private final java.util.List dateFormats;

    // ========== МЕТОДЫ ==========

    private DefaultDateTypeAdapter(com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType arg0, java.lang.String arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, java.util.ArrayList.<init>, java.util.Objects.requireNonNull, java.text.SimpleDateFormat.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateFormats, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateType, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DefaultDateTypeAdapter(com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType arg0, int arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, java.util.ArrayList.<init>, java.util.Objects.requireNonNull, java.text.DateFormat.getDateInstance, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateFormats, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateType, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DefaultDateTypeAdapter(com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, java.util.ArrayList.<init>, java.util.Objects.requireNonNull, java.text.DateFormat.getDateTimeInstance, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateFormats, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateType, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.util.Date arg1) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, java.util.List.get, java.text.DateFormat.format, com.viaversion.viaversion.libs.gson.stream.JsonWriter.value
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.deserializeToDate, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType.deserialize
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Date deserializeToDate(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 74
        // Строковые константы: "Failed parsing '", "' as Date; at path "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.text.DateFormat.parse и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "DefaultDateTypeAdapter(", "DefaultDateTypeAdapter("
        // Вызовы методов: java.util.List.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.text.SimpleDateFormat.toPattern, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.dateFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultDateTypeAdapter(com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType arg0, java.lang.String arg1, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultDateTypeAdapter(com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType arg0, int arg1, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultDateTypeAdapter(com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType arg0, int arg1, int arg2, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
