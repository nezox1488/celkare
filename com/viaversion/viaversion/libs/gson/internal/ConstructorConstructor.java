package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/ConstructorConstructor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ConstructorConstructor {

    // ========== ПОЛЯ ==========
    private final java.util.Map instanceCreators;
    private final boolean useJdkUnsafe;
    private final java.util.List reflectionFilters;

    // ========== МЕТОДЫ ==========

    public ConstructorConstructor(java.util.Map arg0, boolean arg1, java.util.List arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.instanceCreators, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.useJdkUnsafe, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.reflectionFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String checkInstantiable(java.lang.Class arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Interfaces can't be instantiat...", "Abstract classes can't be inst..."
        // Вызовы методов: java.lang.Class.getModifiers, java.lang.reflect.Modifier.isInterface, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.internal.ObjectConstructor get(com.viaversion.viaversion.libs.gson.reflect.TypeToken arg0) {
        // Байткод инструкций: 107
        // Строковые константы: "Unable to create instance of ", "; ReflectionAccessFilter does ..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.getType, com.viaversion.viaversion.libs.gson.reflect.TypeToken.getRawType, java.util.Map.get, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$1.<init>, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$2.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.instanceCreators, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.reflectionFilters, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.ALLOW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.gson.internal.ObjectConstructor newSpecialCollectionConstructor(java.lang.reflect.Type arg0, java.lang.Class arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$5.<init>, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.gson.internal.ObjectConstructor newDefaultConstructor(java.lang.Class arg0, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult arg1) {
        // Байткод инструкций: 78
        // Строковые константы: "Unable to invoke no-args const...", "; constructor is not accessibl..."
        // Вызовы методов: java.lang.Class.getModifiers, java.lang.reflect.Modifier.isAbstract, java.lang.Class.getDeclaredConstructor, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.canAccess, java.lang.reflect.Constructor.getModifiers и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.ALLOW, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.BLOCK_ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.gson.internal.ObjectConstructor newDefaultImplementationConstructor(java.lang.reflect.Type arg0, java.lang.Class arg1) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$10.<init>, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$11.<init>, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$12.<init>, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$13.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.gson.internal.ObjectConstructor newUnsafeAllocator(java.lang.Class arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Unable to create instance of ", "; usage of JDK Unsafe is disab..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$19.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor$20.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.useJdkUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.instanceCreators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
