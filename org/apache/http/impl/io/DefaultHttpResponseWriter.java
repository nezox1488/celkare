package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/DefaultHttpResponseWriter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpResponseWriter extends org.apache.http.impl.io.AbstractMessageWriter {

    // ========== МЕТОДЫ ==========

    public DefaultHttpResponseWriter(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.message.LineFormatter arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpResponseWriter(org.apache.http.io.SessionOutputBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeHeadLine(org.apache.http.HttpResponse arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.HttpResponse.getStatusLine, org.apache.http.message.LineFormatter.formatStatusLine, org.apache.http.io.SessionOutputBuffer.writeLine
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpResponseWriter.lineFormatter, org.apache.http.impl.io.DefaultHttpResponseWriter.lineBuf, org.apache.http.impl.io.DefaultHttpResponseWriter.sessionBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeHeadLine(org.apache.http.HttpMessage arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpResponseWriter.writeHeadLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
