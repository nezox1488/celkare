package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDatePrinter$Rule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface FastDatePrinter$Rule {

    // ========== МЕТОДЫ ==========

    public abstract int estimateLength();

    public abstract void appendTo(java.lang.Appendable arg0, java.util.Calendar arg1) throws java.io.IOException;

}
