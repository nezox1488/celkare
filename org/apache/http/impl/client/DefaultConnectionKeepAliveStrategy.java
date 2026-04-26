package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultConnectionKeepAliveStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultConnectionKeepAliveStrategy implements org.apache.http.conn.ConnectionKeepAliveStrategy {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.client.DefaultConnectionKeepAliveStrategy INSTANCE;

    // ========== МЕТОДЫ ==========

    public DefaultConnectionKeepAliveStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getKeepAliveDuration(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "HTTP response", "Keep-Alive", "timeout"
        // Числовые константы: 1000, -1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.headerIterator, org.apache.http.message.BasicHeaderElementIterator.<init>, org.apache.http.HeaderElementIterator.hasNext, org.apache.http.HeaderElementIterator.nextElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
