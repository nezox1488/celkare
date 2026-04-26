package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/Interpolator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Interpolator extends org.apache.logging.log4j.core.lookup.AbstractConfigurationAwareLookup {

    // ========== ПОЛЯ ==========
    private static final java.lang.String LOOKUP_KEY_WEB = "web";
    private static final java.lang.String LOOKUP_KEY_JNDI = "jndi";
    private static final java.lang.String LOOKUP_KEY_JVMRUNARGS = "jvmrunargs";
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final char PREFIX_SEPARATOR = 58;
    private final java.util.Map lookups;
    private final org.apache.logging.log4j.core.lookup.StrLookup defaultLookup;

    // ========== МЕТОДЫ ==========

    public Interpolator(org.apache.logging.log4j.core.lookup.StrLookup arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.Interpolator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Interpolator(org.apache.logging.log4j.core.lookup.StrLookup arg0, java.util.List arg1) {
        // Байткод инструкций: 74
        // Строковые константы: "Lookup"
        // Вызовы методов: org.apache.logging.log4j.core.lookup.AbstractConfigurationAwareLookup.<init>, java.util.HashMap.<init>, org.apache.logging.log4j.core.lookup.MapLookup.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginManager.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginManager.collectPlugins и другие...
        // Доступ к полям: org.apache.logging.log4j.core.lookup.Interpolator.lookups, org.apache.logging.log4j.core.lookup.Interpolator.defaultLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Interpolator() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.Interpolator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Interpolator(java.util.Map arg0) {
        // Байткод инструкций: 145
        // Строковые константы: "log4j", "sys", "env" и еще 16
        // Вызовы методов: org.apache.logging.log4j.core.lookup.AbstractConfigurationAwareLookup.<init>, java.util.HashMap.<init>, org.apache.logging.log4j.core.lookup.MapLookup.<init>, org.apache.logging.log4j.core.lookup.Log4jLookup.<init>, java.util.Map.put и другие...
        // Доступ к полям: org.apache.logging.log4j.core.lookup.Interpolator.lookups, org.apache.logging.log4j.core.lookup.Interpolator.defaultLookup, org.apache.logging.log4j.core.lookup.MainMapLookup.MAIN_SINGLETON, org.apache.logging.log4j.core.lookup.Interpolator.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleError(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 70
        // Строковые константы: "jndi", "jvmrunargs", "web" и еще 4
        // Вызовы методов: java.lang.String.hashCode, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.lookup.Interpolator.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.String.toLowerCase, java.util.Map.get, org.apache.logging.log4j.core.config.ConfigurationAware.setConfiguration и другие...
        // Доступ к полям: java.util.Locale.US, org.apache.logging.log4j.core.lookup.Interpolator.lookups, org.apache.logging.log4j.core.lookup.Interpolator.configuration, org.apache.logging.log4j.core.lookup.Interpolator.defaultLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.lookup.Interpolator.lookups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
