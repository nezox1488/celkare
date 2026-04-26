package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHeaderElementIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHeaderElementIterator implements org.apache.http.HeaderElementIterator {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HeaderIterator headerIt;
    private final org.apache.http.message.HeaderValueParser parser;
    private org.apache.http.HeaderElement currentElement;
    private org.apache.http.util.CharArrayBuffer buffer;
    private org.apache.http.message.ParserCursor cursor;

    // ========== МЕТОДЫ ==========

    public BasicHeaderElementIterator(org.apache.http.HeaderIterator arg0, org.apache.http.message.HeaderValueParser arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Header iterator", "Parser"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.BasicHeaderElementIterator.currentElement, org.apache.http.message.BasicHeaderElementIterator.buffer, org.apache.http.message.BasicHeaderElementIterator.cursor, org.apache.http.message.BasicHeaderElementIterator.headerIt, org.apache.http.message.BasicHeaderElementIterator.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHeaderElementIterator(org.apache.http.HeaderIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.BasicHeaderElementIterator.<init>
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bufferHeaderValue() {
        // Байткод инструкций: 70
        // Вызовы методов: org.apache.http.HeaderIterator.hasNext, org.apache.http.HeaderIterator.nextHeader, org.apache.http.FormattedHeader.getBuffer, org.apache.http.util.CharArrayBuffer.length, org.apache.http.message.ParserCursor.<init> и другие...
        // Доступ к полям: org.apache.http.message.BasicHeaderElementIterator.cursor, org.apache.http.message.BasicHeaderElementIterator.buffer, org.apache.http.message.BasicHeaderElementIterator.headerIt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseNextElement() {
        // Байткод инструкций: 64
        // Вызовы методов: org.apache.http.HeaderIterator.hasNext, org.apache.http.message.ParserCursor.atEnd, org.apache.http.message.BasicHeaderElementIterator.bufferHeaderValue, org.apache.http.message.HeaderValueParser.parseHeaderElement, org.apache.http.HeaderElement.getName и другие...
        // Доступ к полям: org.apache.http.message.BasicHeaderElementIterator.headerIt, org.apache.http.message.BasicHeaderElementIterator.cursor, org.apache.http.message.BasicHeaderElementIterator.parser, org.apache.http.message.BasicHeaderElementIterator.buffer, org.apache.http.message.BasicHeaderElementIterator.currentElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.message.BasicHeaderElementIterator.parseNextElement
        // Доступ к полям: org.apache.http.message.BasicHeaderElementIterator.currentElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HeaderElement nextElement() throws java.util.NoSuchElementException {
        // Байткод инструкций: 23
        // Строковые константы: "No more header elements availa..."
        // Вызовы методов: org.apache.http.message.BasicHeaderElementIterator.parseNextElement, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.apache.http.message.BasicHeaderElementIterator.currentElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object next() throws java.util.NoSuchElementException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.message.BasicHeaderElementIterator.nextElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() throws java.lang.UnsupportedOperationException {
        // Байткод инструкций: 5
        // Строковые константы: "Remove not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
