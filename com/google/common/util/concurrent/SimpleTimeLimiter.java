package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/SimpleTimeLimiter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class SimpleTimeLimiter implements com.google.common.util.concurrent.TimeLimiter {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ExecutorService executor;

    // ========== МЕТОДЫ ==========

    public SimpleTimeLimiter(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.SimpleTimeLimiter.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleTimeLimiter() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.Executors.newCachedThreadPool, com.google.common.util.concurrent.SimpleTimeLimiter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object newProxy(java.lang.Object arg0, java.lang.Class arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 41
        // Строковые константы: "bad timeout: %s", "interfaceType must be an inter..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.lang.Class.isInterface, com.google.common.util.concurrent.SimpleTimeLimiter.findInterruptibleMethods, com.google.common.util.concurrent.SimpleTimeLimiter$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object callWithTimeout(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2, boolean arg3) throws java.lang.Exception {
        // Байткод инструкций: 65
        // Строковые константы: "timeout must be positive: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.util.concurrent.ExecutorService.submit, java.util.concurrent.Future.get, java.util.concurrent.Future.cancel и другие...
        // Доступ к полям: com.google.common.util.concurrent.SimpleTimeLimiter.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Exception throwCause(java.lang.Exception arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Exception.getCause, java.lang.Throwable.getStackTrace, java.lang.Exception.getStackTrace, com.google.common.collect.ObjectArrays.concat, java.lang.Throwable.setStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set findInterruptibleMethods(java.lang.Class arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.Sets.newHashSet, java.lang.Class.getMethods, com.google.common.util.concurrent.SimpleTimeLimiter.declaresInterruptedEx, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean declaresInterruptedEx(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.reflect.Method.getExceptionTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object newProxy(java.lang.Class arg0, java.lang.reflect.InvocationHandler arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.reflect.Proxy.newProxyInstance, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Exception access$000(java.lang.Exception arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.SimpleTimeLimiter.throwCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
