package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICULocaleService$SimpleLocaleKeyFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICULocaleService$SimpleLocaleKeyFactory extends com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory {

    // ========== ПОЛЯ ==========
    private final java.lang.Object obj;
    private final java.lang.String field4;
    private final int kind;

    // ========== МЕТОДЫ ==========

    public ICULocaleService$SimpleLocaleKeyFactory(java.lang.Object arg0, com.ibm.icu.util.ULocale arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ICULocaleService$SimpleLocaleKeyFactory(java.lang.Object arg0, com.ibm.icu.util.ULocale arg1, int arg2, boolean arg3, java.lang.String arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.<init>, com.ibm.icu.util.ULocale.getBaseName
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.obj, com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.id, com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.kind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object create(com.ibm.icu.impl.ICUService$Key arg0, com.ibm.icu.impl.ICUService arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKey.kind, com.ibm.icu.impl.ICULocaleService$LocaleKey.currentID, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.kind, com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.id, com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isSupportedID(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void updateVisibleIDs(java.util.Map arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.put, java.util.Map.remove
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.visible, com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: ", id: ", ", kind: "
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.id, com.ibm.icu.impl.ICULocaleService$SimpleLocaleKeyFactory.kind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
