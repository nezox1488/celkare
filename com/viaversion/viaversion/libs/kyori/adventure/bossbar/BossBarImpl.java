package com.viaversion.viaversion.libs.kyori.adventure.bossbar;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/bossbar/BossBarImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BossBarImpl extends com.viaversion.viaversion.libs.kyori.adventure.bossbar.HackyBossBarPlatformBridge implements com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar {

    // ========== ПОЛЯ ==========
    private final java.util.List listeners;
    private com.viaversion.viaversion.libs.kyori.adventure.text.Component name;
    private float progress;
    private com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color color;
    private com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay overlay;
    private final java.util.Set flags;
    com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImplementation implementation;

    // ========== МЕТОДЫ ==========

    BossBarImpl(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, float arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg2, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "name", "color", "overlay"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.HackyBossBarPlatformBridge.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, java.util.EnumSet.noneOf, java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.listeners, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.name, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.progress, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BossBarImpl(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, float arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg2, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg3, java.util.Set arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.<init>, java.util.Set.addAll
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component name() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar name(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "name"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Objects.equals, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.forEachListener
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float progress() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar progress(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.checkProgress, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.forEachListener
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void checkProgress(float arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "progress must be between 0.0 a..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color color() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar color(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "color"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.forEachListener
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay overlay() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.overlay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar overlay(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "overlay"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.forEachListener
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.overlay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set flags() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar flags(java.util.Set arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Set.isEmpty, java.util.EnumSet.copyOf, java.util.Set.clear, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.forEachListener, java.util.Set.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasFlag(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addFlag(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.editFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeFlag(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.editFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar editFlags(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag arg0, java.util.function.BiPredicate arg1, java.util.function.BiConsumer arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.function.BiPredicate.test, java.util.Collections.singleton, java.util.function.BiConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addFlags(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.editFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeFlags(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.editFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar editFlags(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag[] arg0, java.util.function.BiPredicate arg1, java.util.function.BiConsumer arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.function.BiPredicate.test, java.util.EnumSet.noneOf, java.util.Set.add, java.util.function.BiConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addFlags(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.editFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeFlags(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.editFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar editFlags(java.lang.Iterable arg0, java.util.function.BiPredicate arg1, java.util.function.BiConsumer arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.BiPredicate.test, java.util.EnumSet.noneOf
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addListener(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeListener(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void forEachListener(java.util.function.Consumer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void onFlagsAdded(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl arg0, java.util.Set arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.forEachListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void onFlagsRemoved(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl arg0, java.util.Set arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.forEachListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 39
        // Строковые константы: "name", "progress", "color" и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.name, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.progress, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.color, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.overlay, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.internal.Internals.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$onFlagsRemoved$7(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl arg0, java.util.Set arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.emptySet, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarFlagsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$onFlagsAdded$6(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl arg0, java.util.Set arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.emptySet, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarFlagsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$flags$5(java.util.Set arg0, java.util.Set arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarFlagsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$flags$4(java.util.Set arg0, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.emptySet, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarFlagsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$overlay$3(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg0, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarOverlayChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$color$2(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg0, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarColorChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$progress$1(float arg0, float arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarProgressChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$name$0(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener.bossBarNameChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
