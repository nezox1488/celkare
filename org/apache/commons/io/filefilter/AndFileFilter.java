package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/AndFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class AndFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements org.apache.commons.io.filefilter.ConditionalFileFilter, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7215974688563965257;
    private final java.util.List fileFilters;

    // ========== МЕТОДЫ ==========

    public AndFileFilter() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AndFileFilter(java.util.List arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AndFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0, org.apache.commons.io.filefilter.IOFileFilter arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "The filters must not be null"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.util.ArrayList.<init>, org.apache.commons.io.filefilter.AndFileFilter.addFileFilter
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getFileFilters() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setFileFilters(java.util.List arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.clear, java.util.List.addAll
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.List.isEmpty, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.filefilter.IOFileFilter.accept
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.List.isEmpty, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.filefilter.IOFileFilter.accept
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 57
        // Строковые константы: "(", ",", "null" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.filefilter.AbstractFileFilter.toString, java.lang.StringBuilder.append, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: org.apache.commons.io.filefilter.AndFileFilter.fileFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
