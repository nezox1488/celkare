package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/Excluder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Excluder implements com.viaversion.viaversion.libs.gson.TypeAdapterFactory, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final double IGNORE_VERSIONS = -1.0;
    public static final com.viaversion.viaversion.libs.gson.internal.Excluder DEFAULT;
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
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.version, com.viaversion.viaversion.libs.gson.internal.Excluder.modifiers, com.viaversion.viaversion.libs.gson.internal.Excluder.serializeInnerClasses, com.viaversion.viaversion.libs.gson.internal.Excluder.serializationStrategies, com.viaversion.viaversion.libs.gson.internal.Excluder.deserializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.libs.gson.internal.Excluder clone() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.clone, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.internal.Excluder withVersion(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.clone
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.internal.Excluder withModifiers(int[] arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.clone
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.modifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.internal.Excluder disableInnerClassSerialization() {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.clone
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.serializeInnerClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.internal.Excluder excludeFieldsWithoutExposeAnnotation() {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.clone
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.requireExpose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.internal.Excluder withExclusionStrategy(com.viaversion.viaversion.libs.gson.ExclusionStrategy arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.clone, java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.serializationStrategies, com.viaversion.viaversion.libs.gson.internal.Excluder.deserializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.TypeAdapter create(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.getRawType, com.viaversion.viaversion.libs.gson.internal.Excluder.excludeClassChecks, com.viaversion.viaversion.libs.gson.internal.Excluder.excludeClassInStrategy, com.viaversion.viaversion.libs.gson.internal.Excluder$1.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean excludeField(java.lang.reflect.Field arg0, boolean arg1) {
        // Байткод инструкций: 117
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.reflect.Field.getModifiers, java.lang.reflect.Field.getAnnotation, com.viaversion.viaversion.libs.gson.internal.Excluder.isValidVersion, java.lang.reflect.Field.isSynthetic, com.viaversion.viaversion.libs.gson.annotations.Expose.serialize и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.modifiers, com.viaversion.viaversion.libs.gson.internal.Excluder.version, com.viaversion.viaversion.libs.gson.internal.Excluder.requireExpose, com.viaversion.viaversion.libs.gson.internal.Excluder.serializeInnerClasses, com.viaversion.viaversion.libs.gson.internal.Excluder.serializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean excludeClassChecks(java.lang.Class arg0) {
        // Байткод инструкций: 38
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Class.getAnnotation, com.viaversion.viaversion.libs.gson.internal.Excluder.isValidVersion, com.viaversion.viaversion.libs.gson.internal.Excluder.isInnerClass, com.viaversion.viaversion.libs.gson.internal.Excluder.isAnonymousOrNonStaticLocal
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.version, com.viaversion.viaversion.libs.gson.internal.Excluder.serializeInnerClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean excludeClass(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.excludeClassChecks, com.viaversion.viaversion.libs.gson.internal.Excluder.excludeClassInStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean excludeClassInStrategy(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.gson.ExclusionStrategy.shouldSkipClass
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.serializationStrategies, com.viaversion.viaversion.libs.gson.internal.Excluder.deserializationStrategies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isAnonymousOrNonStaticLocal(java.lang.Class arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.viaversion.viaversion.libs.gson.internal.Excluder.isStatic, java.lang.Class.isAnonymousClass, java.lang.Class.isLocalClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isInnerClass(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.isMemberClass, com.viaversion.viaversion.libs.gson.internal.Excluder.isStatic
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

    private boolean isValidVersion(com.viaversion.viaversion.libs.gson.annotations.Since arg0, com.viaversion.viaversion.libs.gson.annotations.Until arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.isValidSince, com.viaversion.viaversion.libs.gson.internal.Excluder.isValidUntil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValidSince(com.viaversion.viaversion.libs.gson.annotations.Since arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.gson.annotations.Since.value
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValidUntil(com.viaversion.viaversion.libs.gson.annotations.Until arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.gson.annotations.Until.value
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.Excluder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.Excluder.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
