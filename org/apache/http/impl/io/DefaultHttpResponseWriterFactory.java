package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/DefaultHttpResponseWriterFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpResponseWriterFactory implements org.apache.http.io.HttpMessageWriterFactory {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.io.DefaultHttpResponseWriterFactory INSTANCE;
    private final org.apache.http.message.LineFormatter lineFormatter;

    // ========== МЕТОДЫ ==========

    public DefaultHttpResponseWriterFactory(org.apache.http.message.LineFormatter arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.message.BasicLineFormatter.INSTANCE, org.apache.http.impl.io.DefaultHttpResponseWriterFactory.lineFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpResponseWriterFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpResponseWriterFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.io.HttpMessageWriter create(org.apache.http.io.SessionOutputBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpResponseWriter.<init>
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpResponseWriterFactory.lineFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
