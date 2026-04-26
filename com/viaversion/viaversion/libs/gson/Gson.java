package com.viaversion.viaversion.libs.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/Gson.class
// Версия Java: 51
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
    static final boolean DEFAULT_USE_JDK_UNSAFE = 1;
    static final java.lang.String DEFAULT_DATE_PATTERN;
    static final com.viaversion.viaversion.libs.gson.FieldNamingStrategy DEFAULT_FIELD_NAMING_STRATEGY;
    static final com.viaversion.viaversion.libs.gson.ToNumberStrategy DEFAULT_OBJECT_TO_NUMBER_STRATEGY;
    static final com.viaversion.viaversion.libs.gson.ToNumberStrategy DEFAULT_NUMBER_TO_NUMBER_STRATEGY;
    private static final java.lang.String JSON_NON_EXECUTABLE_PREFIX = ")]}'
";
    private final java.lang.ThreadLocal calls;
    private final java.util.concurrent.ConcurrentMap typeTokenCache;
    private final com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor constructorConstructor;
    private final com.viaversion.viaversion.libs.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    final java.util.List factories;
    final com.viaversion.viaversion.libs.gson.internal.Excluder excluder;
    final com.viaversion.viaversion.libs.gson.FieldNamingStrategy fieldNamingStrategy;
    final java.util.Map instanceCreators;
    final boolean serializeNulls;
    final boolean complexMapKeySerialization;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final boolean prettyPrinting;
    final boolean lenient;
    final boolean serializeSpecialFloatingPointValues;
    final boolean useJdkUnsafe;
    final java.lang.String datePattern;
    final int dateStyle;
    final int timeStyle;
    final com.viaversion.viaversion.libs.gson.LongSerializationPolicy longSerializationPolicy;
    final java.util.List builderFactories;
    final java.util.List builderHierarchyFactories;
    final com.viaversion.viaversion.libs.gson.ToNumberStrategy objectToNumberStrategy;
    final com.viaversion.viaversion.libs.gson.ToNumberStrategy numberToNumberStrategy;
    final java.util.List reflectionFilters;

    // ========== МЕТОДЫ ==========

    public Gson() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Collections.emptyMap, java.util.Collections.emptyList, com.viaversion.viaversion.libs.gson.Gson.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.DEFAULT, com.viaversion.viaversion.libs.gson.Gson.DEFAULT_FIELD_NAMING_STRATEGY, com.viaversion.viaversion.libs.gson.LongSerializationPolicy.DEFAULT, com.viaversion.viaversion.libs.gson.Gson.DEFAULT_DATE_PATTERN, com.viaversion.viaversion.libs.gson.Gson.DEFAULT_OBJECT_TO_NUMBER_STRATEGY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Gson(com.viaversion.viaversion.libs.gson.internal.Excluder arg0, com.viaversion.viaversion.libs.gson.FieldNamingStrategy arg1, java.util.Map arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, com.viaversion.viaversion.libs.gson.LongSerializationPolicy arg11, java.lang.String arg12, int arg13, int arg14, java.util.List arg15, java.util.List arg16, java.util.List arg17, com.viaversion.viaversion.libs.gson.ToNumberStrategy arg18, com.viaversion.viaversion.libs.gson.ToNumberStrategy arg19, java.util.List arg20) {
        // Байткод инструкций: 320
        // Вызовы методов: java.lang.Object.<init>, java.lang.ThreadLocal.<init>, java.util.concurrent.ConcurrentHashMap.<init>, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.calls, com.viaversion.viaversion.libs.gson.Gson.typeTokenCache, com.viaversion.viaversion.libs.gson.Gson.excluder, com.viaversion.viaversion.libs.gson.Gson.fieldNamingStrategy, com.viaversion.viaversion.libs.gson.Gson.instanceCreators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder newBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.GsonBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.internal.Excluder excluder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.FieldNamingStrategy fieldNamingStrategy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.fieldNamingStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean serializeNulls() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean htmlSafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.htmlSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.viaversion.viaversion.libs.gson.TypeAdapter doubleAdapter(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson$1.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters.DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.gson.TypeAdapter floatAdapter(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson$2.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters.FLOAT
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

    private static com.viaversion.viaversion.libs.gson.TypeAdapter longAdapter(com.viaversion.viaversion.libs.gson.LongSerializationPolicy arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson$3.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.LongSerializationPolicy.DEFAULT, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters.LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.gson.TypeAdapter atomicLongAdapter(com.viaversion.viaversion.libs.gson.TypeAdapter arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson$4.<init>, com.viaversion.viaversion.libs.gson.Gson$4.nullSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.gson.TypeAdapter atomicLongArrayAdapter(com.viaversion.viaversion.libs.gson.TypeAdapter arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson$5.<init>, com.viaversion.viaversion.libs.gson.Gson$5.nullSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.TypeAdapter getAdapter(com.viaversion.viaversion.libs.gson.reflect.TypeToken arg0) {
        // Байткод инструкций: 135
        // Строковые константы: "type must not be null", "GSON (2.10) cannot handle "
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.concurrent.ConcurrentMap.get, java.lang.ThreadLocal.get, java.util.HashMap.<init>, java.lang.ThreadLocal.set и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.typeTokenCache, com.viaversion.viaversion.libs.gson.Gson.calls, com.viaversion.viaversion.libs.gson.Gson.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.TypeAdapter getDelegateAdapter(com.viaversion.viaversion.libs.gson.TypeAdapterFactory arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "GSON cannot serialize "
        // Вызовы методов: java.util.List.contains, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.gson.TypeAdapterFactory.create и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.factories, com.viaversion.viaversion.libs.gson.Gson.jsonAdapterFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.TypeAdapter getAdapter(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.getAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.JsonElement toJsonTree(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.libs.gson.Gson.toJsonTree
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.JsonElement toJsonTree(java.lang.Object arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeWriter.<init>, com.viaversion.viaversion.libs.gson.Gson.toJson, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeWriter.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toJson(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson.toJson, java.lang.Object.getClass
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toJson(java.lang.Object arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.StringWriter.<init>, com.viaversion.viaversion.libs.gson.Gson.toJson, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toJson(java.lang.Object arg0, java.lang.Appendable arg1) throws com.viaversion.viaversion.libs.gson.JsonIOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.libs.gson.Gson.toJson
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toJson(java.lang.Object arg0, java.lang.reflect.Type arg1, java.lang.Appendable arg2) throws com.viaversion.viaversion.libs.gson.JsonIOException {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Streams.writerForAppendable, com.viaversion.viaversion.libs.gson.Gson.newJsonWriter, com.viaversion.viaversion.libs.gson.Gson.toJson, com.viaversion.viaversion.libs.gson.JsonIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toJson(java.lang.Object arg0, java.lang.reflect.Type arg1, com.viaversion.viaversion.libs.gson.stream.JsonWriter arg2) throws com.viaversion.viaversion.libs.gson.JsonIOException {
        // Байткод инструкций: 85
        // Строковые константы: "AssertionError (GSON 2.10): "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.getAdapter, com.viaversion.viaversion.libs.gson.stream.JsonWriter.isLenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.setLenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.isHtmlSafe и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.htmlSafe, com.viaversion.viaversion.libs.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toJson(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.StringWriter.<init>, com.viaversion.viaversion.libs.gson.Gson.toJson, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toJson(com.viaversion.viaversion.libs.gson.JsonElement arg0, java.lang.Appendable arg1) throws com.viaversion.viaversion.libs.gson.JsonIOException {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Streams.writerForAppendable, com.viaversion.viaversion.libs.gson.Gson.newJsonWriter, com.viaversion.viaversion.libs.gson.Gson.toJson, com.viaversion.viaversion.libs.gson.JsonIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter newJsonWriter(java.io.Writer arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: ")]}'\n", "  "
        // Вызовы методов: java.io.Writer.write, com.viaversion.viaversion.libs.gson.stream.JsonWriter.<init>, com.viaversion.viaversion.libs.gson.stream.JsonWriter.setIndent, com.viaversion.viaversion.libs.gson.stream.JsonWriter.setHtmlSafe, com.viaversion.viaversion.libs.gson.stream.JsonWriter.setLenient
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.generateNonExecutableJson, com.viaversion.viaversion.libs.gson.Gson.prettyPrinting, com.viaversion.viaversion.libs.gson.Gson.htmlSafe, com.viaversion.viaversion.libs.gson.Gson.lenient, com.viaversion.viaversion.libs.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonReader newJsonReader(java.io.Reader arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.<init>, com.viaversion.viaversion.libs.gson.stream.JsonReader.setLenient
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toJson(com.viaversion.viaversion.libs.gson.JsonElement arg0, com.viaversion.viaversion.libs.gson.stream.JsonWriter arg1) throws com.viaversion.viaversion.libs.gson.JsonIOException {
        // Байткод инструкций: 79
        // Строковые константы: "AssertionError (GSON 2.10): "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.isLenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.setLenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.isHtmlSafe, com.viaversion.viaversion.libs.gson.stream.JsonWriter.setHtmlSafe, com.viaversion.viaversion.libs.gson.stream.JsonWriter.getSerializeNulls и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.htmlSafe, com.viaversion.viaversion.libs.gson.Gson.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object fromJson(java.lang.String arg0, java.lang.Class arg1) throws com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.fromJson, com.viaversion.viaversion.libs.gson.internal.Primitives.wrap, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.lang.String arg0, java.lang.reflect.Type arg1) throws com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.lang.String arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) throws com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.StringReader.<init>, com.viaversion.viaversion.libs.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.io.Reader arg0, java.lang.Class arg1) throws com.viaversion.viaversion.libs.gson.JsonSyntaxException, com.viaversion.viaversion.libs.gson.JsonIOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.fromJson, com.viaversion.viaversion.libs.gson.internal.Primitives.wrap, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.io.Reader arg0, java.lang.reflect.Type arg1) throws com.viaversion.viaversion.libs.gson.JsonIOException, com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(java.io.Reader arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) throws com.viaversion.viaversion.libs.gson.JsonIOException, com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson.newJsonReader, com.viaversion.viaversion.libs.gson.Gson.fromJson, com.viaversion.viaversion.libs.gson.Gson.assertFullConsumption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void assertFullConsumption(java.lang.Object arg0, com.viaversion.viaversion.libs.gson.stream.JsonReader arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "JSON document was not fully co..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.JsonSyntaxException.<init>, com.viaversion.viaversion.libs.gson.JsonIOException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.END_DOCUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object fromJson(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, java.lang.reflect.Type arg1) throws com.viaversion.viaversion.libs.gson.JsonIOException, com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) throws com.viaversion.viaversion.libs.gson.JsonIOException, com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 91
        // Строковые константы: "AssertionError (GSON 2.10): "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.isLenient, com.viaversion.viaversion.libs.gson.stream.JsonReader.setLenient, com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.Gson.getAdapter, com.viaversion.viaversion.libs.gson.TypeAdapter.read и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(com.viaversion.viaversion.libs.gson.JsonElement arg0, java.lang.Class arg1) throws com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.fromJson, com.viaversion.viaversion.libs.gson.internal.Primitives.wrap, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(com.viaversion.viaversion.libs.gson.JsonElement arg0, java.lang.reflect.Type arg1) throws com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromJson(com.viaversion.viaversion.libs.gson.JsonElement arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) throws com.viaversion.viaversion.libs.gson.JsonSyntaxException {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.<init>, com.viaversion.viaversion.libs.gson.Gson.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: "{serializeNulls:", ",factories:", ",instanceCreators:" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.Gson.serializeNulls, com.viaversion.viaversion.libs.gson.Gson.factories, com.viaversion.viaversion.libs.gson.Gson.constructorConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
