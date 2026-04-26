package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/CloseableHttpResponseProxy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class CloseableHttpResponseProxy implements java.lang.reflect.InvocationHandler {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpResponse original;

    // ========== МЕТОДЫ ==========

    CloseableHttpResponseProxy(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.client.CloseableHttpResponseProxy.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.HttpResponse.getEntity, org.apache.http.util.EntityUtils.consume
        // Доступ к полям: org.apache.http.impl.client.CloseableHttpResponseProxy.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object invoke(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable {
        // Байткод инструкций: 31
        // Строковые константы: "close"
        // Вызовы методов: java.lang.reflect.Method.getName, java.lang.String.equals, org.apache.http.impl.client.CloseableHttpResponseProxy.close, java.lang.reflect.Method.invoke, java.lang.reflect.InvocationTargetException.getCause
        // Доступ к полям: org.apache.http.impl.client.CloseableHttpResponseProxy.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.CloseableHttpResponse newProxy(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Class.getClassLoader, org.apache.http.impl.client.CloseableHttpResponseProxy.<init>, java.lang.reflect.Proxy.newProxyInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
