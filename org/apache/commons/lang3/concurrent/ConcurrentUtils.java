package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/ConcurrentUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ConcurrentUtils {

    // ========== МЕТОДЫ ==========

    private ConcurrentUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.lang3.concurrent.ConcurrentException extractCause(java.util.concurrent.ExecutionException arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.ExecutionException.getCause, org.apache.commons.lang3.concurrent.ConcurrentUtils.throwCause, java.util.concurrent.ExecutionException.getMessage, org.apache.commons.lang3.concurrent.ConcurrentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.concurrent.ConcurrentRuntimeException extractCauseUnchecked(java.util.concurrent.ExecutionException arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.ExecutionException.getCause, org.apache.commons.lang3.concurrent.ConcurrentUtils.throwCause, java.util.concurrent.ExecutionException.getMessage, org.apache.commons.lang3.concurrent.ConcurrentRuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void handleCause(java.util.concurrent.ExecutionException arg0) throws org.apache.commons.lang3.concurrent.ConcurrentException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.ConcurrentUtils.extractCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void handleCauseUnchecked(java.util.concurrent.ExecutionException arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.ConcurrentUtils.extractCauseUnchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Throwable checkedException(java.lang.Throwable arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Not a checked exception: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.lang3.Validate.isTrue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void throwCause(java.util.concurrent.ExecutionException arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.ExecutionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object initialize(org.apache.commons.lang3.concurrent.ConcurrentInitializer arg0) throws org.apache.commons.lang3.concurrent.ConcurrentException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.ConcurrentInitializer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object initializeUnchecked(org.apache.commons.lang3.concurrent.ConcurrentInitializer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.concurrent.ConcurrentUtils.initialize, org.apache.commons.lang3.concurrent.ConcurrentException.getCause, org.apache.commons.lang3.concurrent.ConcurrentRuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object putIfAbsent(java.util.concurrent.ConcurrentMap arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.concurrent.ConcurrentMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object createIfAbsent(java.util.concurrent.ConcurrentMap arg0, java.lang.Object arg1, org.apache.commons.lang3.concurrent.ConcurrentInitializer arg2) throws org.apache.commons.lang3.concurrent.ConcurrentException {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, org.apache.commons.lang3.concurrent.ConcurrentInitializer.get, org.apache.commons.lang3.concurrent.ConcurrentUtils.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object createIfAbsentUnchecked(java.util.concurrent.ConcurrentMap arg0, java.lang.Object arg1, org.apache.commons.lang3.concurrent.ConcurrentInitializer arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.concurrent.ConcurrentUtils.createIfAbsent, org.apache.commons.lang3.concurrent.ConcurrentException.getCause, org.apache.commons.lang3.concurrent.ConcurrentRuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.Future constantFuture(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.concurrent.ConcurrentUtils$ConstantFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
