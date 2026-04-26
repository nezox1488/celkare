package com.sun.javafx.runtime.async;

// Декомпилировано с демаппингом из: com/sun/javafx/runtime/async/AbstractRemoteResource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AbstractRemoteResource extends com.sun.javafx.runtime.async.AbstractAsyncOperation {

    // ========== ПОЛЯ ==========
    protected final java.lang.String url;
    protected final java.lang.String method;
    protected final java.lang.String outboundContent;
    protected int fileSize;
    private java.util.Map headers;
    private java.util.Map responseHeaders;

    // ========== МЕТОДЫ ==========

    protected AbstractRemoteResource(java.lang.String arg0, com.sun.javafx.runtime.async.AsyncOperationListener arg1) {
        // Байткод инструкций: 6
        // Строковые константы: "GET"
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractRemoteResource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractRemoteResource(java.lang.String arg0, java.lang.String arg1, com.sun.javafx.runtime.async.AsyncOperationListener arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractRemoteResource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractRemoteResource(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, com.sun.javafx.runtime.async.AsyncOperationListener arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractAsyncOperation.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractRemoteResource.headers, com.sun.javafx.runtime.async.AbstractRemoteResource.responseHeaders, com.sun.javafx.runtime.async.AbstractRemoteResource.url, com.sun.javafx.runtime.async.AbstractRemoteResource.method, com.sun.javafx.runtime.async.AbstractRemoteResource.outboundContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object processStream(java.io.InputStream arg0) throws java.io.IOException;

    public java.lang.Object call() throws java.io.IOException {
        // Байткод инструкций: 150
        // Строковые константы: "http", "https", "" и еще 3
        // Вызовы методов: java.net.URL.<init>, java.net.URL.getProtocol, java.lang.String.equals, java.net.URL.openConnection, java.net.HttpURLConnection.setRequestMethod и другие...
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractRemoteResource.url, com.sun.javafx.runtime.async.AbstractRemoteResource.method, com.sun.javafx.runtime.async.AbstractRemoteResource.headers, com.sun.javafx.runtime.async.AbstractRemoteResource.outboundContent, com.sun.javafx.runtime.async.AbstractRemoteResource.fileSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setHeader(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractRemoteResource.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getResponseHeader(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Map.get, java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractRemoteResource.responseHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
