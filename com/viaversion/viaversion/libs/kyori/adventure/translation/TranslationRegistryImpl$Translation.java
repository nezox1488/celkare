package com.viaversion.viaversion.libs.kyori.adventure.translation;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/translation/TranslationRegistryImpl$Translation.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TranslationRegistryImpl$Translation implements com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== ПОЛЯ ==========
    private final java.lang.String key;
    private final java.util.Map formats;
    final com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl this$0;

    // ========== МЕТОДЫ ==========

    TranslationRegistryImpl$Translation(com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "translation key"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.this$0, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.key, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.formats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void register(java.util.Locale arg0, java.text.MessageFormat arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "locale", "message format", "Translation already exists: %s..."
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.putIfAbsent, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.formats, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.text.MessageFormat translate(java.util.Locale arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "locale"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, java.util.Locale.getLanguage, java.util.Locale.<init>, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.access$000
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.formats, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 18
        // Строковые константы: "key", "formats"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.key, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.formats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.equals, java.util.Map.equals
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.key, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.formats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.key, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl$Translation.formats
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

}
