package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/NullBackoffStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NullBackoffStrategy implements org.apache.http.client.ConnectionBackoffStrategy {

    // ========== МЕТОДЫ ==========

    public NullBackoffStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean shouldBackoff(java.lang.Throwable arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean shouldBackoff(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
