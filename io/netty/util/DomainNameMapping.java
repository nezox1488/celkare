package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/DomainNameMapping.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DomainNameMapping implements io.netty.util.Mapping {

    // ========== ПОЛЯ ==========
    final java.lang.Object defaultValue;
    private final java.util.Map map;
    private final java.util.Map unmodifiableMap;

    // ========== МЕТОДЫ ==========

    public DomainNameMapping(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.DomainNameMapping.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DomainNameMapping(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.LinkedHashMap.<init>, io.netty.util.DomainNameMapping.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DomainNameMapping(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "defaultValue"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collections.unmodifiableMap
        // Доступ к полям: io.netty.util.DomainNameMapping.defaultValue, io.netty.util.DomainNameMapping.map, io.netty.util.DomainNameMapping.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.DomainNameMapping add(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "hostname", "output"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.DomainNameMapping.normalizeHostname, java.util.Map.put
        // Доступ к полям: io.netty.util.DomainNameMapping.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean matches(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "*."
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.length, java.lang.String.regionMatches, io.netty.util.internal.StringUtil.commonSuffixOfLength, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String normalizeHostname(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.DomainNameMapping.needsNormalization, java.net.IDN.toASCII, java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean needsNormalization(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object map(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.util.DomainNameMapping.normalizeHostname, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.util.DomainNameMapping.map, io.netty.util.DomainNameMapping.defaultValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.DomainNameMapping.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "(default: ", ", map: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.util.DomainNameMapping.defaultValue, io.netty.util.DomainNameMapping.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object map(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.DomainNameMapping.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
