package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Throwables.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Throwables {

    // ========== ПОЛЯ ==========
    private static final java.lang.String JAVA_LANG_ACCESS_CLASSNAME = "sun.misc.JavaLangAccess";
    static final java.lang.String SHARED_SECRETS_CLASSNAME = "sun.misc.SharedSecrets";
    private static final java.lang.Object jla;
    private static final java.lang.reflect.Method getStackTraceElementMethod;
    private static final java.lang.reflect.Method getStackTraceDepthMethod;

    // ========== МЕТОДЫ ==========

    private Throwables() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void throwIfInstanceOf(java.lang.Throwable arg0, java.lang.Class arg1) throws java.lang.Throwable {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.Class.isInstance, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void propagateIfInstanceOf(java.lang.Throwable arg0, java.lang.Class arg1) throws java.lang.Throwable {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Throwables.throwIfInstanceOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void throwIfUnchecked(java.lang.Throwable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void propagateIfPossible(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Throwables.throwIfUnchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void propagateIfPossible(java.lang.Throwable arg0, java.lang.Class arg1) throws java.lang.Throwable {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Throwables.propagateIfInstanceOf, com.google.common.base.Throwables.propagateIfPossible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void propagateIfPossible(java.lang.Throwable arg0, java.lang.Class arg1, java.lang.Class arg2) throws java.lang.Throwable, java.lang.Throwable {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Throwables.propagateIfInstanceOf, com.google.common.base.Throwables.propagateIfPossible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.RuntimeException propagate(java.lang.Throwable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Throwables.throwIfUnchecked, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Throwable getRootCause(java.lang.Throwable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Throwable.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getCausalChain(java.lang.Throwable arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.ArrayList.<init>, java.util.List.add, java.lang.Throwable.getCause, java.util.Collections.unmodifiableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getStackTraceAsString(java.lang.Throwable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.StringWriter.<init>, java.io.PrintWriter.<init>, java.lang.Throwable.printStackTrace, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List lazyStackTrace(java.lang.Throwable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Throwables.lazyStackTraceIsLazy, com.google.common.base.Throwables.jlaStackTrace, java.lang.Throwable.getStackTrace, java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean lazyStackTraceIsLazy() {
        // Байткод инструкций: 16
        // Доступ к полям: com.google.common.base.Throwables.getStackTraceElementMethod, com.google.common.base.Throwables.getStackTraceDepthMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.util.List jlaStackTrace(java.lang.Throwable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Throwables$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object invokeAccessibleNonThrowingMethod(java.lang.reflect.Method arg0, java.lang.Object arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.RuntimeException.<init>, java.lang.reflect.InvocationTargetException.getCause, com.google.common.base.Throwables.propagate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object getJLA() {
        // Байткод инструкций: 27
        // Строковые константы: "sun.misc.SharedSecrets", "getJavaLangAccess"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Method getGetMethod() {
        // Байткод инструкций: 13
        // Строковые константы: "getStackTraceElement"
        // Вызовы методов: com.google.common.base.Throwables.getJlaMethod
        // Доступ к полям: java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Method getSizeMethod() {
        // Байткод инструкций: 9
        // Строковые константы: "getStackTraceDepth"
        // Вызовы методов: com.google.common.base.Throwables.getJlaMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Method getJlaMethod(java.lang.String arg0, java.lang.Class[] arg1) throws java.lang.ThreadDeath {
        // Байткод инструкций: 18
        // Строковые константы: "sun.misc.JavaLangAccess"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.Method access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Throwables.getStackTraceElementMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Throwables.jla
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$200(java.lang.reflect.Method arg0, java.lang.Object arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Throwables.invokeAccessibleNonThrowingMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.Method access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Throwables.getStackTraceDepthMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
