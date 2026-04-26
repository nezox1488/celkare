package org.apache.commons.lang3.text;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/StrLookup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class StrLookup {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.lang3.text.StrLookup NONE_LOOKUP;
    private static final org.apache.commons.lang3.text.StrLookup SYSTEM_PROPERTIES_LOOKUP;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.text.StrLookup noneLookup() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.lang3.text.StrLookup.NONE_LOOKUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrLookup systemPropertiesLookup() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.lang3.text.StrLookup.SYSTEM_PROPERTIES_LOOKUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrLookup mapLookup(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrLookup$MapStrLookup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected StrLookup() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.String lookup(java.lang.String arg0);

}
