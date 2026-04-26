package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/DefaultConnectionReuseStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultConnectionReuseStrategy implements org.apache.http.ConnectionReuseStrategy {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.DefaultConnectionReuseStrategy INSTANCE;

    // ========== МЕТОДЫ ==========

    public DefaultConnectionReuseStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean keepAlive(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 132
        // Строковые константы: "HTTP response", "HTTP context", "Transfer-Encoding" и еще 6
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getProtocolVersion, org.apache.http.HttpResponse.getFirstHeader, org.apache.http.Header.getValue и другие...
        // Доступ к полям: org.apache.http.HttpVersion.HTTP_1_0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected org.apache.http.TokenIterator createTokenIterator(org.apache.http.HeaderIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.BasicTokenIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean canResponseHaveBody(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
