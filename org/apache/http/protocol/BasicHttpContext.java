package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/BasicHttpContext.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHttpContext implements org.apache.http.protocol.HttpContext {

    // ========== ПОЛЯ ==========
    private final org.apache.http.protocol.HttpContext parentContext;
    private final java.util.Map map;

    // ========== МЕТОДЫ ==========

    public BasicHttpContext() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.BasicHttpContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpContext(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.protocol.BasicHttpContext.map, org.apache.http.protocol.BasicHttpContext.parentContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Id"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.get, org.apache.http.protocol.HttpContext.getAttribute
        // Доступ к полям: org.apache.http.protocol.BasicHttpContext.map, org.apache.http.protocol.BasicHttpContext.parentContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "Id"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.put, java.util.Map.remove
        // Доступ к полям: org.apache.http.protocol.BasicHttpContext.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object removeAttribute(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Id"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.remove
        // Доступ к полям: org.apache.http.protocol.BasicHttpContext.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: org.apache.http.protocol.BasicHttpContext.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: org.apache.http.protocol.BasicHttpContext.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
