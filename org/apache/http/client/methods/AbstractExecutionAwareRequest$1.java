package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/AbstractExecutionAwareRequest$1.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class AbstractExecutionAwareRequest$1 implements org.apache.http.concurrent.Cancellable {

    // ========== ПОЛЯ ==========
    final org.apache.http.conn.ClientConnectionRequest val$connRequest;
    final org.apache.http.client.methods.AbstractExecutionAwareRequest this$0;

    // ========== МЕТОДЫ ==========

    AbstractExecutionAwareRequest$1(org.apache.http.client.methods.AbstractExecutionAwareRequest arg0, org.apache.http.conn.ClientConnectionRequest arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest$1.this$0, org.apache.http.client.methods.AbstractExecutionAwareRequest$1.val$connRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.ClientConnectionRequest.abortRequest
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest$1.val$connRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
