package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/Excluder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Excluder implements com.google.gson.TypeAdapterFactory, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final double IGNORE_VERSIONS = -1.0;
    public static final com.google.gson.internal.Excluder DEFAULT;
    private double version;
    private int modifiers;
    private boolean serializeInnerClasses;
    private boolean requireExpose;
    private java.util.List serializationStrategies;
    private java.util.List deserializationStrategies;

    // ========== МЕТОДЫ ==========

    public Excluder() {
        // Байткод инструкций: 18
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyList
        // Доступ к полям: com.google.gson.internal.Excluder.version, com.google.gson.internal.Excluder.modifiers, com.google.gson.internal.Excluder.serializeInnerClasses, com.google.gson.internal.Excluder.serializationStrategies, com.google.gson.internal.Excluder.deserializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.google.gson.internal.Excluder clone() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.clone, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.Excluder withVersion(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.Excluder.clone
        // Доступ к полям: com.google.gson.internal.Excluder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.Excluder withModifiers(int[] arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.gson.internal.Excluder.clone
        // Доступ к полям: com.google.gson.internal.Excluder.modifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.Excluder disableInnerClassSerialization() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.Excluder.clone
        // Доступ к полям: com.google.gson.internal.Excluder.serializeInnerClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.Excluder excludeFieldsWithoutExposeAnnotation() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.Excluder.clone
        // Доступ к полям: com.google.gson.internal.Excluder.requireExpose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.Excluder withExclusionStrategy(com.google.gson.ExclusionStrategy arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.gson.internal.Excluder.clone, java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: com.google.gson.internal.Excluder.serializationStrategies, com.google.gson.internal.Excluder.deserializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.TypeAdapter create(com.google.gson.Gson arg0, com.google.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.gson.reflect.TypeToken.getRawType, com.google.gson.internal.Excluder.excludeClass, com.google.gson.internal.Excluder$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean excludeField(java.lang.reflect.Field arg0, boolean arg1) {
        // Байткод инструкций: 117
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.reflect.Field.getModifiers, java.lang.reflect.Field.getAnnotation, com.google.gson.internal.Excluder.isValidVersion, java.lang.reflect.Field.isSynthetic, com.google.gson.annotations.Expose.serialize и другие...
        // Доступ к полям: com.google.gson.internal.Excluder.modifiers, com.google.gson.internal.Excluder.version, com.google.gson.internal.Excluder.requireExpose, com.google.gson.internal.Excluder.serializeInnerClasses, com.google.gson.internal.Excluder.serializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean excludeClass(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 68
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Class.getAnnotation, com.google.gson.internal.Excluder.isValidVersion, com.google.gson.internal.Excluder.isInnerClass, com.google.gson.internal.Excluder.isAnonymousOrLocal, java.util.List.iterator и другие...
        // Доступ к полям: com.google.gson.internal.Excluder.version, com.google.gson.internal.Excluder.serializeInnerClasses, com.google.gson.internal.Excluder.serializationStrategies, com.google.gson.internal.Excluder.deserializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isAnonymousOrLocal(java.lang.Class arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Class.isAssignableFrom, java.lang.Class.isAnonymousClass, java.lang.Class.isLocalClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isInnerClass(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.isMemberClass, com.google.gson.internal.Excluder.isStatic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isStatic(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Class.getModifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValidVersion(com.google.gson.annotations.Since arg0, com.google.gson.annotations.Until arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.internal.Excluder.isValidSince, com.google.gson.internal.Excluder.isValidUntil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValidSince(com.google.gson.annotations.Since arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.gson.annotations.Since.value
        // Доступ к полям: com.google.gson.internal.Excluder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValidUntil(com.google.gson.annotations.Until arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.gson.annotations.Until.value
        // Доступ к полям: com.google.gson.internal.Excluder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.internal.Excluder.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
