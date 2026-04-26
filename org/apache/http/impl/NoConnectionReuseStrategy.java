package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/NoConnectionReuseStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NoConnectionReuseStrategy implements org.apache.http.ConnectionReuseStrategy {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.NoConnectionReuseStrategy INSTANCE;

    // ========== МЕТОДЫ ==========

    public NoConnectionReuseStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean keepAlive(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
