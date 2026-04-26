package com.viaversion.viaversion.libs.kyori.adventure.permission;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/permission/PermissionChecker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PermissionChecker implements java.util.function.Predicate {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer POINTER;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.permission.PermissionChecker always(com.viaversion.viaversion.libs.kyori.adventure.util.TriState arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.TriState.TRUE, com.viaversion.viaversion.libs.kyori.adventure.permission.PermissionCheckers.TRUE, com.viaversion.viaversion.libs.kyori.adventure.util.TriState.FALSE, com.viaversion.viaversion.libs.kyori.adventure.permission.PermissionCheckers.FALSE, com.viaversion.viaversion.libs.kyori.adventure.permission.PermissionCheckers.NOT_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.util.TriState value(java.lang.String arg0);

    public boolean test(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.permission.PermissionChecker.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.TriState.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean test(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.permission.PermissionChecker.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
