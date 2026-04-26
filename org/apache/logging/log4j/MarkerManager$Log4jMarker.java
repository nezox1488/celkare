package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/MarkerManager$Log4jMarker.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MarkerManager$Log4jMarker implements org.apache.logging.log4j.Marker, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 100;
    private final java.lang.String name;
    private volatile org.apache.logging.log4j.Marker[] parents;

    // ========== МЕТОДЫ ==========

    private MarkerManager$Log4jMarker() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.name, org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MarkerManager$Log4jMarker(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Marker name cannot be null."
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.MarkerManager.access$000
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.name, org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized org.apache.logging.log4j.Marker addParents(org.apache.logging.log4j.Marker[] arg0) {
        // Байткод инструкций: 114
        // Строковые константы: "A parent marker must be specif..."
        // Вызовы методов: org.apache.logging.log4j.MarkerManager.access$000, org.apache.logging.log4j.MarkerManager$Log4jMarker.contains, org.apache.logging.log4j.Marker.isInstanceOf, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized boolean remove(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "A parent marker must be specif..."
        // Вызовы методов: org.apache.logging.log4j.MarkerManager.access$000, org.apache.logging.log4j.Marker.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.Marker setParents(org.apache.logging.log4j.Marker[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Marker[] getParents() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasParents() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInstanceOf(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 72
        // Строковые константы: "A marker parameter is required"
        // Вызовы методов: org.apache.logging.log4j.MarkerManager.access$000, org.apache.logging.log4j.MarkerManager$Log4jMarker.checkParent и другие...
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInstanceOf(java.lang.String arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "A marker name is required"
        // Вызовы методов: org.apache.logging.log4j.MarkerManager.access$000, org.apache.logging.log4j.MarkerManager$Log4jMarker.getName, java.lang.String.equals, org.apache.logging.log4j.MarkerManager.access$100, java.util.concurrent.ConcurrentMap.get и другие...
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean checkParent(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.Marker arg1) {
        // Байткод инструкций: 78
        // Вызовы методов: org.apache.logging.log4j.Marker.getParents, org.apache.logging.log4j.MarkerManager$Log4jMarker.checkParent и другие...
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean contains(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.Marker[] arg1) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.Marker.getName, java.lang.String.equals
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.MarkerManager$Log4jMarker.formatTo, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.MarkerManager$Log4jMarker.addParentInfo
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.name, org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addParentInfo(java.lang.StringBuilder arg0, org.apache.logging.log4j.Marker[] arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "[ ", ", ", " ]"
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.Marker.getName, org.apache.logging.log4j.Marker.getParents, org.apache.logging.log4j.MarkerManager$Log4jMarker.addParentInfo и другие...
        // Доступ к полям: org.apache.logging.log4j.MarkerManager$Log4jMarker.parents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
