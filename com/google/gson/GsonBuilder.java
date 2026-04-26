package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/GsonBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class GsonBuilder {

    // ========== ПОЛЯ ==========
    private com.google.gson.internal.Excluder excluder;
    private com.google.gson.LongSerializationPolicy longSerializationPolicy;
    private com.google.gson.FieldNamingStrategy fieldNamingPolicy;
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

    // ========== МЕТОДЫ ==========

    public GsonBuilder() {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.google.gson.internal.Excluder.DEFAULT, com.google.gson.GsonBuilder.excluder, com.google.gson.LongSerializationPolicy.DEFAULT, com.google.gson.GsonBuilder.longSerializationPolicy, com.google.gson.FieldNamingPolicy.IDENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.GsonBuilder setVersion(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.Excluder.withVersion
        // Доступ к полям: com.google.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder excludeFieldsWithModifiers(int[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.Excluder.withModifiers
        // Доступ к полям: com.google.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder generateNonExecutableJson() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.generateNonExecutableJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder excludeFieldsWithoutExposeAnnotation() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.gson.internal.Excluder.excludeFieldsWithoutExposeAnnotation
        // Доступ к полям: com.google.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder serializeNulls() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder enableComplexMapKeySerialization() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.complexMapKeySerialization
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder disableInnerClassSerialization() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.gson.internal.Excluder.disableInnerClassSerialization
        // Доступ к полям: com.google.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setLongSerializationPolicy(com.google.gson.LongSerializationPolicy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.longSerializationPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setFieldNamingPolicy(com.google.gson.FieldNamingPolicy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.fieldNamingPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setFieldNamingStrategy(com.google.gson.FieldNamingStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.fieldNamingPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setExclusionStrategies(com.google.gson.ExclusionStrategy[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.gson.internal.Excluder.withExclusionStrategy
        // Доступ к полям: com.google.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder addSerializationExclusionStrategy(com.google.gson.ExclusionStrategy arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.internal.Excluder.withExclusionStrategy
        // Доступ к полям: com.google.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder addDeserializationExclusionStrategy(com.google.gson.ExclusionStrategy arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.internal.Excluder.withExclusionStrategy
        // Доступ к полям: com.google.gson.GsonBuilder.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setPrettyPrinting() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.prettyPrinting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setLenient() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder disableHtmlEscaping() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.escapeHtmlChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setDateFormat(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.datePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setDateFormat(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.gson.GsonBuilder.dateStyle, com.google.gson.GsonBuilder.datePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder setDateFormat(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.gson.GsonBuilder.dateStyle, com.google.gson.GsonBuilder.timeStyle, com.google.gson.GsonBuilder.datePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder registerTypeAdapter(java.lang.reflect.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.google.gson.internal.$Gson$Preconditions.checkArgument, java.util.Map.put, com.google.gson.reflect.TypeToken.get, com.google.gson.internal.bind.TreeTypeAdapter.newFactoryWithMatchRawType, java.util.List.add и другие...
        // Доступ к полям: com.google.gson.GsonBuilder.instanceCreators, com.google.gson.GsonBuilder.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder registerTypeAdapterFactory(com.google.gson.TypeAdapterFactory arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.google.gson.GsonBuilder.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder registerTypeHierarchyAdapter(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.gson.internal.$Gson$Preconditions.checkArgument, com.google.gson.internal.bind.TreeTypeAdapter.newTypeHierarchyFactory, java.util.List.add, com.google.gson.internal.bind.TypeAdapters.newTypeHierarchyFactory
        // Доступ к полям: com.google.gson.GsonBuilder.hierarchyFactories, com.google.gson.GsonBuilder.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.GsonBuilder serializeSpecialFloatingPointValues() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.gson.GsonBuilder.serializeSpecialFloatingPointValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.Gson create() {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.addAll, java.util.Collections.reverse, com.google.gson.GsonBuilder.addTypeAdaptersForDate, com.google.gson.Gson.<init> и другие...
        // Доступ к полям: com.google.gson.GsonBuilder.factories, com.google.gson.GsonBuilder.hierarchyFactories, com.google.gson.GsonBuilder.datePattern, com.google.gson.GsonBuilder.dateStyle, com.google.gson.GsonBuilder.timeStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addTypeAdaptersForDate(java.lang.String arg0, int arg1, int arg2, java.util.List arg3) {
        // Байткод инструкций: 52
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.trim, java.lang.String.equals, com.google.gson.DefaultDateTypeAdapter.<init>, com.google.gson.reflect.TypeToken.get, com.google.gson.internal.bind.TreeTypeAdapter.newFactory и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
