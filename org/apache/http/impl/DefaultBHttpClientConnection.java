package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/DefaultBHttpClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultBHttpClientConnection extends org.apache.http.impl.BHttpConnectionBase implements org.apache.http.HttpClientConnection {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.HttpMessageParser responseParser;
    private final org.apache.http.io.HttpMessageWriter requestWriter;

    // ========== МЕТОДЫ ==========

    public DefaultBHttpClientConnection(int arg0, int arg1, java.nio.charset.CharsetDecoder arg2, java.nio.charset.CharsetEncoder arg3, org.apache.http.config.MessageConstraints arg4, org.apache.http.entity.ContentLengthStrategy arg5, org.apache.http.entity.ContentLengthStrategy arg6, org.apache.http.io.HttpMessageWriterFactory arg7, org.apache.http.io.HttpMessageParserFactory arg8) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.http.impl.BHttpConnectionBase.<init>, org.apache.http.impl.DefaultBHttpClientConnection.getSessionOutputBuffer, org.apache.http.io.HttpMessageWriterFactory.create, org.apache.http.impl.DefaultBHttpClientConnection.getSessionInputBuffer, org.apache.http.io.HttpMessageParserFactory.create
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpRequestWriterFactory.INSTANCE, org.apache.http.impl.DefaultBHttpClientConnection.requestWriter, org.apache.http.impl.io.DefaultHttpResponseParserFactory.INSTANCE, org.apache.http.impl.DefaultBHttpClientConnection.responseParser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultBHttpClientConnection(int arg0, java.nio.charset.CharsetDecoder arg1, java.nio.charset.CharsetEncoder arg2, org.apache.http.config.MessageConstraints arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultBHttpClientConnection(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onResponseReceived(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onRequestSubmitted(org.apache.http.HttpRequest arg0) {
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

    public boolean isResponseAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.ensureOpen, org.apache.http.impl.DefaultBHttpClientConnection.awaitInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendRequestHeader(org.apache.http.HttpRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultBHttpClientConnection.ensureOpen, org.apache.http.io.HttpMessageWriter.write, org.apache.http.impl.DefaultBHttpClientConnection.onRequestSubmitted, org.apache.http.impl.DefaultBHttpClientConnection.incrementRequestCount
        // Доступ к полям: org.apache.http.impl.DefaultBHttpClientConnection.requestWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultBHttpClientConnection.ensureOpen, org.apache.http.HttpEntityEnclosingRequest.getEntity, org.apache.http.impl.DefaultBHttpClientConnection.prepareOutput, org.apache.http.HttpEntity.writeTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse receiveResponseHeader() throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.ensureOpen, org.apache.http.io.HttpMessageParser.parse, org.apache.http.impl.DefaultBHttpClientConnection.onResponseReceived, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // Доступ к полям: org.apache.http.impl.DefaultBHttpClientConnection.responseParser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void receiveResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "HTTP response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultBHttpClientConnection.ensureOpen, org.apache.http.impl.DefaultBHttpClientConnection.prepareInput, org.apache.http.HttpResponse.setEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.ensureOpen, org.apache.http.impl.DefaultBHttpClientConnection.doFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
