package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/InternalLoggerFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class InternalLoggerFactory {

    // ========== ПОЛЯ ==========
    private static volatile io.netty.util.internal.logging.InternalLoggerFactory defaultFactory;

    // ========== МЕТОДЫ ==========

    public InternalLoggerFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.util.internal.logging.InternalLoggerFactory newDefaultFactory(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "Using SLF4J as the default log...", "Using Log4J as the default log...", "Using java.util.logging as the..."
        // Вызовы методов: io.netty.util.internal.logging.Slf4JLoggerFactory.<init>, io.netty.util.internal.logging.InternalLoggerFactory.newInstance, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.util.internal.logging.Log4JLoggerFactory.INSTANCE, io.netty.util.internal.logging.JdkLoggerFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.internal.logging.InternalLoggerFactory getDefaultFactory() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Class.getName, io.netty.util.internal.logging.InternalLoggerFactory.newDefaultFactory
        // Доступ к полям: io.netty.util.internal.logging.InternalLoggerFactory.defaultFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setDefaultFactory(io.netty.util.internal.logging.InternalLoggerFactory arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "defaultFactory"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.internal.logging.InternalLoggerFactory.defaultFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.util.internal.logging.InternalLogger getInstance(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Class.getName, io.netty.util.internal.logging.InternalLoggerFactory.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.internal.logging.InternalLogger getInstance(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.logging.InternalLoggerFactory.getDefaultFactory, io.netty.util.internal.logging.InternalLoggerFactory.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.util.internal.logging.InternalLogger newInstance(java.lang.String arg0);

}
