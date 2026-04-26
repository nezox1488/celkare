package com.viaversion.viaversion.libs.kyori.adventure.text.flattener;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/flattener/ComponentFlattener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ComponentFlattener implements com.viaversion.viaversion.libs.kyori.adventure.util.Buildable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener basic() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.BASIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener textOnly() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.TEXT_ONLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void flatten(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg1);

}
