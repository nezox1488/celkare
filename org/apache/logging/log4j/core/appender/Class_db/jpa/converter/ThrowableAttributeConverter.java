package org.apache.logging.log4j.core.appender.db.jpa.converter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/converter/ThrowableAttributeConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ThrowableAttributeConverter implements javax.persistence.AttributeConverter {

    // ========== ПОЛЯ ==========
    private static final int CAUSED_BY_STRING_LENGTH = 10;
    private static final java.lang.reflect.Field THROWABLE_CAUSE;
    private static final java.lang.reflect.Field THROWABLE_MESSAGE;

    // ========== МЕТОДЫ ==========

    public ThrowableAttributeConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String convertToDatabaseColumn(java.lang.Throwable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.convertThrowable, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void convertThrowable(java.lang.StringBuilder arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "	at ", "Caused by "
        // Вызовы методов: java.lang.Throwable.toString, java.lang.StringBuilder.append, java.lang.Throwable.getStackTrace, java.lang.Throwable.getCause, org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.convertThrowable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable convertToEntityAttribute(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "(\n|\n)"
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, java.lang.String.split, java.util.Arrays.asList, java.util.List.listIterator, org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.convertString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Throwable convertString(java.util.ListIterator arg0, boolean arg1) {
        // Байткод инструкций: 94
        // Строковые константы: ":", "Caused by "
        // Вызовы методов: java.util.ListIterator.next, java.lang.String.substring, java.lang.String.indexOf, java.lang.String.length, java.lang.String.trim и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Throwable getThrowable(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2, java.lang.StackTraceElement[] arg3) {
        // Байткод инструкций: 129
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.isAssignableFrom, org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.getThrowable, java.lang.reflect.Field.set, java.lang.Throwable.setStackTrace и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.THROWABLE_MESSAGE, org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.THROWABLE_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Throwable getThrowable(java.lang.Class arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.Class.getConstructors, java.lang.reflect.Constructor.getParameterTypes, java.lang.Class.isAssignableFrom, java.lang.reflect.Constructor.newInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Throwable getThrowable(java.lang.Class arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Class.getConstructors, java.lang.reflect.Constructor.getParameterTypes, java.lang.Class.isAssignableFrom, java.lang.reflect.Constructor.newInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Throwable getThrowable(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Throwable getThrowable(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Class.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToEntityAttribute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.convertToEntityAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToDatabaseColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ThrowableAttributeConverter.convertToDatabaseColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
