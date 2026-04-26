package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/MarkerManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MarkerManager {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.ConcurrentMap MARKERS;

    // ========== МЕТОДЫ ==========

    private MarkerManager() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.ConcurrentMap.clear
        // Доступ к полям: org.apache.logging.log4j.MarkerManager.MARKERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean exists(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.containsKey
        // Доступ к полям: org.apache.logging.log4j.MarkerManager.MARKERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.Marker getMarker(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.MarkerManager$Log4jMarker.<init>, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.MarkerManager.MARKERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Marker getMarker(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Parent Marker ", " has not been defined"
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.MarkerManager.MARKERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Marker getMarker(java.lang.String arg0, org.apache.logging.log4j.Marker arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.MarkerManager.getMarker, org.apache.logging.log4j.Marker.addParents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void requireNonNull(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.MarkerManager.requireNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.concurrent.ConcurrentMap access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.MarkerManager.MARKERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
