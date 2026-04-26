package com.viaversion.viaversion.libs.kyori.adventure.pointer;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/pointer/Pointers.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Pointers implements com.viaversion.viaversion.libs.kyori.adventure.util.Buildable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointers empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.pointer.PointersImpl.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointers$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.pointer.PointersImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.Optional get(com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer arg0);

    public java.lang.Object getOrDefault(com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointers.get, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefaultFrom(com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointers.get, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean supports(com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer arg0);

}
