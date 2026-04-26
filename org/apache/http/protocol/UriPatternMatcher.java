package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/UriPatternMatcher.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class UriPatternMatcher {

    // ========== ПОЛЯ ==========
    private final java.util.Map map;

    // ========== МЕТОДЫ ==========

    public UriPatternMatcher() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void register(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "URI request pattern"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.put
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void unregister(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setHandlers(java.util.Map arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Map of handlers"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.clear, java.util.Map.putAll
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setObjects(java.util.Map arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Map of handlers"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.clear, java.util.Map.putAll
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.util.Map getObjects() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.Object lookup(java.lang.String arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "Request path", "*"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.get, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean matchUriRequestPattern(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "*", "*", "*"
        // Вызовы методов: java.lang.String.equals, java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: org.apache.http.protocol.UriPatternMatcher.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
