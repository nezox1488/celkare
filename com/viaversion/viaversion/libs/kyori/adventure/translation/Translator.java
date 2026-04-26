package com.viaversion.viaversion.libs.kyori.adventure.translation;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/translation/Translator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Translator {

    // ========== МЕТОДЫ ==========

    public static java.util.Locale parseLocale(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "_"
        // Вызовы методов: java.lang.String.split, java.util.Locale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.key.Key name();

    public abstract java.text.MessageFormat translate(java.lang.String arg0, java.util.Locale arg1);

}
