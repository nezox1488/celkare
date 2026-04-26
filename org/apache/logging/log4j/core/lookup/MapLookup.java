package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/MapLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MapLookup implements org.apache.logging.log4j.core.lookup.StrLookup {

    // ========== ПОЛЯ ==========
    private final java.util.Map map;

    // ========== МЕТОДЫ ==========

    public MapLookup() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.MapLookup.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MapLookup(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.MapLookup.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map initMap(java.lang.String[] arg0, java.util.Map arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Integer.toString, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.HashMap newMap(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMainArguments(java.lang.String[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.lookup.MainMapLookup.setMainArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map toMap(java.util.List arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.List.size, java.util.List.toArray, org.apache.logging.log4j.core.lookup.MapLookup.newMap, org.apache.logging.log4j.core.lookup.MapLookup.initMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map toMap(java.lang.String[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.lookup.MapLookup.newMap, org.apache.logging.log4j.core.lookup.MapLookup.initMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map getMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.lookup.MapLookup.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, java.util.Map.containsKey, java.util.Map.get, org.apache.logging.log4j.message.MapMessage.get
        // Доступ к полям: org.apache.logging.log4j.core.lookup.MapLookup.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String lookup(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.logging.log4j.core.lookup.MapLookup.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
