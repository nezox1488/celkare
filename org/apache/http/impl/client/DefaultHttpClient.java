package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpClient extends org.apache.http.impl.client.AbstractHttpClient {

    // ========== МЕТОДЫ ==========

    public DefaultHttpClient(org.apache.http.conn.ClientConnectionManager arg0, org.apache.http.params.HttpParams arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpClient(org.apache.http.conn.ClientConnectionManager arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpClient(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpClient() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.params.HttpParams createHttpParams() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.params.SyncBasicHttpParams.<init>, org.apache.http.impl.client.DefaultHttpClient.setDefaultHttpParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setDefaultHttpParams(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.params.HttpProtocolParams.setVersion, java.nio.charset.Charset.name, org.apache.http.params.HttpProtocolParams.setContentCharset, org.apache.http.params.HttpConnectionParams.setTcpNoDelay, org.apache.http.params.HttpConnectionParams.setSocketBufferSize
        // Доступ к полям: org.apache.http.HttpVersion.HTTP_1_1, org.apache.http.protocol.HTTP.DEF_CONTENT_CHARSET, org.apache.http.impl.client.HttpClientBuilder.DEFAULT_USER_AGENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.protocol.BasicHttpProcessor createHttpProcessor() {
        // Байткод инструкций: 61
        // Вызовы методов: org.apache.http.protocol.BasicHttpProcessor.<init>, org.apache.http.client.protocol.RequestDefaultHeaders.<init>, org.apache.http.protocol.BasicHttpProcessor.addInterceptor, org.apache.http.protocol.RequestContent.<init>, org.apache.http.protocol.RequestTargetHost.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
