package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicListHeaderIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicListHeaderIterator implements org.apache.http.HeaderIterator {

    // ========== ПОЛЯ ==========
    protected final java.util.List allHeaders;
    protected int currentIndex;
    protected int lastIndex;
    protected java.lang.String headerName;

    // ========== МЕТОДЫ ==========

    public BasicListHeaderIterator(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Header list"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.message.BasicListHeaderIterator.findNext
        // Доступ к полям: org.apache.http.message.BasicListHeaderIterator.allHeaders, org.apache.http.message.BasicListHeaderIterator.headerName, org.apache.http.message.BasicListHeaderIterator.currentIndex, org.apache.http.message.BasicListHeaderIterator.lastIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int findNext(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.List.size, org.apache.http.message.BasicListHeaderIterator.filterHeader
        // Доступ к полям: org.apache.http.message.BasicListHeaderIterator.allHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean filterHeader(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.get, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.BasicListHeaderIterator.headerName, org.apache.http.message.BasicListHeaderIterator.allHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.message.BasicListHeaderIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.Header nextHeader() throws java.util.NoSuchElementException {
        // Байткод инструкций: 25
        // Строковые константы: "Iteration already finished."
        // Вызовы методов: java.util.NoSuchElementException.<init>, org.apache.http.message.BasicListHeaderIterator.findNext, java.util.List.get
        // Доступ к полям: org.apache.http.message.BasicListHeaderIterator.currentIndex, org.apache.http.message.BasicListHeaderIterator.lastIndex, org.apache.http.message.BasicListHeaderIterator.allHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object next() throws java.util.NoSuchElementException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.message.BasicListHeaderIterator.nextHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() throws java.lang.UnsupportedOperationException {
        // Байткод инструкций: 26
        // Строковые константы: "No header to remove"
        // Вызовы методов: org.apache.http.util.Asserts.check, java.util.List.remove
        // Доступ к полям: org.apache.http.message.BasicListHeaderIterator.lastIndex, org.apache.http.message.BasicListHeaderIterator.allHeaders, org.apache.http.message.BasicListHeaderIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
