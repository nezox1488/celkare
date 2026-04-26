package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/RelativeDateFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RelativeDateFormat extends com.ibm.icu.text.DateFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1131984966440549435;
    private com.ibm.icu.text.DateFormat fDateFormat;
    private com.ibm.icu.text.DateFormat fTimeFormat;
    private com.ibm.icu.text.MessageFormat fCombinedFormat;
    private com.ibm.icu.text.SimpleDateFormat fDateTimeFormat;
    private java.lang.String fDatePattern;
    private java.lang.String fTimePattern;
    int fDateStyle;
    int fTimeStyle;
    com.ibm.icu.util.ULocale fLocale;
    private transient java.util.List fDates;
    private boolean combinedFormatHasDateAtStart;
    private boolean capitalizationInfoIsSet;
    private boolean capitalizationOfRelativeUnitsForListOrMenu;
    private boolean capitalizationOfRelativeUnitsForStandAlone;
    private transient com.ibm.icu.text.BreakIterator capitalizationBrkIter;

    // ========== МЕТОДЫ ==========

    public RelativeDateFormat(int arg0, int arg1, com.ibm.icu.util.ULocale arg2, com.ibm.icu.util.Calendar arg3) {
        // Байткод инструкций: 144
        // Строковые константы: "Can't create SimpleDateFormat ...", "Can't create SimpleDateFormat ..."
        // Вызовы методов: com.ibm.icu.text.DateFormat.<init>, com.ibm.icu.text.DateFormat.getDateInstance, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.SimpleDateFormat.toPattern, com.ibm.icu.text.DateFormat.getTimeInstance и другие...
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.fDateTimeFormat, com.ibm.icu.impl.RelativeDateFormat.fDatePattern, com.ibm.icu.impl.RelativeDateFormat.fTimePattern, com.ibm.icu.impl.RelativeDateFormat.fDates, com.ibm.icu.impl.RelativeDateFormat.combinedFormatHasDateAtStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuffer format(com.ibm.icu.util.Calendar arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 222
        // Строковые константы: "'", "'", "''" и еще 2
        // Вызовы методов: com.ibm.icu.impl.RelativeDateFormat.getContext, com.ibm.icu.impl.RelativeDateFormat.dayDifference, com.ibm.icu.impl.RelativeDateFormat.getStringForDay, java.lang.String.length, java.lang.String.codePointAt и другие...
        // Доступ к полям: com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.impl.RelativeDateFormat.fDateStyle, com.ibm.icu.impl.RelativeDateFormat.fDateTimeFormat, com.ibm.icu.impl.RelativeDateFormat.fDatePattern, com.ibm.icu.impl.RelativeDateFormat.fTimePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parse(java.lang.String arg0, com.ibm.icu.util.Calendar arg1, java.text.ParsePosition arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "Relative Date parse is not imp..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContext(com.ibm.icu.text.DisplayContext arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.text.DateFormat.setContext, com.ibm.icu.impl.RelativeDateFormat.initCapitalizationContextInfo, com.ibm.icu.text.BreakIterator.getSentenceInstance
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.capitalizationInfoIsSet, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_UI_LIST_OR_MENU, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_STANDALONE, com.ibm.icu.impl.RelativeDateFormat.fLocale, com.ibm.icu.impl.RelativeDateFormat.capitalizationBrkIter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getStringForDay(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.RelativeDateFormat.loadDates, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.fDates, com.ibm.icu.impl.RelativeDateFormat$URelativeString.offset, com.ibm.icu.impl.RelativeDateFormat$URelativeString.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void loadDates() {
        // Байткод инструкций: 22
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "fields/day/relative"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, java.util.ArrayList.<init>, com.ibm.icu.impl.RelativeDateFormat$RelDateFmtDataSink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.fLocale, com.ibm.icu.impl.RelativeDateFormat.fDates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initCapitalizationContextInfo(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "contextTransforms/relative"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getWithFallback, com.ibm.icu.impl.ICUResourceBundle.getIntVector
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.capitalizationOfRelativeUnitsForListOrMenu, com.ibm.icu.impl.RelativeDateFormat.capitalizationOfRelativeUnitsForStandAlone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int dayDifference(com.ibm.icu.util.Calendar arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.util.Calendar.clone, java.lang.System.currentTimeMillis, java.util.Date.<init>, com.ibm.icu.util.Calendar.clear, com.ibm.icu.util.Calendar.setTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.ibm.icu.util.Calendar initializeCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.util.Calendar.getInstance
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.MessageFormat initializeCombinedFormat(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 120
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "calendar/", "/DateTimePatterns" и еще 4
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.Calendar.getType, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.fDateStyle, com.ibm.icu.impl.RelativeDateFormat.combinedFormatHasDateAtStart, com.ibm.icu.impl.RelativeDateFormat.fCombinedFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(com.ibm.icu.impl.RelativeDateFormat arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.RelativeDateFormat.getStringForDay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List access$100(com.ibm.icu.impl.RelativeDateFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.RelativeDateFormat.fDates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
