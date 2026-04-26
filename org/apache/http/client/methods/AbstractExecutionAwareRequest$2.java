package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/AbstractExecutionAwareRequest$2.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class AbstractExecutionAwareRequest$2 implements org.apache.http.concurrent.Cancellable {

    // ========== ПОЛЯ ==========
    final org.apache.http.conn.ConnectionReleaseTrigger val$releaseTrigger;
    final org.apache.http.client.methods.AbstractExecutionAwareRequest this$0;

    // ========== МЕТОДЫ ==========

    AbstractExecutionAwareRequest$2(org.apache.http.client.methods.AbstractExecutionAwareRequest arg0, org.apache.http.conn.ConnectionReleaseTrigger arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest$2.this$0, org.apache.http.client.methods.AbstractExecutionAwareRequest$2.val$releaseTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.conn.ConnectionReleaseTrigger.abortConnection
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest$2.val$releaseTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
