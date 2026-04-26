package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/Severity.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final enum Severity extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.net.Severity EMERG;
    public static final org.apache.logging.log4j.core.net.Severity ALERT;
    public static final org.apache.logging.log4j.core.net.Severity CRITICAL;
    public static final org.apache.logging.log4j.core.net.Severity ERROR;
    public static final org.apache.logging.log4j.core.net.Severity WARNING;
    public static final org.apache.logging.log4j.core.net.Severity NOTICE;
    public static final org.apache.logging.log4j.core.net.Severity INFO;
    public static final org.apache.logging.log4j.core.net.Severity DEBUG;
    private final int code;
    private static final org.apache.logging.log4j.core.net.Severity[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.net.Severity[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.net.Severity;.clone
        // Доступ к полям: org.apache.logging.log4j.core.net.Severity.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.Severity valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Severity(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.Severity.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.Severity.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEqual(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.net.Severity.name, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.net.Severity getSeverity(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.Level.getStandardLevel, org.apache.logging.log4j.spi.StandardLevel.ordinal
        // Доступ к полям: org.apache.logging.log4j.core.net.Severity$1.$SwitchMap$org$apache$logging$log4j$spi$StandardLevel, org.apache.logging.log4j.core.net.Severity.DEBUG, org.apache.logging.log4j.core.net.Severity.INFO, org.apache.logging.log4j.core.net.Severity.WARNING, org.apache.logging.log4j.core.net.Severity.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
