package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/AbstractFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractFilter extends org.apache.logging.log4j.core.AbstractLifeCycle implements org.apache.logging.log4j.core.Filter {

    // ========== ПОЛЯ ==========
    protected final org.apache.logging.log4j.core.Filter$Result onMatch;
    protected final org.apache.logging.log4j.core.Filter$Result onMismatch;

    // ========== МЕТОДЫ ==========

    protected AbstractFilter() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractFilter(org.apache.logging.log4j.core.Filter$Result arg0, org.apache.logging.log4j.core.Filter$Result arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.AbstractFilter.onMatch, org.apache.logging.log4j.core.Filter$Result.DENY, org.apache.logging.log4j.core.filter.AbstractFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean equalsImpl(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.equalsImpl, java.lang.Object.getClass
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilter.onMatch, org.apache.logging.log4j.core.filter.AbstractFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.logging.log4j.core.Filter$Result getOnMatch() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.logging.log4j.core.Filter$Result getOnMismatch() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int hashCodeImpl() {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.hashCodeImpl, org.apache.logging.log4j.core.Filter$Result.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilter.onMatch, org.apache.logging.log4j.core.filter.AbstractFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
