package org.apache.http.params;

// Декомпилировано с демаппингом из: org/apache/http/params/AbstractHttpParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttpParams implements org.apache.http.params.HttpParams, org.apache.http.params.HttpParamsNames {

    // ========== МЕТОДЫ ==========

    protected AbstractHttpParams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getLongParameter(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.getParameter, java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public org.apache.http.params.HttpParams setLongParameter(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Long.valueOf, org.apache.http.params.AbstractHttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getIntParameter(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.getParameter, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.params.HttpParams setIntParameter(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.http.params.AbstractHttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDoubleParameter(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.getParameter, java.lang.Double.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public org.apache.http.params.HttpParams setDoubleParameter(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Double.valueOf, org.apache.http.params.AbstractHttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBooleanParameter(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.getParameter, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.params.HttpParams setBooleanParameter(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.setParameter
        // Доступ к полям: java.lang.Boolean.TRUE, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isParameterTrue(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isParameterFalse(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getNames() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
