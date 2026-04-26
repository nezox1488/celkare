package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ReusableObjectMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReusableObjectMessage implements org.apache.logging.log4j.message.ReusableMessage {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 6922476812535519960;
    private transient java.lang.Object obj;
    private transient java.lang.String objectString;

    // ========== МЕТОДЫ ==========

    public ReusableObjectMessage() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.message.ReusableObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.message.ReusableObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 137
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.util.StringBuilderFormattable.formatTo, java.lang.Integer.intValue, java.lang.Long.longValue, java.lang.Double.doubleValue и другие...
        // Доступ к полям: org.apache.logging.log4j.message.ReusableObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ReusableObjectMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getParameter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ReusableObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.logging.log4j.message.ReusableObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ReusableObjectMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.logging.log4j.message.ReusableObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] swapParameters(java.lang.Object[] arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getParameterCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.message.Message memento() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.ObjectMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ReusableObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
