package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/UnsafeAllocator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class UnsafeAllocator {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.gson.internal.UnsafeAllocator INSTANCE;

    // ========== МЕТОДЫ ==========

    public UnsafeAllocator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object newInstance(java.lang.Class arg0) throws java.lang.Exception;

    private static void assertInstantiable(java.lang.Class arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "UnsafeAllocator is used for no..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor.checkInstantiable, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.libs.gson.internal.UnsafeAllocator create() {
        // Байткод инструкций: 116
        // Строковые константы: "sun.misc.Unsafe", "theUnsafe", "allocateInstance" и еще 3
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredField, java.lang.reflect.Field.setAccessible, java.lang.reflect.Field.get, java.lang.Class.getMethod и другие...
        // Доступ к полям: java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(java.lang.Class arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.UnsafeAllocator.assertInstantiable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
