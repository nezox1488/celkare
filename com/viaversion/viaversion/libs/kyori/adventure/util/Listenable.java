package com.viaversion.viaversion.libs.kyori.adventure.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/util/Listenable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Listenable {

    // ========== ПОЛЯ ==========
    private final java.util.List listeners;

    // ========== МЕТОДЫ ==========

    public Listenable() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Listenable.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void forEachListener(java.util.function.Consumer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Listenable.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void addListener0(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Listenable.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void removeListener0(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Listenable.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
