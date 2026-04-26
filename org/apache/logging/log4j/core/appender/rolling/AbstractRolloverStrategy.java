package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/AbstractRolloverStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractRolloverStrategy implements org.apache.logging.log4j.core.appender.rolling.RolloverStrategy {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    protected final org.apache.logging.log4j.core.lookup.StrSubstitutor strSubstitutor;

    // ========== МЕТОДЫ ==========

    protected AbstractRolloverStrategy(org.apache.logging.log4j.core.lookup.StrSubstitutor arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy.strSubstitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor getStrSubstitutor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy.strSubstitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.appender.rolling.action.Action merge(org.apache.logging.log4j.core.appender.rolling.action.Action arg0, java.util.List arg1, boolean arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.isEmpty, org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.<init>, java.util.ArrayList.<init>, java.util.List.add, java.util.List.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int suffixLength(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.FileExtension.values, org.apache.logging.log4j.core.appender.rolling.FileExtension.isExtensionFor, org.apache.logging.log4j.core.appender.rolling.FileExtension.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.util.SortedMap getEligibleFiles(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy.getEligibleFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedMap getEligibleFiles(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getPatternProcessor, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.getPattern, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.formatFileName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy.strSubstitutor, org.apache.logging.log4j.core.pattern.NotANumber.NAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedMap getEligibleFiles(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy.getEligibleFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedMap getEligibleFiles(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 190
        // Строковые константы: ".", "%i", ".*" и еще 4
        // Вызовы методов: java.util.TreeMap.<init>, java.io.File.<init>, java.io.File.getParentFile, java.io.File.mkdirs, java.lang.String.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
