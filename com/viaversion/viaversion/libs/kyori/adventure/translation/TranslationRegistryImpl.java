package com.viaversion.viaversion.libs.kyori.adventure.translation;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/translation/TranslationRegistryImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TranslationRegistryImpl implements com.viaversion.viaversion.libs.kyori.examination.Examinable, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistry {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.kyori.adventure.key.Key name;
    private final java.util.Map translations;
    private java.util.Locale defaultLocale;

    // ========== МЕТОДЫ ==========

    TranslationRegistryImpl(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations, java.util.Locale.US, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.defaultLocale, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.lang.String arg0, java.util.Locale arg1, java.text.MessageFormat arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.computeIfAbsent, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.register
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unregister(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.key.Key name() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.text.MessageFormat translate(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.translate
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void defaultLocale(java.util.Locale arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "defaultLocale"
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.defaultLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 6
        // Строковые константы: "translations"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Object.equals, java.util.Map.equals, java.util.Locale.equals
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.name, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.defaultLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.name, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.translations, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.defaultLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.internal.Internals.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation lambda$register$0(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Locale access$000(com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.defaultLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
