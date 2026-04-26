package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ObjectMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ObjectMessage implements org.apache.logging.log4j.message.Message, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -5903272448334166185;
    private transient java.lang.Object obj;
    private transient java.lang.String objectString;

    // ========== МЕТОДЫ ==========

    public ObjectMessage(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "null"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.objectString, org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.util.StringBuilders.appendValue
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.objectString, org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ObjectMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getParameter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.message.ObjectMessage.equalObjectsOrStrings
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean equalObjectsOrStrings(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.equals, java.lang.String.valueOf, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ObjectMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.logging.log4j.message.ObjectMessage.obj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
