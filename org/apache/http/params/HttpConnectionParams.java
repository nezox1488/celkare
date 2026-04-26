package org.apache.http.params;

// Декомпилировано с демаппингом из: org/apache/http/params/HttpConnectionParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class HttpConnectionParams implements org.apache.http.params.CoreConnectionPNames {

    // ========== МЕТОДЫ ==========

    private HttpConnectionParams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getSoTimeout(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.socket.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void setSoTimeout(org.apache.http.params.HttpParams arg0, int arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.socket.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean getSoReuseaddr(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.socket.reuseaddr"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setSoReuseaddr(org.apache.http.params.HttpParams arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.socket.reuseaddr"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean getTcpNoDelay(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.tcp.nodelay"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setTcpNoDelay(org.apache.http.params.HttpParams arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.tcp.nodelay"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getSocketBufferSize(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.socket.buffer-size"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void setSocketBufferSize(org.apache.http.params.HttpParams arg0, int arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.socket.buffer-size"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getLinger(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.socket.linger"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void setLinger(org.apache.http.params.HttpParams arg0, int arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.socket.linger"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getConnectionTimeout(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.connection.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void setConnectionTimeout(org.apache.http.params.HttpParams arg0, int arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.connection.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isStaleCheckingEnabled(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.connection.stalecheck"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setStaleCheckingEnabled(org.apache.http.params.HttpParams arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.connection.stalecheck"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean getSoKeepalive(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.socket.keepalive"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setSoKeepalive(org.apache.http.params.HttpParams arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.socket.keepalive"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
