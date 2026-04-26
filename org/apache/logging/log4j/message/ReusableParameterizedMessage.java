package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ReusableParameterizedMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReusableParameterizedMessage implements org.apache.logging.log4j.message.ReusableMessage {

    // ========== ПОЛЯ ==========
    private static final int MIN_BUILDER_SIZE = 512;
    private static final int MAX_PARMS = 10;
    private static final long serialVersionUID = 7800075879295123856;
    private transient java.lang.ThreadLocal buffer;
    private java.lang.String messagePattern;
    private int argCount;
    private int usedCount;
    private final int[] indices;
    private transient java.lang.Object[] varargs;
    private transient java.lang.Object[] params;
    private transient java.lang.Throwable throwable;
    transient boolean reserved;

    // ========== МЕТОДЫ ==========

    public ReusableParameterizedMessage() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.indices, org.apache.logging.log4j.message.ReusableParameterizedMessage.params, org.apache.logging.log4j.message.ReusableParameterizedMessage.reserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object[] getTrimmedParams() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.varargs, org.apache.logging.log4j.message.ReusableParameterizedMessage.params, org.apache.logging.log4j.message.ReusableParameterizedMessage.argCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] getParams() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.varargs, org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] swapParameters(java.lang.Object[] arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.varargs, org.apache.logging.log4j.message.ReusableParameterizedMessage.params, org.apache.logging.log4j.message.ReusableParameterizedMessage.argCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getParameterCount() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.argCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.message.Message memento() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.getTrimmedParams, org.apache.logging.log4j.message.ParameterizedMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.messagePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void init(java.lang.String arg0, int arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.count, org.apache.logging.log4j.message.ReusableParameterizedMessage.initThrowable, java.lang.Math.min
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.varargs, org.apache.logging.log4j.message.ReusableParameterizedMessage.messagePattern, org.apache.logging.log4j.message.ReusableParameterizedMessage.argCount, org.apache.logging.log4j.message.ReusableParameterizedMessage.indices, org.apache.logging.log4j.message.ReusableParameterizedMessage.usedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int count(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.countArgumentPlaceholders2, org.apache.logging.log4j.message.ParameterFormatter.countArgumentPlaceholders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void initThrowable(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.varargs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 53
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init и другие...
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage set(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.init и другие...
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.messagePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.getTrimmedParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.getBuffer, org.apache.logging.log4j.message.ReusableParameterizedMessage.formatTo, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder getBuffer() {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.ThreadLocal.<init>, java.lang.ThreadLocal.get, java.lang.String.length, java.lang.Math.min, java.lang.StringBuilder.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.buffer, org.apache.logging.log4j.message.ReusableParameterizedMessage.messagePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.message.ReusableParameterizedMessage.getParams, org.apache.logging.log4j.message.ParameterFormatter.formatMessage, org.apache.logging.log4j.message.ParameterFormatter.formatMessage2
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.indices, org.apache.logging.log4j.message.ReusableParameterizedMessage.messagePattern, org.apache.logging.log4j.message.ReusableParameterizedMessage.argCount, org.apache.logging.log4j.message.ReusableParameterizedMessage.usedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.logging.log4j.message.ReusableParameterizedMessage reserve() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.message.ReusableParameterizedMessage.reserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "ReusableParameterizedMessage[m...", ", stringArgs=", ", throwable="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.message.ReusableParameterizedMessage.getFormat, org.apache.logging.log4j.message.ReusableParameterizedMessage.getParameters, java.util.Arrays.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
