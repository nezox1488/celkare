package org.apache.http.conn.params;

// Декомпилировано с демаппингом из: org/apache/http/conn/params/ConnManagerParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ConnManagerParams implements org.apache.http.conn.params.ConnManagerPNames {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_MAX_TOTAL_CONNECTIONS = 20;
    private static final org.apache.http.conn.params.ConnPerRoute DEFAULT_CONN_PER_ROUTE;

    // ========== МЕТОДЫ ==========

    public ConnManagerParams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long getTimeout(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.conn-manager.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getLongParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void setTimeout(org.apache.http.params.HttpParams arg0, long arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.conn-manager.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setLongParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setMaxConnectionsPerRoute(org.apache.http.params.HttpParams arg0, org.apache.http.conn.params.ConnPerRoute arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.conn-manager.max-per-rout..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.conn.params.ConnPerRoute getMaxConnectionsPerRoute(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP parameters", "http.conn-manager.max-per-rout..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // Доступ к полям: org.apache.http.conn.params.ConnManagerParams.DEFAULT_CONN_PER_ROUTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMaxTotalConnections(org.apache.http.params.HttpParams arg0, int arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.conn-manager.max-total"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getMaxTotalConnections(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.conn-manager.max-total"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
