package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUService$SimpleFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICUService$SimpleFactory implements com.ibm.icu.impl.ICUService$Factory {

    // ========== ПОЛЯ ==========
    protected java.lang.Object instance;
    protected java.lang.String field4;
    protected boolean visible;

    // ========== МЕТОДЫ ==========

    public ICUService$SimpleFactory(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUService$SimpleFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ICUService$SimpleFactory(java.lang.Object arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "Instance or id is null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUService$SimpleFactory.instance, com.ibm.icu.impl.ICUService$SimpleFactory.id, com.ibm.icu.impl.ICUService$SimpleFactory.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object create(com.ibm.icu.impl.ICUService$Key arg0, com.ibm.icu.impl.ICUService arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.ICUService$Key.currentID, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.ICUService$SimpleFactory.id, com.ibm.icu.impl.ICUService$SimpleFactory.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateVisibleIDs(java.util.Map arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.put, java.util.Map.remove
        // Доступ к полям: com.ibm.icu.impl.ICUService$SimpleFactory.visible, com.ibm.icu.impl.ICUService$SimpleFactory.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDisplayName(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.ICUService$SimpleFactory.visible, com.ibm.icu.impl.ICUService$SimpleFactory.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: ", id: ", ", visible: "
        // Вызовы методов: java.lang.Object.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.ICUService$SimpleFactory.id, com.ibm.icu.impl.ICUService$SimpleFactory.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
