package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHttpEntityEnclosingRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHttpEntityEnclosingRequest extends org.apache.http.message.BasicHttpRequest implements org.apache.http.HttpEntityEnclosingRequest {

    // ========== ПОЛЯ ==========
    private org.apache.http.HttpEntity entity;

    // ========== МЕТОДЫ ==========

    public BasicHttpEntityEnclosingRequest(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.BasicHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpEntityEnclosingRequest(java.lang.String arg0, java.lang.String arg1, org.apache.http.ProtocolVersion arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.message.BasicHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpEntityEnclosingRequest(org.apache.http.RequestLine arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.message.BasicHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpEntity getEntity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHttpEntityEnclosingRequest.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.message.BasicHttpEntityEnclosingRequest.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean expectContinue() {
        // Байткод инструкций: 17
        // Строковые константы: "Expect", "100-continue"
        // Вызовы методов: org.apache.http.message.BasicHttpEntityEnclosingRequest.getFirstHeader, org.apache.http.Header.getValue, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
