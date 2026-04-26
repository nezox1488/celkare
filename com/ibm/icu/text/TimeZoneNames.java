package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TimeZoneNames.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class TimeZoneNames implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -9180227029248969153;
    private static com.ibm.icu.text.TimeZoneNames$Cache TZNAMES_CACHE;
    private static final com.ibm.icu.text.TimeZoneNames$Factory TZNAMES_FACTORY;
    private static final java.lang.String FACTORY_NAME_PROP = "com.ibm.icu.text.TimeZoneNames.Factory.impl";
    private static final java.lang.String DEFAULT_FACTORY_CLASS = "com.ibm.icu.impl.TimeZoneNamesFactoryImpl";

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.TimeZoneNames getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.text.TimeZoneNames$Cache.getInstance
        // Доступ к полям: com.ibm.icu.text.TimeZoneNames.TZNAMES_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.TimeZoneNames getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.TimeZoneNames.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.TimeZoneNames getTZDBInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.TZDBTimeZoneNames.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.Set getAvailableMetaZoneIDs();

    public abstract java.util.Set getAvailableMetaZoneIDs(java.lang.String arg0);

    public abstract java.lang.String getMetaZoneID(java.lang.String arg0, long arg1);

    public abstract java.lang.String getReferenceZoneID(java.lang.String arg0, java.lang.String arg1);

    public abstract java.lang.String getMetaZoneDisplayName(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1);

    public final java.lang.String getDisplayName(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1, long arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.TimeZoneNames.getTimeZoneDisplayName, com.ibm.icu.text.TimeZoneNames.getMetaZoneID, com.ibm.icu.text.TimeZoneNames.getMetaZoneDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.String getTimeZoneDisplayName(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1);

    public java.lang.String getExemplarLocationName(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl.getDefaultExemplarLocationName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection find(java.lang.CharSequence arg0, int arg1, java.util.EnumSet arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "The method is not implemented ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void loadAllDisplayNames() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getDisplayNames(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType[] arg1, long arg2, java.lang.String[] arg3, int arg4) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.TimeZoneNames.getTimeZoneDisplayName, com.ibm.icu.text.TimeZoneNames.getMetaZoneID, com.ibm.icu.text.TimeZoneNames.getMetaZoneDisplayName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected TimeZoneNames() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.text.TimeZoneNames$Factory access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.TimeZoneNames.TZNAMES_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
