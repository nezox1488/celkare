package com.viaversion.viaversion.libs.kyori.adventure.audience;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/audience/ForwardingAudience.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ForwardingAudience implements com.viaversion.viaversion.libs.kyori.adventure.audience.Audience {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Iterable audiences();

    public com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointers pointers() {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.pointer.Pointers.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.audience.Audience filterAudience(java.util.function.Predicate arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachAudience(java.util.function.Consumer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.forEachAudience
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage arg0, com.viaversion.viaversion.libs.kyori.adventure.chat.ChatType$Bound arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deleteMessage(com.viaversion.viaversion.libs.kyori.adventure.chat.SignedMessage$Signature arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.deleteMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identified arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMessage(com.viaversion.viaversion.libs.kyori.adventure.identity.Identity arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.audience.MessageType arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendActionBar(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendActionBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeader(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListFooter(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPlayerListHeaderAndFooter(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendPlayerListHeaderAndFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendTitlePart(com.viaversion.viaversion.libs.kyori.adventure.title.TitlePart arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.sendTitlePart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearTitle() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.clearTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetTitle() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.resetTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void showBossBar(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.showBossBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void hideBossBar(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.hideBossBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.playSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.playSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playSound(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Emitter arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.playSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stopSound(com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.stopSound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void openBook(com.viaversion.viaversion.libs.kyori.adventure.inventory.Book arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.audience.ForwardingAudience.audiences, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.audience.Audience.openBook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
