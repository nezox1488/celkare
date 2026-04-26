package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/FastDatePrinter$Rule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract interface FastDatePrinter$Rule {

    // ========== МЕТОДЫ ==========

    public abstract int estimateLength();

    public abstract void appendTo(java.lang.Appendable arg0, java.util.Calendar arg1) throws java.io.IOException;

}
