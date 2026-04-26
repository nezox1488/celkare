package org.apache.http.params;

// Декомпилировано с демаппингом из: org/apache/http/params/DefaultedHttpParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class DefaultedHttpParams extends org.apache.http.params.AbstractHttpParams {

    // ========== ПОЛЯ ==========
    private final org.apache.http.params.HttpParams local;
    private final org.apache.http.params.HttpParams defaults;

    // ========== МЕТОДЫ ==========

    public DefaultedHttpParams(org.apache.http.params.HttpParams arg0, org.apache.http.params.HttpParams arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "Local HTTP parameters"
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.local, org.apache.http.params.DefaultedHttpParams.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.params.HttpParams copy() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.params.HttpParams.copy, org.apache.http.params.DefaultedHttpParams.<init>
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.local, org.apache.http.params.DefaultedHttpParams.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getParameter(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.params.HttpParams.getParameter
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.local, org.apache.http.params.DefaultedHttpParams.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeParameter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.params.HttpParams.removeParameter
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.params.HttpParams setParameter(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.params.HttpParams.setParameter
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.params.HttpParams getDefaults() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getNames() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.params.DefaultedHttpParams.getNames, java.util.HashSet.<init>, java.util.Set.addAll
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.defaults, org.apache.http.params.DefaultedHttpParams.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getDefaultNames() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.params.DefaultedHttpParams.getNames, java.util.HashSet.<init>
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getLocalNames() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.params.DefaultedHttpParams.getNames, java.util.HashSet.<init>
        // Доступ к полям: org.apache.http.params.DefaultedHttpParams.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Set getNames(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "HttpParams instance does not i..."
        // Вызовы методов: org.apache.http.params.HttpParamsNames.getNames, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
