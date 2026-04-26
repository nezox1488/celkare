package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHeaderIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHeaderIterator implements org.apache.http.HeaderIterator {

    // ========== ПОЛЯ ==========
    protected final org.apache.http.Header[] allHeaders;
    protected int currentIndex;
    protected java.lang.String headerName;

    // ========== МЕТОДЫ ==========

    public BasicHeaderIterator(org.apache.http.Header[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Header array"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeaderIterator.findNext
        // Доступ к полям: org.apache.http.message.BasicHeaderIterator.allHeaders, org.apache.http.message.BasicHeaderIterator.headerName, org.apache.http.message.BasicHeaderIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int findNext(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.http.message.BasicHeaderIterator.filterHeader
        // Доступ к полям: org.apache.http.message.BasicHeaderIterator.allHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean filterHeader(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.BasicHeaderIterator.headerName, org.apache.http.message.BasicHeaderIterator.allHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.message.BasicHeaderIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.Header nextHeader() throws java.util.NoSuchElementException {
        // Байткод инструкций: 21
        // Строковые константы: "Iteration already finished."
        // Вызовы методов: java.util.NoSuchElementException.<init>, org.apache.http.message.BasicHeaderIterator.findNext
        // Доступ к полям: org.apache.http.message.BasicHeaderIterator.currentIndex, org.apache.http.message.BasicHeaderIterator.allHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object next() throws java.util.NoSuchElementException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.message.BasicHeaderIterator.nextHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() throws java.lang.UnsupportedOperationException {
        // Байткод инструкций: 5
        // Строковые константы: "Removing headers is not suppor..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
