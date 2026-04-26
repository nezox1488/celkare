package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/FuturesGetChecked.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class FuturesGetChecked {

    // ========== ПОЛЯ ==========
    private static final com.google.common.collect.Ordering WITH_STRING_PARAM_FIRST;

    // ========== МЕТОДЫ ==========

    static java.lang.Object getChecked(java.util.concurrent.Future arg0, java.lang.Class arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.FuturesGetChecked.bestGetCheckedTypeValidator, com.google.common.util.concurrent.FuturesGetChecked.getChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object getChecked(com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidator arg0, java.util.concurrent.Future arg1, java.lang.Class arg2) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidator.validateClass, java.util.concurrent.Future.get, java.lang.Thread.currentThread, java.lang.Thread.interrupt, com.google.common.util.concurrent.FuturesGetChecked.newWithCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object getChecked(java.util.concurrent.Future arg0, java.lang.Class arg1, long arg2, java.util.concurrent.TimeUnit arg3) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.util.concurrent.FuturesGetChecked.bestGetCheckedTypeValidator, com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidator.validateClass, java.util.concurrent.Future.get, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidator bestGetCheckedTypeValidator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidatorHolder.BEST_VALIDATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidator weakSetValidator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidator classValueValidator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.FuturesGetChecked$GetCheckedTypeValidatorHolder$ClassValueValidator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void wrapAndThrowExceptionOrError(java.lang.Throwable arg0, java.lang.Class arg1) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.ExecutionError.<init>, com.google.common.util.concurrent.UncheckedExecutionException.<init>, com.google.common.util.concurrent.FuturesGetChecked.newWithCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean hasConstructorUsableByGetChecked(java.lang.Class arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Exception.<init>, com.google.common.util.concurrent.FuturesGetChecked.newWithCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Exception newWithCause(java.lang.Class arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "No appropriate constructor for...", " in response to chained except..."
        // Вызовы методов: java.lang.Class.getConstructors, java.util.Arrays.asList, com.google.common.util.concurrent.FuturesGetChecked.preferringStrings, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List preferringStrings(java.util.List arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.sortedCopy
        // Доступ к полям: com.google.common.util.concurrent.FuturesGetChecked.WITH_STRING_PARAM_FIRST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object newFromConstructor(java.lang.reflect.Constructor arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.reflect.Constructor.getParameterTypes, java.lang.Object.equals, java.lang.Throwable.toString, java.lang.reflect.Constructor.newInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isCheckedException(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void checkExceptionClassValidity(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Futures.getChecked exception t...", "Futures.getChecked exception t..."
        // Вызовы методов: com.google.common.util.concurrent.FuturesGetChecked.isCheckedException, com.google.common.base.Preconditions.checkArgument, com.google.common.util.concurrent.FuturesGetChecked.hasConstructorUsableByGetChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private FuturesGetChecked() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
