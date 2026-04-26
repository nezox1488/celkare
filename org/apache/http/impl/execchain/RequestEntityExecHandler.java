package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/RequestEntityExecHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class RequestEntityExecHandler implements java.lang.reflect.InvocationHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method WRITE_TO_METHOD;
    private final org.apache.http.HttpEntity original;
    private boolean consumed;

    // ========== МЕТОДЫ ==========

    RequestEntityExecHandler(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.execchain.RequestEntityExecHandler.consumed, org.apache.http.impl.execchain.RequestEntityExecHandler.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpEntity getOriginal() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.execchain.RequestEntityExecHandler.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isConsumed() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.execchain.RequestEntityExecHandler.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object invoke(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.reflect.Method.equals, java.lang.reflect.Method.invoke, java.lang.reflect.InvocationTargetException.getCause
        // Доступ к полям: org.apache.http.impl.execchain.RequestEntityExecHandler.WRITE_TO_METHOD, org.apache.http.impl.execchain.RequestEntityExecHandler.consumed, org.apache.http.impl.execchain.RequestEntityExecHandler.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
