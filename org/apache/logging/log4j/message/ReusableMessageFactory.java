package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ReusableMessageFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ReusableMessageFactory implements org.apache.logging.log4j.message.MessageFactory2, java.io.Serializable {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.message.ReusableMessageFactory INSTANCE;
    private static final long serialVersionUID = -8970940216592525651;
    private static java.lang.ThreadLocal threadLocalParameterized;
    private static java.lang.ThreadLocal threadLocalSimpleMessage;
    private static java.lang.ThreadLocal threadLocalObjectMessage;

    // ========== МЕТОДЫ ==========

    public ReusableMessageFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.logging.log4j.message.ReusableParameterizedMessage getParameterized() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.message.ReusableParameterizedMessage.<init>, java.lang.ThreadLocal.set, org.apache.logging.log4j.message.ReusableParameterizedMessage.reserve
        // Доступ к полям: org.apache.logging.log4j.message.ReusableMessageFactory.threadLocalParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.reserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.message.ReusableSimpleMessage getSimple() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.message.ReusableSimpleMessage.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.message.ReusableMessageFactory.threadLocalSimpleMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.message.ReusableObjectMessage getObject() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.message.ReusableObjectMessage.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.message.ReusableMessageFactory.threadLocalObjectMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void release(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.reserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.CharSequence arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getSimple, org.apache.logging.log4j.message.ReusableSimpleMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getParameterized, org.apache.logging.log4j.message.ReusableParameterizedMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getSimple, org.apache.logging.log4j.message.ReusableSimpleMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message newMessage(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessageFactory.getObject, org.apache.logging.log4j.message.ReusableObjectMessage.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
