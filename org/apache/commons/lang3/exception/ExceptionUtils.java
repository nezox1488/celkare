package org.apache.commons.lang3.exception;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/exception/ExceptionUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ExceptionUtils {

    // ========== ПОЛЯ ==========
    static final java.lang.String WRAPPED_MARKER = " [wrapped] ";
    private static final java.lang.String[] CAUSE_METHOD_NAMES;

    // ========== МЕТОДЫ ==========

    public ExceptionUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String[] getDefaultCauseMethodNames() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.ArrayUtils.clone
        // Доступ к полям: org.apache.commons.lang3.exception.ExceptionUtils.CAUSE_METHOD_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Throwable getCause(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Throwable getCause(java.lang.Throwable arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Throwable.getCause, org.apache.commons.lang3.exception.ExceptionUtils.getCauseUsingMethodName
        // Доступ к полям: org.apache.commons.lang3.exception.ExceptionUtils.CAUSE_METHOD_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Throwable getRootCause(java.lang.Throwable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getThrowableList, java.util.List.size, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Throwable getCauseUsingMethodName(java.lang.Throwable arg0, java.lang.String arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getMethod, java.lang.reflect.Method.getReturnType, java.lang.Class.isAssignableFrom, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getThrowableCount(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getThrowableList, java.util.List.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Throwable[] getThrowables(java.lang.Throwable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getThrowableList, java.util.List.size, java.util.List.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getThrowableList(java.lang.Throwable arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.contains, java.util.List.add, org.apache.commons.lang3.exception.ExceptionUtils.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int indexOfThrowable(java.lang.Throwable arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOfThrowable(java.lang.Throwable arg0, java.lang.Class arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOfType(java.lang.Throwable arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOfType(java.lang.Throwable arg0, java.lang.Class arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOf(java.lang.Throwable arg0, java.lang.Class arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 69
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getThrowables, java.lang.Object.getClass, java.lang.Class.isAssignableFrom, java.lang.Object.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void printRootCauseStackTrace(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.printRootCauseStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void printRootCauseStackTrace(java.lang.Throwable arg0, java.io.PrintStream arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "The PrintStream must not be nu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.exception.ExceptionUtils.getRootCauseStackTrace, java.io.PrintStream.println, java.io.PrintStream.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void printRootCauseStackTrace(java.lang.Throwable arg0, java.io.PrintWriter arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "The PrintWriter must not be nu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.exception.ExceptionUtils.getRootCauseStackTrace, java.io.PrintWriter.println, java.io.PrintWriter.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String[] getRootCauseStackTrace(java.lang.Throwable arg0) {
        // Байткод инструкций: 97
        // Строковые константы: " [wrapped] "
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getThrowables, java.util.ArrayList.<init>, org.apache.commons.lang3.exception.ExceptionUtils.getStackFrameList, org.apache.commons.lang3.exception.ExceptionUtils.removeCommonFrames, java.lang.Throwable.toString и другие...
        // Доступ к полям: org.apache.commons.lang3.ArrayUtils.EMPTY_STRING_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void removeCommonFrames(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "The List must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.List.size, java.util.List.get, java.lang.String.equals, java.util.List.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getStackTrace(java.lang.Throwable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.StringWriter.<init>, java.io.PrintWriter.<init>, java.lang.Throwable.printStackTrace, java.io.StringWriter.getBuffer, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getStackFrames(java.lang.Throwable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace, org.apache.commons.lang3.exception.ExceptionUtils.getStackFrames
        // Доступ к полям: org.apache.commons.lang3.ArrayUtils.EMPTY_STRING_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] getStackFrames(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.StringTokenizer.<init>, java.util.ArrayList.<init>, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken, java.util.List.add
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List getStackFrameList(java.lang.Throwable arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "at"
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace, java.util.StringTokenizer.<init>, java.util.ArrayList.<init>, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken и другие...
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getMessage(java.lang.Throwable arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "", ": "
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.getShortClassName, java.lang.Throwable.getMessage, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.StringUtils.defaultString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getRootCauseMessage(java.lang.Throwable arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.getRootCause, org.apache.commons.lang3.exception.ExceptionUtils.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object rethrow(java.lang.Throwable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.exception.ExceptionUtils.typeErasure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object typeErasure(java.lang.Throwable arg0) throws java.lang.Throwable {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object wrapAndThrow(java.lang.Throwable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.reflect.UndeclaredThrowableException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasCause(java.lang.Throwable arg0, java.lang.Class arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Throwable.getCause, java.lang.Class.isInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
