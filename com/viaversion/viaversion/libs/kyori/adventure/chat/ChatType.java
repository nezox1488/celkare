package com.viaversion.viaversion.libs.kyori.adventure.chat;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/chat/ChatType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ChatType implements com.viaversion.viaversion.libs.kyori.examination.Examinable, com.viaversion.viaversion.libs.kyori.adventure.key.Keyed {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType CHAT;
    public static final com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType SAY_COMMAND;
    public static final com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType MSG_COMMAND_INCOMING;
    public static final com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType MSG_COMMAND_OUTGOING;
    public static final com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType TEAM_MSG_COMMAND_INCOMING;
    public static final com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType TEAM_MSG_COMMAND_OUTGOING;
    public static final com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType EMOTE_COMMAND;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType chatType(com.viaversion.viaversion.libs.kyori.adventure.key.Keyed arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "key"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.key.Keyed.key, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatTypeImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound bind(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound bind(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "name"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.unbox, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatTypeImpl$BoundImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 6
        // Строковые константы: "key"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType.key, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
