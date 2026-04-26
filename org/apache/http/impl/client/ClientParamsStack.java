package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/ClientParamsStack.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ClientParamsStack extends org.apache.http.params.AbstractHttpParams {

    // ========== ПОЛЯ ==========
    protected final org.apache.http.params.HttpParams applicationParams;
    protected final org.apache.http.params.HttpParams clientParams;
    protected final org.apache.http.params.HttpParams requestParams;
    protected final org.apache.http.params.HttpParams overrideParams;

    // ========== МЕТОДЫ ==========

    public ClientParamsStack(org.apache.http.params.HttpParams arg0, org.apache.http.params.HttpParams arg1, org.apache.http.params.HttpParams arg2, org.apache.http.params.HttpParams arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.params.AbstractHttpParams.<init>
        // Доступ к полям: org.apache.http.impl.client.ClientParamsStack.applicationParams, org.apache.http.impl.client.ClientParamsStack.clientParams, org.apache.http.impl.client.ClientParamsStack.requestParams, org.apache.http.impl.client.ClientParamsStack.overrideParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ClientParamsStack(org.apache.http.impl.client.ClientParamsStack arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.ClientParamsStack.getApplicationParams, org.apache.http.impl.client.ClientParamsStack.getClientParams, org.apache.http.impl.client.ClientParamsStack.getRequestParams, org.apache.http.impl.client.ClientParamsStack.getOverrideParams, org.apache.http.impl.client.ClientParamsStack.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ClientParamsStack(org.apache.http.impl.client.ClientParamsStack arg0, org.apache.http.params.HttpParams arg1, org.apache.http.params.HttpParams arg2, org.apache.http.params.HttpParams arg3, org.apache.http.params.HttpParams arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.http.impl.client.ClientParamsStack.getApplicationParams, org.apache.http.impl.client.ClientParamsStack.getClientParams, org.apache.http.impl.client.ClientParamsStack.getRequestParams, org.apache.http.impl.client.ClientParamsStack.getOverrideParams, org.apache.http.impl.client.ClientParamsStack.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.params.HttpParams getApplicationParams() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.ClientParamsStack.applicationParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.params.HttpParams getClientParams() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.ClientParamsStack.clientParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.params.HttpParams getRequestParams() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.ClientParamsStack.requestParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.params.HttpParams getOverrideParams() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.ClientParamsStack.overrideParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getParameter(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Parameter name"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // Доступ к полям: org.apache.http.impl.client.ClientParamsStack.overrideParams, org.apache.http.impl.client.ClientParamsStack.requestParams, org.apache.http.impl.client.ClientParamsStack.clientParams, org.apache.http.impl.client.ClientParamsStack.applicationParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.params.HttpParams setParameter(java.lang.String arg0, java.lang.Object arg1) throws java.lang.UnsupportedOperationException {
        // Байткод инструкций: 5
        // Строковые константы: "Setting parameters in a stack ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeParameter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Removing parameters in a stack..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.params.HttpParams copy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
