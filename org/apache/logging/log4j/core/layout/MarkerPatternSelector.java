package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/MarkerPatternSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MarkerPatternSelector implements org.apache.logging.log4j.core.layout.PatternSelector {

    // ========== ПОЛЯ ==========
    private final java.util.Map formatterMap;
    private final java.util.Map patternMap;
    private final org.apache.logging.log4j.core.pattern.PatternFormatter[] defaultFormatters;
    private final java.lang.String defaultPattern;
    private static org.apache.logging.log4j.Logger LOGGER;

    // ========== МЕТОДЫ ==========

    public MarkerPatternSelector(org.apache.logging.log4j.core.layout.PatternMatch[] arg0, java.lang.String arg1, boolean arg2, boolean arg3, org.apache.logging.log4j.core.config.Configuration arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.layout.MarkerPatternSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MarkerPatternSelector(org.apache.logging.log4j.core.layout.PatternMatch[] arg0, java.lang.String arg1, boolean arg2, boolean arg3, boolean arg4, org.apache.logging.log4j.core.config.Configuration arg5) {
        // Байткод инструкций: 121
        // Строковые константы: "Cannot parse pattern '", "'", "Cannot parse pattern '" и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, org.apache.logging.log4j.core.layout.PatternLayout.createPatternParser, org.apache.logging.log4j.core.layout.PatternMatch.getPattern, org.apache.logging.log4j.core.pattern.PatternParser.parse и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.MarkerPatternSelector.formatterMap, org.apache.logging.log4j.core.layout.MarkerPatternSelector.patternMap, org.apache.logging.log4j.core.layout.MarkerPatternSelector.defaultFormatters, org.apache.logging.log4j.core.layout.MarkerPatternSelector.defaultPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.pattern.PatternFormatter[] getFormatters(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMarker, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.layout.MarkerPatternSelector.defaultFormatters, org.apache.logging.log4j.core.layout.MarkerPatternSelector.formatterMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.MarkerPatternSelector$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.MarkerPatternSelector$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.MarkerPatternSelector createSelector(org.apache.logging.log4j.core.layout.PatternMatch[] arg0, java.lang.String arg1, boolean arg2, boolean arg3, org.apache.logging.log4j.core.config.Configuration arg4) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.layout.MarkerPatternSelector.newBuilder, org.apache.logging.log4j.core.layout.MarkerPatternSelector$Builder.setProperties, org.apache.logging.log4j.core.layout.MarkerPatternSelector$Builder.setDefaultPattern, org.apache.logging.log4j.core.layout.MarkerPatternSelector$Builder.setAlwaysWriteExceptions, org.apache.logging.log4j.core.layout.MarkerPatternSelector$Builder.setNoConsoleNoAnsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 65
        // Строковые константы: ", ", "key="", "", pattern="" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.MarkerPatternSelector.patternMap, org.apache.logging.log4j.core.layout.MarkerPatternSelector.defaultPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.layout.MarkerPatternSelector.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MarkerPatternSelector(org.apache.logging.log4j.core.layout.PatternMatch[] arg0, java.lang.String arg1, boolean arg2, boolean arg3, boolean arg4, org.apache.logging.log4j.core.config.Configuration arg5, org.apache.logging.log4j.core.layout.MarkerPatternSelector$1 arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.layout.MarkerPatternSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
