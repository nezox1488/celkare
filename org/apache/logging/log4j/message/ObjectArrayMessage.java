package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ObjectArrayMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ObjectArrayMessage implements org.apache.logging.log4j.message.Message {

    // ========== ПОЛЯ ==========
    private static final java.lang.Object[] EMPTY_OBJECT_ARRAY;
    private static final long serialVersionUID = -5903272448334166185;
    private transient java.lang.Object[] array;
    private transient java.lang.String arrayString;

    // ========== МЕТОДЫ ==========

    public ObjectArrayMessage(java.lang.Object[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ObjectArrayMessage.EMPTY_OBJECT_ARRAY, org.apache.logging.log4j.message.ObjectArrayMessage.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean equalObjectsOrStrings(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Arrays.equals, java.util.Arrays.toString, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.message.ObjectArrayMessage.equalObjectsOrStrings
        // Доступ к полям: org.apache.logging.log4j.message.ObjectArrayMessage.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ObjectArrayMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.toString
        // Доступ к полям: org.apache.logging.log4j.message.ObjectArrayMessage.arrayString, org.apache.logging.log4j.message.ObjectArrayMessage.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ObjectArrayMessage.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.ObjectArrayMessage.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject
        // Доступ к полям: org.apache.logging.log4j.message.ObjectArrayMessage.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ObjectArrayMessage.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: org.apache.logging.log4j.message.ObjectArrayMessage.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
