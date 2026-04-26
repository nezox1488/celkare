package com.viaversion.viaversion.libs.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/GsonBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class GsonBuilder {

    // ========== ПОЛЯ ==========
    private com.viaversion.viaversion.libs.gson.internal.Excluder excluder;
    private com.viaversion.viaversion.libs.gson.LongSerializationPolicy longSerializationPolicy;
    private com.viaversion.viaversion.libs.gson.FieldNamingStrategy fieldNamingPolicy;
    private final java.util.Map instanceCreators;
    private final java.util.List factories;
    private final java.util.List hierarchyFactories;
    private boolean serializeNulls;
    private java.lang.String datePattern;
    private int dateStyle;
    private int timeStyle;
    private boolean complexMapKeySerialization;
    private boolean serializeSpecialFloatingPointValues;
    private boolean escapeHtmlChars;
    private boolean prettyPrinting;
    private boolean generateNonExecutableJson;
    private boolean lenient;
    private boolean useJdkUnsafe;
    private com.viaversion.viaversion.libs.gson.ToNumberStrategy objectToNumberStrategy;
    private com.viaversion.viaversion.libs.gson.ToNumberStrategy numberToNumberStrategy;
    private final java.util.LinkedList reflectionFilters;

    // ========== МЕТОДЫ ==========

    public GsonBuilder() {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>, java.util.LinkedList.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.DEFAULT, com.viaversion.viaversion.libs.gson.GsonBuilder.excluder, com.viaversion.viaversion.libs.gson.LongSerializationPolicy.DEFAULT, com.viaversion.viaversion.libs.gson.GsonBuilder.longSerializationPolicy, com.viaversion.viaversion.libs.gson.FieldNamingPolicy.IDENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    GsonBuilder(com.viaversion.viaversion.libs.gson.Gson arg0) {
        // Байткод инструкций: 158
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>, java.util.LinkedList.<init>, java.util.Map.putAll и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.DEFAULT, com.viaversion.viaversion.libs.gson.GsonBuilder.excluder, com.viaversion.viaversion.libs.gson.LongSerializationPolicy.DEFAULT, com.viaversion.viaversion.libs.gson.GsonBuilder.longSerializationPolicy, com.viaversion.viaversion.libs.gson.FieldNamingPolicy.IDENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setVersion(double arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Invalid version: "
        // Вызовы методов: java.lang.Double.isNaN, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder excludeFieldsWithModifiers(int[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.gson.internal.Excluder.withModifiers
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder generateNonExecutableJson() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.generateNonExecutableJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder excludeFieldsWithoutExposeAnnotation() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.excludeFieldsWithoutExposeAnnotation
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder serializeNulls() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder enableComplexMapKeySerialization() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.complexMapKeySerialization
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder disableInnerClassSerialization() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.disableInnerClassSerialization
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setLongSerializationPolicy(com.viaversion.viaversion.libs.gson.LongSerializationPolicy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.longSerializationPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setFieldNamingPolicy(com.viaversion.viaversion.libs.gson.FieldNamingPolicy arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.GsonBuilder.setFieldNamingStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setFieldNamingStrategy(com.viaversion.viaversion.libs.gson.FieldNamingStrategy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.fieldNamingPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setObjectToNumberStrategy(com.viaversion.viaversion.libs.gson.ToNumberStrategy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.objectToNumberStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setNumberToNumberStrategy(com.viaversion.viaversion.libs.gson.ToNumberStrategy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.numberToNumberStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setExclusionStrategies(com.viaversion.viaversion.libs.gson.ExclusionStrategy[] arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.gson.internal.Excluder.withExclusionStrategy
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder addSerializationExclusionStrategy(com.viaversion.viaversion.libs.gson.ExclusionStrategy arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.gson.internal.Excluder.withExclusionStrategy
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder addDeserializationExclusionStrategy(com.viaversion.viaversion.libs.gson.ExclusionStrategy arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.gson.internal.Excluder.withExclusionStrategy
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setPrettyPrinting() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.prettyPrinting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setLenient() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder disableHtmlEscaping() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.escapeHtmlChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setDateFormat(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.datePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setDateFormat(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.dateStyle, com.viaversion.viaversion.libs.gson.GsonBuilder.datePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder setDateFormat(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.dateStyle, com.viaversion.viaversion.libs.gson.GsonBuilder.timeStyle, com.viaversion.viaversion.libs.gson.GsonBuilder.datePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder registerTypeAdapter(java.lang.reflect.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.gson.internal.$Gson$Preconditions.checkArgument, java.util.Map.put, com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.newFactoryWithMatchRawType и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.instanceCreators, com.viaversion.viaversion.libs.gson.GsonBuilder.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder registerTypeAdapterFactory(com.viaversion.viaversion.libs.gson.TypeAdapterFactory arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder registerTypeHierarchyAdapter(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.gson.internal.$Gson$Preconditions.checkArgument, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.newTypeHierarchyFactory, java.util.List.add, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters.newTypeHierarchyFactory
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.hierarchyFactories, com.viaversion.viaversion.libs.gson.GsonBuilder.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder serializeSpecialFloatingPointValues() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.serializeSpecialFloatingPointValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder disableJdkUnsafe() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.useJdkUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.GsonBuilder addReflectionAccessFilter(com.viaversion.viaversion.libs.gson.ReflectionAccessFilter arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.LinkedList.addFirst
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.reflectionFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.Gson create() {
        // Байткод инструкций: 98
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.addAll, java.util.Collections.reverse, com.viaversion.viaversion.libs.gson.GsonBuilder.addTypeAdaptersForDate и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.GsonBuilder.factories, com.viaversion.viaversion.libs.gson.GsonBuilder.hierarchyFactories, com.viaversion.viaversion.libs.gson.GsonBuilder.datePattern, com.viaversion.viaversion.libs.gson.GsonBuilder.dateStyle, com.viaversion.viaversion.libs.gson.GsonBuilder.timeStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addTypeAdaptersForDate(java.lang.String arg0, int arg1, int arg2, java.util.List arg3) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType.createAdapterFactory, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.sql.SqlTypesSupport.SUPPORTS_SQL_TYPES, com.viaversion.viaversion.libs.gson.internal.bind.DefaultDateTypeAdapter$DateType.DATE, com.viaversion.viaversion.libs.gson.internal.sql.SqlTypesSupport.TIMESTAMP_DATE_TYPE, com.viaversion.viaversion.libs.gson.internal.sql.SqlTypesSupport.DATE_DATE_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
