package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/AbstractHttpServerConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttpServerConnection implements org.apache.http.HttpServerConnection {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.entity.EntitySerializer entityserializer;
    private final org.apache.http.impl.entity.EntityDeserializer entitydeserializer;
    private org.apache.http.io.SessionInputBuffer inbuffer;
    private org.apache.http.io.SessionOutputBuffer outbuffer;
    private org.apache.http.io.EofSensor eofSensor;
    private org.apache.http.io.HttpMessageParser requestParser;
    private org.apache.http.io.HttpMessageWriter responseWriter;
    private org.apache.http.impl.HttpConnectionMetricsImpl metrics;

    // ========== МЕТОДЫ ==========

    public AbstractHttpServerConnection() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.impl.AbstractHttpServerConnection.createEntitySerializer, org.apache.http.impl.AbstractHttpServerConnection.createEntityDeserializer
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.inbuffer, org.apache.http.impl.AbstractHttpServerConnection.outbuffer, org.apache.http.impl.AbstractHttpServerConnection.eofSensor, org.apache.http.impl.AbstractHttpServerConnection.requestParser, org.apache.http.impl.AbstractHttpServerConnection.responseWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void assertOpen() throws java.lang.IllegalStateException;

    protected org.apache.http.impl.entity.EntityDeserializer createEntityDeserializer() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.entity.LaxContentLengthStrategy.<init>, org.apache.http.impl.entity.DisallowIdentityContentLengthStrategy.<init>, org.apache.http.impl.entity.EntityDeserializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.entity.EntitySerializer createEntitySerializer() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.entity.StrictContentLengthStrategy.<init>, org.apache.http.impl.entity.EntitySerializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HttpRequestFactory createHttpRequestFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.http.impl.DefaultHttpRequestFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.HttpMessageParser createRequestParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.HttpRequestFactory arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.HttpMessageWriter createResponseWriter(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.params.HttpParams arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.HttpResponseWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.HttpConnectionMetricsImpl createConnectionMetrics(org.apache.http.io.HttpTransportMetrics arg0, org.apache.http.io.HttpTransportMetrics arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.HttpConnectionMetricsImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void init(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.io.SessionOutputBuffer arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "Input session buffer", "Output session buffer"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.AbstractHttpServerConnection.createHttpRequestFactory, org.apache.http.impl.AbstractHttpServerConnection.createRequestParser, org.apache.http.impl.AbstractHttpServerConnection.createResponseWriter, org.apache.http.io.SessionInputBuffer.getMetrics
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.inbuffer, org.apache.http.impl.AbstractHttpServerConnection.outbuffer, org.apache.http.impl.AbstractHttpServerConnection.eofSensor, org.apache.http.impl.AbstractHttpServerConnection.requestParser, org.apache.http.impl.AbstractHttpServerConnection.responseWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpRequest receiveRequestHeader() throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.AbstractHttpServerConnection.assertOpen, org.apache.http.io.HttpMessageParser.parse, org.apache.http.impl.HttpConnectionMetricsImpl.incrementRequestCount
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.requestParser, org.apache.http.impl.AbstractHttpServerConnection.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void receiveRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 17
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.AbstractHttpServerConnection.assertOpen, org.apache.http.impl.entity.EntityDeserializer.deserialize, org.apache.http.HttpEntityEnclosingRequest.setEntity
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.entitydeserializer, org.apache.http.impl.AbstractHttpServerConnection.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doFlush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.AbstractHttpServerConnection.assertOpen, org.apache.http.impl.AbstractHttpServerConnection.doFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendResponseHeader(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "HTTP response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.AbstractHttpServerConnection.assertOpen, org.apache.http.io.HttpMessageWriter.write, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.responseWriter, org.apache.http.impl.AbstractHttpServerConnection.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.HttpResponse.getEntity, org.apache.http.impl.entity.EntitySerializer.serialize
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.entityserializer, org.apache.http.impl.AbstractHttpServerConnection.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isEof() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.io.EofSensor.isEof
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.eofSensor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStale() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.http.impl.AbstractHttpServerConnection.isOpen, org.apache.http.impl.AbstractHttpServerConnection.isEof, org.apache.http.io.SessionInputBuffer.isDataAvailable
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HttpConnectionMetrics getMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.AbstractHttpServerConnection.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
