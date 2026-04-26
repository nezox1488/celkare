package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/JndiLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JndiLookup extends org.apache.logging.log4j.core.lookup.AbstractLookup {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final org.apache.logging.log4j.Marker LOOKUP;
    static final java.lang.String CONTAINER_JNDI_RESOURCE_PATH_PREFIX = "java:comp/env/";

    // ========== МЕТОДЫ ==========

    public JndiLookup() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.lookup.AbstractLookup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "Error looking up JNDI resource..."
        // Вызовы методов: org.apache.logging.log4j.core.lookup.JndiLookup.convertJndiName, org.apache.logging.log4j.core.net.JndiManager.getDefaultManager, org.apache.logging.log4j.core.net.JndiManager.lookup, java.lang.String.valueOf, org.apache.logging.log4j.core.net.JndiManager.close и другие...
        // Доступ к полям: org.apache.logging.log4j.core.lookup.JndiLookup.LOGGER, org.apache.logging.log4j.core.lookup.JndiLookup.LOOKUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String convertJndiName(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "java:comp/env/", "java:comp/env/"
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
