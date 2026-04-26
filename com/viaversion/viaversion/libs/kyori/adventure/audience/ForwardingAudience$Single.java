package com.viaversion.viaversion.libs.kyori.adventure.audience;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/audience/ForwardingAudience$Single.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ForwardingAudience$Single implements com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.audience.Audience audience();

    public java.lang.Iterable audiences() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, java.util.Collections.singleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional get(com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefaultFrom(com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointer arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.getOrDefaultFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.audience.Audience filterAudience(java.util.function.Predicate arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, java.util.function.Predicate.test, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachAudience(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.forEachAudience
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointers pointers() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.pointers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage arg0, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deleteMessage(com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage$Signature arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.deleteMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identified arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identity arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendActionBar(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendActionBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeader(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListFooter(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeaderAndFooter(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeaderAndFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendTitlePart(com.viaversion.viaversion.libs.kyori.adventure.title.TitlePart arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendTitlePart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearTitle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.clearTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetTitle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.resetTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void showBossBar(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.showBossBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void hideBossBar(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.hideBossBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.playSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.playSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Emitter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.playSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stopSound(com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.stopSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void openBook(com.viaversion.viaversion.libs.kyori.adventure.inventory.Book arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience$Single.audience, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.openBook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
