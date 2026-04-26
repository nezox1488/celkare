package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultBackoffStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultBackoffStrategy implements org.apache.http.client.ConnectionBackoffStrategy {

    // ========== МЕТОДЫ ==========

    public DefaultBackoffStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean shouldBackoff(java.lang.Throwable arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean shouldBackoff(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
