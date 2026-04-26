package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/Priority.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Priority {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.net.Facility facility;
    private final org.apache.logging.log4j.core.net.Severity severity;

    // ========== МЕТОДЫ ==========

    public Priority(org.apache.logging.log4j.core.net.Facility arg0, org.apache.logging.log4j.core.net.Severity arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.Priority.facility, org.apache.logging.log4j.core.net.Priority.severity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getPriority(org.apache.logging.log4j.core.net.Facility arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.net.Severity.getSeverity, org.apache.logging.log4j.core.net.Priority.toPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int toPriority(org.apache.logging.log4j.core.net.Facility arg0, org.apache.logging.log4j.core.net.Severity arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.net.Facility.getCode, org.apache.logging.log4j.core.net.Severity.getCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.net.Facility getFacility() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.Priority.facility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.Severity getSeverity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.Priority.severity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getValue() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.net.Priority.toPriority
        // Доступ к полям: org.apache.logging.log4j.core.net.Priority.facility, org.apache.logging.log4j.core.net.Priority.severity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.net.Priority.getValue, java.lang.Integer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
