package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/Scheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class Scheme {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final org.apache.http.conn.scheme.SchemeSocketFactory socketFactory;
    private final int defaultPort;
    private final boolean layered;
    private java.lang.String stringRep;

    // ========== МЕТОДЫ ==========

    public Scheme(java.lang.String arg0, int arg1, org.apache.http.conn.scheme.SchemeSocketFactory arg2) {
        // Байткод инструкций: 64
        // Строковые константы: "Scheme name", "Port is invalid", "Socket factory"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.check, java.lang.String.toLowerCase, org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor2.<init> и другие...
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.http.conn.scheme.Scheme.name, org.apache.http.conn.scheme.Scheme.defaultPort, org.apache.http.conn.scheme.Scheme.layered, org.apache.http.conn.scheme.Scheme.socketFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Scheme(java.lang.String arg0, org.apache.http.conn.scheme.SocketFactory arg1, int arg2) {
        // Байткод инструкций: 56
        // Строковые константы: "Scheme name", "Socket factory", "Port is invalid"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.check, java.lang.String.toLowerCase, org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor.<init> и другие...
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.http.conn.scheme.Scheme.name, org.apache.http.conn.scheme.Scheme.socketFactory, org.apache.http.conn.scheme.Scheme.layered, org.apache.http.conn.scheme.Scheme.defaultPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getDefaultPort() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.defaultPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final org.apache.http.conn.scheme.SocketFactory getSocketFactory() {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.getFactory, org.apache.http.conn.scheme.LayeredSocketFactoryAdaptor.<init>, org.apache.http.conn.scheme.SocketFactoryAdaptor.<init>
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.socketFactory, org.apache.http.conn.scheme.Scheme.layered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.conn.scheme.SchemeSocketFactory getSchemeSocketFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.socketFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isLayered() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.layered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int resolvePort(int arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.defaultPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.stringRep, org.apache.http.conn.scheme.Scheme.name, org.apache.http.conn.scheme.Scheme.defaultPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.name, org.apache.http.conn.scheme.Scheme.defaultPort, org.apache.http.conn.scheme.Scheme.layered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.conn.scheme.Scheme.defaultPort, org.apache.http.conn.scheme.Scheme.name, org.apache.http.conn.scheme.Scheme.layered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
