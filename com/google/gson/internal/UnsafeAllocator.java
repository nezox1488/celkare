package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/UnsafeAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class UnsafeAllocator {

    // ========== МЕТОДЫ ==========

    public UnsafeAllocator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object newInstance(java.lang.Class arg0) throws java.lang.Exception;

    public static com.google.gson.internal.UnsafeAllocator create() {
        // Байткод инструкций: 116
        // Строковые константы: "sun.misc.Unsafe", "theUnsafe", "allocateInstance" и еще 3
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredField, java.lang.reflect.Field.setAccessible, java.lang.reflect.Field.get, java.lang.Class.getMethod и другие...
        // Доступ к полям: java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void assertInstantiable(java.lang.Class arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Interface can't be instantiate...", "Abstract class can't be instan..."
        // Вызовы методов: java.lang.Class.getModifiers, java.lang.reflect.Modifier.isInterface, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(java.lang.Class arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.internal.UnsafeAllocator.assertInstantiable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
