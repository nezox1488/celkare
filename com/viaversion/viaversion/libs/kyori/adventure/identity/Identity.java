package com.viaversion.viaversion.libs.kyori.adventure.identity;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/identity/Identity.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Identity implements com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer NAME;
    public static final com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer UUID;
    public static final com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer DISPLAY_NAME;
    public static final com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer LOCALE;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.identity.Identity nil() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.identity.NilIdentity.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.identity.Identity identity(java.util.UUID arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.UUID.equals, com.viaversion.viaversion.libs.kyori.adventure.identity.IdentityImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.identity.NilIdentity.NIL_UUID, com.viaversion.viaversion.libs.kyori.adventure.identity.NilIdentity.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.UUID uuid();

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 6
        // Строковые константы: "uuid"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.identity.Identity.uuid, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
