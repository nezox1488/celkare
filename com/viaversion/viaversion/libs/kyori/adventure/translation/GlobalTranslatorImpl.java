package com.viaversion.viaversion.libs.kyori.adventure.translation;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/translation/GlobalTranslatorImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class GlobalTranslatorImpl implements com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslator {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.kyori.adventure.key.Key NAME;
    static final com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl INSTANCE;
    final com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer renderer;
    private final java.util.Set sources;

    // ========== МЕТОДЫ ==========

    private GlobalTranslatorImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.usingTranslationSource, java.util.concurrent.ConcurrentHashMap.<init>, java.util.Collections.newSetFromMap
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.renderer, com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.key.Key name() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable sources() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addSource(com.viaversion.viaversion.libs.kyori.adventure.translation.Translator arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "source", "GlobalTranslationSource"
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.IllegalArgumentException.<init>, java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeSource(com.viaversion.viaversion.libs.kyori.adventure.translation.Translator arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "source"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Set.remove
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.text.MessageFormat translate(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "key", "locale"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.translation.Translator.translate
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 6
        // Строковые константы: "sources"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
