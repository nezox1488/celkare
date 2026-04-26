package org.apache.logging.log4j.core.appender.rewrite;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rewrite/MapRewritePolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MapRewritePolicy implements org.apache.logging.log4j.core.appender.rewrite.RewritePolicy {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private final java.util.Map map;
    private final org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy$Mode mode;

    // ========== МЕТОДЫ ==========

    private MapRewritePolicy(java.util.Map arg0, org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy$Mode arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy.map, org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent rewrite(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.message.MapMessage.getData, java.util.HashMap.<init>, org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy$Mode.ordinal, java.util.Map.putAll и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy$1.$SwitchMap$org$apache$logging$log4j$core$appender$rewrite$MapRewritePolicy$Mode, org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy.mode, org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 60
        // Строковые константы: "mode=", " {", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy.mode, org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy createPolicy(java.lang.String arg0, org.apache.logging.log4j.core.util.KeyValuePair[] arg1) {
        // Байткод инструкций: 97
        // Строковые константы: "keys and values must be specif...", "A null key is not valid in Map...", "A null value for key " и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy$Mode.valueOf, org.apache.logging.log4j.Logger.error, java.util.HashMap.<init>, org.apache.logging.log4j.core.util.KeyValuePair.getKey, org.apache.logging.log4j.core.util.KeyValuePair.getValue и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy$Mode.Add, org.apache.logging.log4j.core.appender.rewrite.MapRewritePolicy.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
