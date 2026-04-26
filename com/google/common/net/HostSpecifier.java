package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/HostSpecifier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class HostSpecifier {

    // ========== ПОЛЯ ==========
    private final java.lang.String canonicalForm;

    // ========== МЕТОДЫ ==========

    private HostSpecifier(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.net.HostSpecifier.canonicalForm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.net.HostSpecifier fromValid(java.lang.String arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "Domain name does not have a re..."
        // Вызовы методов: com.google.common.net.HostAndPort.fromString, com.google.common.net.HostAndPort.hasPort, com.google.common.base.Preconditions.checkArgument, com.google.common.net.HostAndPort.getHost, com.google.common.net.InetAddresses.forString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.net.HostSpecifier from(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 26
        // Строковые константы: "Invalid host specifier: "
        // Вызовы методов: com.google.common.net.HostSpecifier.fromValid, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.text.ParseException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValid(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.net.HostSpecifier.fromValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.google.common.net.HostSpecifier.canonicalForm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.google.common.net.HostSpecifier.canonicalForm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.HostSpecifier.canonicalForm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
