package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/Gson.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Gson {

    // ========== ПОЛЯ ==========
    static final boolean DEFAULT_JSON_NON_EXECUTABLE = 0;
    static final boolean DEFAULT_LENIENT = 0;
    static final boolean DEFAULT_PRETTY_PRINT = 0;
    static final boolean DEFAULT_ESCAPE_HTML = 1;
    static final boolean DEFAULT_SERIALIZE_NULLS = 0;
    static final boolean DEFAULT_COMPLEX_MAP_KEYS = 0;
    static final boolean DEFAULT_SPECIALIZE_FLOAT_VALUES = 0;
    private static final com.google.gson.reflect.TypeToken NULL_KEY_SURROGATE;
    private static final java.lang.String JSON_NON_EXECUTABLE_PREFIX = ")]}'
";
    private final java.lang.ThreadLocal calls;
    private final java.util.Map typeTokenCache;
    private final java.util.List factories;
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;
    private final com.google.gson.internal.Excluder excluder;
    private final com.google.gson.FieldNamingStrategy fieldNamingStrategy;
    private final boolean serializeNulls;
    private final boolean htmlSafe;
    private final boolean generateNonExecutableJson;
    private final boolean prettyPrinting;
    private final boolean lenient;
    private final com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;

    // ========== МЕТОДЫ ==========

    public Gson() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Collections.emptyMap, java.util.Collections.emptyList, com.google.gson.Gson.<init>
        // Доступ к полям: com.google.gson.internal.Excluder.DEFAULT, com.google.gson.FieldNamingPolicy.IDENTITY, com.google.gson.LongSerializationPolicy.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Gson(com.google.gson.internal.Excluder arg0, com.google.gson.FieldNamingStrategy arg1, java.util.Map arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, com.google.gson.LongSerializationPolicy arg10, java.util.List arg11) {
        // Байткод инструкций: 267
        // Вызовы методов: java.lang.Object.<init>, java.lang.ThreadLocal.<init>, java.util.concurrent.ConcurrentHashMap.<init>, com.google.gson.internal.ConstructorConstructor.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.google.gson.Gson.calls, com.google.gson.Gson.typeTokenCache, com.google.gson.Gson.constructorConstructor, com.google.gson.Gson.excluder, com.google.gson.Gson.fieldNamingStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.internal.Excluder excluder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.Gson.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.FieldNamingStrategy fieldNamingStrategy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.Gson.fieldNamingStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean serializeNulls() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean htmlSafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.Gson.htmlSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.google.gson.TypeAdapter doubleAdapter(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.Gson$2.<init>
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapters.DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.gson.TypeAdapter floatAdapter(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.Gson$3.<init>
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapters.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void checkValidFloatingPoint(double arg0) {
        // Байткод инструкций: 21
        // Строковые константы: " is not a valid double value a..."
        // Вызовы методов: java.lang.Double.isNaN, java.lang.Double.isInfinite, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.google.gson.TypeAdapter longAdapter(com.google.gson.LongSerializationPolicy arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.Gson$4.<init>
        // Доступ к полям: com.google.gson.LongSerializationPolicy.DEFAULT, com.google.gson.internal.bind.TypeAdapters.LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.gson.TypeAdapter atomicLongAdapter(com.google.gson.TypeAdapter arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.Gson$5.<init>, com.google.gson.Gson$5.nullSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.gson.TypeAdapter atomicLongArrayAdapter(com.google.gson.TypeAdapter arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.Gson$6.<init>, com.google.gson.Gson$6.nullSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.TypeAdapter getAdapter(com.google.gson.reflect.TypeToken arg0) {
        // Байткод инструкций: 129
        // Строковые константы: "GSON cannot handle "
        // Вызовы методов: java.util.Map.get, java.lang.ThreadLocal.get, java.util.HashMap.<init>, java.lang.ThreadLocal.set, com.google.gson.Gson$FutureTypeAdapter.<init> и другие...
        // Доступ к полям: com.google.gson.Gson.typeTokenCache, com.google.gson.Gson.NULL_KEY_SURROGATE, com.google.gson.Gson.calls, com.google.gson.Gson.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.TypeAdapter getDelegateAdapter(com.google.gson.TypeAdapterFactory arg0, com.google.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "GSON cannot serialize "
        // Вызовы методов: java.util.List.contains, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.gson.TypeAdapterFactory.create и другие...
        // Доступ к полям: com.google.gson.Gson.factories, com.google.gson.Gson.jsonAdapterFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.TypeAdapter getAdapter(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.reflect.TypeToken.get, com.google.gson.Gson.getAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement toJsonTree(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.getClass, com.google.gson.Gson.toJsonTree
        // Доступ к полям: com.google.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement toJsonTree(java.lang.Object arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeWriter.<init>, com.google.gson.Gson.toJson, com.google.gson.internal.bind.JsonTreeWriter.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toJson(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.Gson.toJson, java.lang.Object.getClass
        // Доступ к полям: com.google.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toJson(java.lang.Object arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.StringWriter.<init>, com.google.gson.Gson.toJson, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toJson(java.lang.Object arg0, java.lang.Appendable arg1) throws com.google.gson.JsonIOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.getClass, com.google.gson.Gson.toJson
        // Доступ к полям: com.google.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toJson(java.lang.Object arg0, java.lang.reflect.Type arg1, java.lang.Appendable arg2) throws com.google.gson.JsonIOException {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.gson.internal.Streams.writerForAppendable, com.google.gson.Gson.newJsonWriter, com.google.gson.Gson.toJson, com.google.gson.JsonIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toJson(java.lang.Object arg0, java.lang.reflect.Type arg1, com.google.gson.stream.JsonWriter arg2) throws com.google.gson.JsonIOException {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.gson.reflect.TypeToken.get, com.google.gson.Gson.getAdapter, com.google.gson.stream.JsonWriter.isLenient, com.google.gson.stream.JsonWriter.setLenient, com.google.gson.stream.JsonWriter.isHtmlSafe и другие...
        // Доступ к полям: com.google.gson.Gson.htmlSafe, com.google.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toJson(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.StringWriter.<init>, com.google.gson.Gson.toJson, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toJson(com.google.gson.JsonElement arg0, java.lang.Appendable arg1) throws com.google.gson.JsonIOException {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.gson.internal.Streams.writerForAppendable, com.google.gson.Gson.newJsonWriter, com.google.gson.Gson.toJson, com.google.gson.JsonIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.stream.JsonWriter newJsonWriter(java.io.Writer arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: ")]}'\n", "  "
        // Вызовы методов: java.io.Writer.write, com.google.gson.stream.JsonWriter.<init>, com.google.gson.stream.JsonWriter.setIndent, com.google.gson.stream.JsonWriter.setSerializeNulls
        // Доступ к полям: com.google.gson.Gson.generateNonExecutableJson, com.google.gson.Gson.prettyPrinting, com.google.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonReader newJsonReader(java.io.Reader arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.gson.stream.JsonReader.<init>, com.google.gson.stream.JsonReader.setLenient
        // Доступ к полям: com.google.gson.Gson.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toJson(com.google.gson.JsonElement arg0, com.google.gson.stream.JsonWriter arg1) throws com.google.gson.JsonIOException {
        // Байткод инструкций: 58
        // Вызовы методов: com.google.gson.stream.JsonWriter.isLenient, com.google.gson.stream.JsonWriter.setLenient, com.google.gson.stream.JsonWriter.isHtmlSafe, com.google.gson.stream.JsonWriter.setHtmlSafe, com.google.gson.stream.JsonWriter.getSerializeNulls и другие...
        // Доступ к полям: com.google.gson.Gson.htmlSafe, com.google.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object fromJson(java.lang.String arg0, java.lang.Class arg1) throws com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.Gson.fromJson, com.google.gson.internal.Primitives.wrap, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.lang.String arg0, java.lang.reflect.Type arg1) throws com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.StringReader.<init>, com.google.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.io.Reader arg0, java.lang.Class arg1) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.Gson.newJsonReader, com.google.gson.Gson.fromJson, com.google.gson.Gson.assertFullConsumption, com.google.gson.internal.Primitives.wrap, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.io.Reader arg0, java.lang.reflect.Type arg1) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.Gson.newJsonReader, com.google.gson.Gson.fromJson, com.google.gson.Gson.assertFullConsumption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void assertFullConsumption(java.lang.Object arg0, com.google.gson.stream.JsonReader arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "JSON document was not fully co..."
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.JsonIOException.<init>, com.google.gson.JsonSyntaxException.<init>
        // Доступ к полям: com.google.gson.stream.JsonToken.END_DOCUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object fromJson(com.google.gson.stream.JsonReader arg0, java.lang.reflect.Type arg1) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 73
        // Вызовы методов: com.google.gson.stream.JsonReader.isLenient, com.google.gson.stream.JsonReader.setLenient, com.google.gson.stream.JsonReader.peek, com.google.gson.reflect.TypeToken.get, com.google.gson.Gson.getAdapter и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(com.google.gson.JsonElement arg0, java.lang.Class arg1) throws com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.Gson.fromJson, com.google.gson.internal.Primitives.wrap, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(com.google.gson.JsonElement arg0, java.lang.reflect.Type arg1) throws com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.<init>, com.google.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: "{serializeNulls:", "factories:", ",instanceCreators:" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.gson.Gson.serializeNulls, com.google.gson.Gson.factories, com.google.gson.Gson.constructorConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
