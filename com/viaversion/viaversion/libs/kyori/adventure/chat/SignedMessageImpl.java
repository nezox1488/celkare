package com.viaversion.viaversion.libs.kyori.adventure.chat;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/chat/SignedMessageImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SignedMessageImpl implements com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage {

    // ========== ПОЛЯ ==========
    static final java.security.SecureRandom RANDOM;
    private final java.time.Instant instant;
    private final long salt;
    private final java.lang.String message;
    private final com.viaversion.viaversion.libs.kyori.adventure.text.Component unsignedContent;

    // ========== МЕТОДЫ ==========

    SignedMessageImpl(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.time.Instant.now, java.security.SecureRandom.nextLong
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.instant, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.RANDOM, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.salt, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.message, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.unsignedContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.time.Instant timestamp() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.instant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long salt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.salt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage$Signature signature() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component unsignedContent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.unsignedContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String message() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.identity.Identity identity() {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.identity.Identity.nil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
