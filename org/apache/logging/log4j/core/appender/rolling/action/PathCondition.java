package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/PathCondition.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PathCondition {

    // ========== МЕТОДЫ ==========

    public abstract void beforeFileTreeWalk();

    public abstract boolean accept(java.nio.file.Path arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2);

}
