package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/JavaLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JavaLookup extends org.apache.logging.log4j.core.lookup.AbstractLookup {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.lookup.SystemPropertiesLookup spLookup;

    // ========== МЕТОДЫ ==========

    public JavaLookup() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.lookup.AbstractLookup.<init>, org.apache.logging.log4j.core.lookup.SystemPropertiesLookup.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.JavaLookup.spLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getHardware() {
        // Байткод инструкций: 26
        // Строковые константы: "processors: ", ", architecture: ", "os.arch" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, org.apache.logging.log4j.core.lookup.JavaLookup.getSystemProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocale() {
        // Байткод инструкций: 15
        // Строковые константы: "default locale: ", ", platform encoding: ", "file.encoding"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Locale.getDefault, org.apache.logging.log4j.core.lookup.JavaLookup.getSystemProperty, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getOperatingSystem() {
        // Байткод инструкций: 31
        // Строковые константы: "os.name", " ", "os.version" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.lookup.JavaLookup.getSystemProperty, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRuntime() {
        // Байткод инструкций: 21
        // Строковые константы: "java.runtime.name", " (build ", "java.runtime.version" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.lookup.JavaLookup.getSystemProperty, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getSystemProperty(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.SystemPropertiesLookup.lookup
        // Доступ к полям: org.apache.logging.log4j.core.lookup.JavaLookup.spLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getSystemProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.core.lookup.JavaLookup.getSystemProperty, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getVirtualMachine() {
        // Байткод инструкций: 23
        // Строковые константы: "java.vm.name", " (build ", "java.vm.version" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.lookup.JavaLookup.getSystemProperty, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 95
        // Строковые константы: "version", "runtime", "vm" и еще 5
        // Вызовы методов: java.lang.String.hashCode, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.JavaLookup.getSystemProperty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
