package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/LocaleUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LocaleUtils {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.ConcurrentMap cLanguagesByCountry;
    private static final java.util.concurrent.ConcurrentMap cCountriesByLanguage;

    // ========== МЕТОДЫ ==========

    public LocaleUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Locale toLocale(java.lang.String arg0) {
        // Байткод инструкций: 323
        // Строковые константы: "", "", "#" и еще 12
        // Вызовы методов: java.lang.String.isEmpty, java.util.Locale.<init>, java.lang.String.contains, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List localeLookupList(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.LocaleUtils.localeLookupList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List localeLookupList(java.util.Locale arg0, java.util.Locale arg1) {
        // Байткод инструкций: 52
        // Строковые константы: ""
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.Locale.getVariant, java.lang.String.length, java.util.Locale.getLanguage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List availableLocaleList() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.commons.lang3.LocaleUtils$SyncAvoid.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set availableLocaleSet() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.commons.lang3.LocaleUtils$SyncAvoid.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isAvailableLocale(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.LocaleUtils.availableLocaleList, java.util.List.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.List languagesByCountry(java.lang.String arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.Collections.emptyList, java.util.concurrent.ConcurrentMap.get, java.util.ArrayList.<init>, org.apache.commons.lang3.LocaleUtils.availableLocaleList, java.util.List.size и другие...
        // Доступ к полям: org.apache.commons.lang3.LocaleUtils.cLanguagesByCountry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List countriesByLanguage(java.lang.String arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Collections.emptyList, java.util.concurrent.ConcurrentMap.get, java.util.ArrayList.<init>, org.apache.commons.lang3.LocaleUtils.availableLocaleList, java.util.List.size и другие...
        // Доступ к полям: org.apache.commons.lang3.LocaleUtils.cCountriesByLanguage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
