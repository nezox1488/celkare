package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/DefaultHttpRequestWriter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpRequestWriter extends org.apache.http.impl.io.AbstractMessageWriter {

    // ========== МЕТОДЫ ==========

    public DefaultHttpRequestWriter(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.message.LineFormatter arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequestWriter(org.apache.http.io.SessionOutputBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeHeadLine(org.apache.http.HttpRequest arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.HttpRequest.getRequestLine, org.apache.http.message.LineFormatter.formatRequestLine, org.apache.http.io.SessionOutputBuffer.writeLine
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpRequestWriter.lineFormatter, org.apache.http.impl.io.DefaultHttpRequestWriter.lineBuf, org.apache.http.impl.io.DefaultHttpRequestWriter.sessionBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeHeadLine(org.apache.http.HttpMessage arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestWriter.writeHeadLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
