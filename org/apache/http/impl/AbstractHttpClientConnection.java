package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/AbstractHttpClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttpClientConnection implements org.apache.http.HttpClientConnection {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.entity.EntitySerializer entityserializer;
    private final org.apache.http.impl.entity.EntityDeserializer entitydeserializer;
    private org.apache.http.io.SessionInputBuffer inbuffer;
    private org.apache.http.io.SessionOutputBuffer outbuffer;
    private org.apache.http.io.EofSensor eofSensor;
    private org.apache.http.io.HttpMessageParser responseParser;
    private org.apache.http.io.HttpMessageWriter requestWriter;
    private org.apache.http.impl.HttpConnectionMetricsImpl metrics;

    // ========== МЕТОДЫ ==========

    public AbstractHttpClientConnection() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.impl.AbstractHttpClientConnection.createEntitySerializer, org.apache.http.impl.AbstractHttpClientConnection.createEntityDeserializer
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.inbuffer, org.apache.http.impl.AbstractHttpClientConnection.outbuffer, org.apache.http.impl.AbstractHttpClientConnection.eofSensor, org.apache.http.impl.AbstractHttpClientConnection.responseParser, org.apache.http.impl.AbstractHttpClientConnection.requestWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void assertOpen() throws java.lang.IllegalStateException;

    protected org.apache.http.impl.entity.EntityDeserializer createEntityDeserializer() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.entity.LaxContentLengthStrategy.<init>, org.apache.http.impl.entity.EntityDeserializer.<init>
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

    protected org.apache.http.HttpResponseFactory createHttpResponseFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.http.impl.DefaultHttpResponseFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.HttpMessageParser createResponseParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.HttpResponseFactory arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpResponseParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.HttpMessageWriter createRequestWriter(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.params.HttpParams arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.HttpRequestWriter.<init>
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
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.AbstractHttpClientConnection.createHttpResponseFactory, org.apache.http.impl.AbstractHttpClientConnection.createResponseParser, org.apache.http.impl.AbstractHttpClientConnection.createRequestWriter, org.apache.http.io.SessionInputBuffer.getMetrics
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.inbuffer, org.apache.http.impl.AbstractHttpClientConnection.outbuffer, org.apache.http.impl.AbstractHttpClientConnection.eofSensor, org.apache.http.impl.AbstractHttpClientConnection.responseParser, org.apache.http.impl.AbstractHttpClientConnection.requestWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isResponseAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.AbstractHttpClientConnection.assertOpen, org.apache.http.io.SessionInputBuffer.isDataAvailable
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendRequestHeader(org.apache.http.HttpRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.AbstractHttpClientConnection.assertOpen, org.apache.http.io.HttpMessageWriter.write, org.apache.http.impl.HttpConnectionMetricsImpl.incrementRequestCount
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.requestWriter, org.apache.http.impl.AbstractHttpClientConnection.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.AbstractHttpClientConnection.assertOpen, org.apache.http.HttpEntityEnclosingRequest.getEntity, org.apache.http.impl.entity.EntitySerializer.serialize
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.entityserializer, org.apache.http.impl.AbstractHttpClientConnection.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doFlush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.AbstractHttpClientConnection.assertOpen, org.apache.http.impl.AbstractHttpClientConnection.doFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse receiveResponseHeader() throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.impl.AbstractHttpClientConnection.assertOpen, org.apache.http.io.HttpMessageParser.parse, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode, org.apache.http.impl.HttpConnectionMetricsImpl.incrementResponseCount
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.responseParser, org.apache.http.impl.AbstractHttpClientConnection.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void receiveResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 17
        // Строковые константы: "HTTP response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.AbstractHttpClientConnection.assertOpen, org.apache.http.impl.entity.EntityDeserializer.deserialize, org.apache.http.HttpResponse.setEntity
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.entitydeserializer, org.apache.http.impl.AbstractHttpClientConnection.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isEof() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.io.EofSensor.isEof
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.eofSensor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStale() {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.http.impl.AbstractHttpClientConnection.isOpen, org.apache.http.impl.AbstractHttpClientConnection.isEof, org.apache.http.io.SessionInputBuffer.isDataAvailable
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HttpConnectionMetrics getMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.AbstractHttpClientConnection.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
