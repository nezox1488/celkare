package com.viaversion.viaversion.libs.kyori.adventure.translation;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/translation/TranslationRegistry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TranslationRegistry implements com.viaversion.viaversion.libs.kyori.adventure.translation.Translator {

    // ========== ПОЛЯ ==========
    public static final java.util.regex.Pattern SINGLE_QUOTE_PATTERN;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistry create(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "name"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistryImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean contains(java.lang.String arg0);

    public abstract java.text.MessageFormat translate(java.lang.String arg0, java.util.Locale arg1);

    public abstract void defaultLocale(java.util.Locale arg0);

    public abstract void register(java.lang.String arg0, java.util.Locale arg1, java.text.MessageFormat arg2);

    public void registerAll(java.util.Locale arg0, java.util.Map arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.keySet, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistry.registerAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerAll(java.util.Locale arg0, java.nio.file.Path arg1, boolean arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.nio.file.Files.newBufferedReader, java.util.PropertyResourceBundle.<init>, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistry.registerAll, java.io.BufferedReader.close, java.lang.Throwable.addSuppressed
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerAll(java.util.Locale arg0, java.util.ResourceBundle arg1, boolean arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.ResourceBundle.keySet, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistry.registerAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerAll(java.util.Locale arg0, java.util.Set arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Invalid key (and %d more)"
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Function.apply, com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistry.register и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void unregister(java.lang.String arg0);

    private static java.text.MessageFormat lambda$registerAll$0(java.util.ResourceBundle arg0, boolean arg1, java.util.Locale arg2, java.lang.String arg3) {
        // Байткод инструкций: 20
        // Строковые константы: "''"
        // Вызовы методов: java.util.ResourceBundle.getString, java.util.regex.Pattern.matcher, java.util.regex.Matcher.replaceAll, java.text.MessageFormat.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.TranslationRegistry.SINGLE_QUOTE_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
