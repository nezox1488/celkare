package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/HttpEntityEnclosingRequestBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class HttpEntityEnclosingRequestBase extends org.apache.http.client.methods.HttpRequestBase implements org.apache.http.HttpEntityEnclosingRequest {

    // ========== ПОЛЯ ==========
    private org.apache.http.HttpEntity entity;

    // ========== МЕТОДЫ ==========

    public HttpEntityEnclosingRequestBase() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpEntity getEntity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.HttpEntityEnclosingRequestBase.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.client.methods.HttpEntityEnclosingRequestBase.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean expectContinue() {
        // Байткод инструкций: 17
        // Строковые константы: "Expect", "100-continue"
        // Вызовы методов: org.apache.http.client.methods.HttpEntityEnclosingRequestBase.getFirstHeader, org.apache.http.Header.getValue, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.clone, org.apache.http.client.utils.CloneUtils.cloneObject
        // Доступ к полям: org.apache.http.client.methods.HttpEntityEnclosingRequestBase.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
