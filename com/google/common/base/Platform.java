package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Platform.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Platform {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private static final com.google.common.base.PatternCompiler patternCompiler;

    // ========== МЕТОДЫ ==========

    private Platform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long systemNanoTime() {
        // Байткод инструкций: 2
        // Вызовы методов: java.lang.System.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static com.google.common.base.CharMatcher precomputeCharMatcher(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CharMatcher.precomputedInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Optional getEnumIfPresent(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Enums.getEnumConstants, java.util.Map.get, com.google.common.base.Optional.absent, java.lang.ref.WeakReference.get, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String formatCompact4Digits(double arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "%.4g"
        // Вызовы методов: java.lang.Double.valueOf, java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean stringIsNullOrEmpty(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.google.common.base.CommonPattern compilePattern(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.PatternCompiler.compile
        // Доступ к полям: com.google.common.base.Platform.patternCompiler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean usingJdkPatternCompiler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.base.Platform.patternCompiler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.google.common.base.PatternCompiler loadPatternCompiler() {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.ServiceLoader.load, java.util.ServiceLoader.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Platform.logPatternCompilerError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void logPatternCompilerError(java.util.ServiceConfigurationError arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Error loading regex compiler, ..."
        // Вызовы методов: java.util.logging.Logger.log
        // Доступ к полям: com.google.common.base.Platform.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
