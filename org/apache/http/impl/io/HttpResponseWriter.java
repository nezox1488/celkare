package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/HttpResponseWriter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpResponseWriter extends org.apache.http.impl.io.AbstractMessageWriter {

    // ========== МЕТОДЫ ==========

    public HttpResponseWriter(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.message.LineFormatter arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeHeadLine(org.apache.http.HttpResponse arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.HttpResponse.getStatusLine, org.apache.http.message.LineFormatter.formatStatusLine, org.apache.http.io.SessionOutputBuffer.writeLine
        // Доступ к полям: org.apache.http.impl.io.HttpResponseWriter.lineFormatter, org.apache.http.impl.io.HttpResponseWriter.lineBuf, org.apache.http.impl.io.HttpResponseWriter.sessionBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeHeadLine(org.apache.http.HttpMessage arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.HttpResponseWriter.writeHeadLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
