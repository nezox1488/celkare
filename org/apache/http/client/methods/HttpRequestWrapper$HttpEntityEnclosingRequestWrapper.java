package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/HttpRequestWrapper$HttpEntityEnclosingRequestWrapper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class HttpRequestWrapper$HttpEntityEnclosingRequestWrapper extends org.apache.http.client.methods.HttpRequestWrapper implements org.apache.http.HttpEntityEnclosingRequest {

    // ========== ПОЛЯ ==========
    private org.apache.http.HttpEntity entity;

    // ========== МЕТОДЫ ==========

    public HttpRequestWrapper$HttpEntityEnclosingRequestWrapper(org.apache.http.HttpEntityEnclosingRequest arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.client.methods.HttpRequestWrapper.<init>, org.apache.http.HttpEntityEnclosingRequest.getEntity
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper$HttpEntityEnclosingRequestWrapper.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpEntity getEntity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper$HttpEntityEnclosingRequestWrapper.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper$HttpEntityEnclosingRequestWrapper.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean expectContinue() {
        // Байткод инструкций: 17
        // Строковые константы: "Expect", "100-continue"
        // Вызовы методов: org.apache.http.client.methods.HttpRequestWrapper$HttpEntityEnclosingRequestWrapper.getFirstHeader, org.apache.http.Header.getValue, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
