package com.viaversion.viaversion.libs.kyori.adventure.text.flattener;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/flattener/ComponentFlattenerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ComponentFlattenerImpl implements com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener BASIC;
    static final com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener TEXT_ONLY;
    private static final int MAX_DEPTH = 512;
    private final java.util.Map flatteners;
    private final java.util.Map complexFlatteners;
    private final java.util.concurrent.ConcurrentMap propagatedFlatteners;
    private final java.util.function.Function unknownHandler;

    // ========== МЕТОДЫ ==========

    ComponentFlattenerImpl(java.util.Map arg0, java.util.Map arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, java.util.HashMap.<init>, java.util.Collections.unmodifiableMap
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.propagatedFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.complexFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.unknownHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flatten(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.flatten0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flatten0(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg1, int arg2) {
        // Байткод инструкций: 84
        // Строковые константы: "input", "listener", "Exceeded maximum depth of 512 ..."
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.flattener, com.viaversion.viaversion.libs.kyori.adventure.text.Component.style и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$Handler flattener(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.getClass, java.util.concurrent.ConcurrentMap.computeIfAbsent
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.propagatedFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$Handler.NONE, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.unknownHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder toBuilder() {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.complexFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.unknownHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.util.Buildable$Builder toBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.toBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$flattener$8(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.function.Function.apply, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener.component
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.unknownHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$Handler lambda$flattener$7(java.lang.Class arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.util.Map.get, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.complexFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$Handler.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$flattener$6(java.util.Map$Entry arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map$Entry.getValue, java.util.function.BiConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$flattener$5(com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg0, int arg1, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.flatten0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$flattener$4(java.util.function.BiConsumer arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.function.BiConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$flattener$3(com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg0, int arg1, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.flatten0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$flattener$2(java.util.Map$Entry arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getValue, java.util.function.Function.apply, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$flattener$1(java.util.function.Function arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.function.Function.apply, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String lambda$static$0(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
