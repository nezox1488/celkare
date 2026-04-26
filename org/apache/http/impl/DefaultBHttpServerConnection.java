package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/DefaultBHttpServerConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultBHttpServerConnection extends org.apache.http.impl.BHttpConnectionBase implements org.apache.http.HttpServerConnection {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.HttpMessageParser requestParser;
    private final org.apache.http.io.HttpMessageWriter responseWriter;

    // ========== МЕТОДЫ ==========

    public DefaultBHttpServerConnection(int arg0, int arg1, java.nio.charset.CharsetDecoder arg2, java.nio.charset.CharsetEncoder arg3, org.apache.http.config.MessageConstraints arg4, org.apache.http.entity.ContentLengthStrategy arg5, org.apache.http.entity.ContentLengthStrategy arg6, org.apache.http.io.HttpMessageParserFactory arg7, org.apache.http.io.HttpMessageWriterFactory arg8) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.http.impl.BHttpConnectionBase.<init>, org.apache.http.impl.DefaultBHttpServerConnection.getSessionInputBuffer, org.apache.http.io.HttpMessageParserFactory.create, org.apache.http.impl.DefaultBHttpServerConnection.getSessionOutputBuffer, org.apache.http.io.HttpMessageWriterFactory.create
        // Доступ к полям: org.apache.http.impl.entity.DisallowIdentityContentLengthStrategy.INSTANCE, org.apache.http.impl.io.DefaultHttpRequestParserFactory.INSTANCE, org.apache.http.impl.DefaultBHttpServerConnection.requestParser, org.apache.http.impl.io.DefaultHttpResponseWriterFactory.INSTANCE, org.apache.http.impl.DefaultBHttpServerConnection.responseWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultBHttpServerConnection(int arg0, java.nio.charset.CharsetDecoder arg1, java.nio.charset.CharsetEncoder arg2, org.apache.http.config.MessageConstraints arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.DefaultBHttpServerConnection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultBHttpServerConnection(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.DefaultBHttpServerConnection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onRequestReceived(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onResponseSubmitted(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.BHttpConnectionBase.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpRequest receiveRequestHeader() throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.DefaultBHttpServerConnection.ensureOpen, org.apache.http.io.HttpMessageParser.parse, org.apache.http.impl.DefaultBHttpServerConnection.onRequestReceived, org.apache.http.impl.DefaultBHttpServerConnection.incrementRequestCount
        // Доступ к полям: org.apache.http.impl.DefaultBHttpServerConnection.requestParser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void receiveRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultBHttpServerConnection.ensureOpen, org.apache.http.impl.DefaultBHttpServerConnection.prepareInput, org.apache.http.HttpEntityEnclosingRequest.setEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendResponseHeader(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "HTTP response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultBHttpServerConnection.ensureOpen, org.apache.http.io.HttpMessageWriter.write, org.apache.http.impl.DefaultBHttpServerConnection.onResponseSubmitted, org.apache.http.HttpResponse.getStatusLine
        // Доступ к полям: org.apache.http.impl.DefaultBHttpServerConnection.responseWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "HTTP response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultBHttpServerConnection.ensureOpen, org.apache.http.HttpResponse.getEntity, org.apache.http.impl.DefaultBHttpServerConnection.prepareOutput, org.apache.http.HttpEntity.writeTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.DefaultBHttpServerConnection.ensureOpen, org.apache.http.impl.DefaultBHttpServerConnection.doFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
