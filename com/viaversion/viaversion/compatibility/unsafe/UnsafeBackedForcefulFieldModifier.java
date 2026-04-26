package com.viaversion.viaversion.compatibility.unsafe;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/compatibility/unsafe/UnsafeBackedForcefulFieldModifier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UnsafeBackedForcefulFieldModifier implements com.viaversion.viaversion.compatibility.ForcefulFieldModifier {

    // ========== ПОЛЯ ==========
    private final sun.misc.Unsafe unsafe;

    // ========== МЕТОДЫ ==========

    public UnsafeBackedForcefulFieldModifier() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 16
        // Строковые константы: "theUnsafe"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Class.getDeclaredField, java.lang.reflect.Field.setAccessible, java.lang.reflect.Field.get
        // Доступ к полям: com.viaversion.viaversion.compatibility.unsafe.UnsafeBackedForcefulFieldModifier.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setField(java.lang.reflect.Field arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "field must not be null"
        // Вызовы методов: java.util.Objects.requireNonNull, sun.misc.Unsafe.staticFieldBase, sun.misc.Unsafe.objectFieldOffset, sun.misc.Unsafe.staticFieldOffset, sun.misc.Unsafe.putObject
        // Доступ к полям: com.viaversion.viaversion.compatibility.unsafe.UnsafeBackedForcefulFieldModifier.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
