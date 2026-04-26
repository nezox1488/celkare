package com.viaversion.viaversion.libs.kyori.adventure.audience;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/audience/Audience.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Audience implements com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointered {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.audience.Audience empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.audience.EmptyAudience.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.audience.Audience audience(com.viaversion.viaversion.libs.kyori.adventure.audience.Audience[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.empty, java.util.Arrays.asList, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.audience
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience audience(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toAudience() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.audience.Audiences.COLLECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.audience.Audience filterAudience(java.util.function.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Predicate.test, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachAudience(java.util.function.Consumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType.SYSTEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.identity.Identity.nil, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identified arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identity arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identified arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType.CHAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identity arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType.CHAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identified arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identity arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identified arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.identity.Identified.identity, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identity arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType.CHAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage arg0, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.unsignedContent, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.message, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.isSystem, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType.CHAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deleteMessage(com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.canDelete, com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage.signature, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.deleteMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deleteMessage(com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage$Signature arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendActionBar(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendActionBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendActionBar(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeader(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeader(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeaderAndFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListFooter(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListFooter(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeaderAndFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeaderAndFooter(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeaderAndFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeaderAndFooter(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void showTitle(com.viaversion.viaversion.libs.kyori.adventure.title.Title arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.title.Title.times, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendTitlePart, com.viaversion.viaversion.libs.kyori.adventure.title.Title.subtitle, com.viaversion.viaversion.libs.kyori.adventure.title.Title.title
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.title.TitlePart.TIMES, com.viaversion.viaversion.libs.kyori.adventure.title.TitlePart.SUBTITLE, com.viaversion.viaversion.libs.kyori.adventure.title.TitlePart.TITLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendTitlePart(com.viaversion.viaversion.libs.kyori.adventure.title.TitlePart arg0, java.lang.Object arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearTitle() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetTitle() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void showBossBar(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void hideBossBar(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Emitter arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stopSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "sound"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound.asStop, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.stopSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stopSound(com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void openBook(com.viaversion.viaversion.libs.kyori.adventure.inventory.Book$Builder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.inventory.Book$Builder.build, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.openBook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void openBook(com.viaversion.viaversion.libs.kyori.adventure.inventory.Book arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Iterable lambda$audience$0(java.lang.Iterable arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
