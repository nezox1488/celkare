package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICULocaleService$LocaleKeyFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class ICULocaleService$LocaleKeyFactory implements com.ibm.icu.impl.ICUService$Factory {

    // ========== ПОЛЯ ==========
    protected final java.lang.String name;
    protected final boolean visible;
    public static final boolean VISIBLE = 1;
    public static final boolean INVISIBLE = 0;

    // ========== МЕТОДЫ ==========

    protected ICULocaleService$LocaleKeyFactory(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.visible, com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ICULocaleService$LocaleKeyFactory(boolean arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.visible, com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object create(com.ibm.icu.impl.ICUService$Key arg0, com.ibm.icu.impl.ICUService arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.handlesKey, com.ibm.icu.impl.ICULocaleService$LocaleKey.kind, com.ibm.icu.impl.ICULocaleService$LocaleKey.currentLocale, com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.handleCreate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean handlesKey(com.ibm.icu.impl.ICUService$Key arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.ICUService$Key.currentID, com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.getSupportedIDs, java.util.Set.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void updateVisibleIDs(java.util.Map arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.getSupportedIDs, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map.put
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDisplayName(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object handleCreate(com.ibm.icu.util.ULocale arg0, int arg1, com.ibm.icu.impl.ICUService arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isSupportedID(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.getSupportedIDs, java.util.Set.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.Set getSupportedIDs() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: ", name: ", ", visible: "
        // Вызовы методов: java.lang.Object.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.name, com.ibm.icu.impl.ICULocaleService$LocaleKeyFactory.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
