package com.viaversion.viaversion.libs.kyori.adventure.chat;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/chat/SignedMessage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface SignedMessage implements com.viaversion.viaversion.libs.kyori.adventure.identity.Identified, com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage$Signature signature(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl$SignatureImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage system(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.unbox, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessageImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.time.Instant timestamp();

    public abstract long salt();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage$Signature signature();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component unsignedContent();

    public abstract java.lang.String message();

    public boolean isSystem() {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.identity, com.viaversion.viaversion.libs.kyori.adventure.identity.Identity.nil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canDelete() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.signature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 39
        // Строковые константы: "timestamp", "salt", "signature" и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.timestamp, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.salt, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.signature, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.unsignedContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
