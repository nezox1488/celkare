package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/Slf4JLoggerFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Slf4JLoggerFactory extends io.netty.util.internal.logging.InternalLoggerFactory {

    // ========== ПОЛЯ ==========
    public static final io.netty.util.internal.logging.InternalLoggerFactory INSTANCE;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Slf4JLoggerFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.logging.InternalLoggerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Slf4JLoggerFactory(boolean arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "NOPLoggerFactory not supported"
        // Вызовы методов: io.netty.util.internal.logging.InternalLoggerFactory.<init>, java.lang.AssertionError.<init>, org.slf4j.LoggerFactory.getILoggerFactory, java.lang.NoClassDefFoundError.<init>
        // Доступ к полям: io.netty.util.internal.logging.Slf4JLoggerFactory.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.internal.logging.InternalLogger newInstance(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.slf4j.LoggerFactory.getLogger, io.netty.util.internal.logging.Slf4JLogger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
