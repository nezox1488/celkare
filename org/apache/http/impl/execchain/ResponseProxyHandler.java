package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/ResponseProxyHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ResponseProxyHandler implements java.lang.reflect.InvocationHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method CLOSE_METHOD;
    private final org.apache.http.HttpResponse original;
    private final org.apache.http.impl.execchain.ConnectionHolder connHolder;

    // ========== МЕТОДЫ ==========

    ResponseProxyHandler(org.apache.http.HttpResponse arg0, org.apache.http.impl.execchain.ConnectionHolder arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.HttpResponse.getEntity, org.apache.http.HttpEntity.isStreaming, org.apache.http.impl.execchain.ResponseEntityWrapper.<init>, org.apache.http.HttpResponse.setEntity
        // Доступ к полям: org.apache.http.impl.execchain.ResponseProxyHandler.original, org.apache.http.impl.execchain.ResponseProxyHandler.connHolder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.execchain.ConnectionHolder.abortConnection
        // Доступ к полям: org.apache.http.impl.execchain.ResponseProxyHandler.connHolder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object invoke(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.reflect.Method.equals, org.apache.http.impl.execchain.ResponseProxyHandler.close, java.lang.reflect.Method.invoke, java.lang.reflect.InvocationTargetException.getCause
        // Доступ к полям: org.apache.http.impl.execchain.ResponseProxyHandler.CLOSE_METHOD, org.apache.http.impl.execchain.ResponseProxyHandler.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
