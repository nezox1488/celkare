package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ThreadFactoryBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ThreadFactoryBuilder {

    // ========== ПОЛЯ ==========
    private java.lang.String nameFormat;
    private java.lang.Boolean daemon;
    private java.lang.Integer priority;
    private java.lang.Thread$UncaughtExceptionHandler uncaughtExceptionHandler;
    private java.util.concurrent.ThreadFactory backingThreadFactory;

    // ========== МЕТОДЫ ==========

    public ThreadFactoryBuilder() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder.nameFormat, com.google.common.util.concurrent.ThreadFactoryBuilder.daemon, com.google.common.util.concurrent.ThreadFactoryBuilder.priority, com.google.common.util.concurrent.ThreadFactoryBuilder.uncaughtExceptionHandler, com.google.common.util.concurrent.ThreadFactoryBuilder.backingThreadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setNameFormat(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.valueOf, com.google.common.util.concurrent.ThreadFactoryBuilder.format
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder.nameFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setDaemon(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.valueOf
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder.daemon
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setPriority(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Thread priority (%s) must be >...", "Thread priority (%s) must be <..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Integer.valueOf
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setUncaughtExceptionHandler(java.lang.Thread$UncaughtExceptionHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder.uncaughtExceptionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setThreadFactory(java.util.concurrent.ThreadFactory arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder.backingThreadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ThreadFactory build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ThreadFactoryBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.concurrent.ThreadFactory build(com.google.common.util.concurrent.ThreadFactoryBuilder arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.concurrent.Executors.defaultThreadFactory, java.util.concurrent.atomic.AtomicLong.<init>, com.google.common.util.concurrent.ThreadFactoryBuilder$1.<init>
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder.nameFormat, com.google.common.util.concurrent.ThreadFactoryBuilder.daemon, com.google.common.util.concurrent.ThreadFactoryBuilder.priority, com.google.common.util.concurrent.ThreadFactoryBuilder.uncaughtExceptionHandler, com.google.common.util.concurrent.ThreadFactoryBuilder.backingThreadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String format(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ThreadFactoryBuilder.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
