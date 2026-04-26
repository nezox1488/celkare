package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicTokenIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicTokenIterator implements org.apache.http.TokenIterator {

    // ========== ПОЛЯ ==========
    public static final java.lang.String HTTP_SEPARATORS = " ,;=()<>@:\"/[]?{}	";
    protected final org.apache.http.HeaderIterator headerIt;
    protected java.lang.String currentHeader;
    protected java.lang.String currentToken;
    protected int searchPos;

    // ========== МЕТОДЫ ==========

    public BasicTokenIterator(org.apache.http.HeaderIterator arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Header iterator"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.message.BasicTokenIterator.findNext
        // Доступ к полям: org.apache.http.message.BasicTokenIterator.headerIt, org.apache.http.message.BasicTokenIterator.searchPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.message.BasicTokenIterator.currentToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String nextToken() throws java.util.NoSuchElementException, org.apache.http.ParseException {
        // Байткод инструкций: 20
        // Строковые константы: "Iteration already finished."
        // Вызовы методов: java.util.NoSuchElementException.<init>, org.apache.http.message.BasicTokenIterator.findNext
        // Доступ к полям: org.apache.http.message.BasicTokenIterator.currentToken, org.apache.http.message.BasicTokenIterator.searchPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object next() throws java.util.NoSuchElementException, org.apache.http.ParseException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.message.BasicTokenIterator.nextToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void remove() throws java.lang.UnsupportedOperationException {
        // Байткод инструкций: 5
        // Строковые константы: "Removing tokens is not support..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int findNext(int arg0) throws org.apache.http.ParseException {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.http.HeaderIterator.hasNext, org.apache.http.HeaderIterator.nextHeader, org.apache.http.Header.getValue, org.apache.http.message.BasicTokenIterator.findTokenSeparator, org.apache.http.message.BasicTokenIterator.findTokenStart и другие...
        // Доступ к полям: org.apache.http.message.BasicTokenIterator.headerIt, org.apache.http.message.BasicTokenIterator.currentHeader, org.apache.http.message.BasicTokenIterator.currentToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.String createToken(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int findTokenStart(int arg0) {
        // Байткод инструкций: 100
        // Строковые константы: "Search position", "Invalid character before token...", "): "
        // Вызовы методов: org.apache.http.util.Args.notNegative, java.lang.String.length, java.lang.String.charAt, org.apache.http.message.BasicTokenIterator.isTokenSeparator, org.apache.http.message.BasicTokenIterator.isWhitespace и другие...
        // Доступ к полям: org.apache.http.message.BasicTokenIterator.currentHeader, org.apache.http.message.BasicTokenIterator.headerIt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int findTokenSeparator(int arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "Search position", "Tokens without separator (pos ", "): " и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNegative, java.lang.String.length, java.lang.String.charAt, org.apache.http.message.BasicTokenIterator.isTokenSeparator, org.apache.http.message.BasicTokenIterator.isWhitespace и другие...
        // Доступ к полям: org.apache.http.message.BasicTokenIterator.currentHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int findTokenEnd(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Search position"
        // Вызовы методов: org.apache.http.util.Args.notNegative, java.lang.String.length, java.lang.String.charAt, org.apache.http.message.BasicTokenIterator.isTokenChar
        // Доступ к полям: org.apache.http.message.BasicTokenIterator.currentHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean isTokenSeparator(char arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isWhitespace(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Character.isSpaceChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isTokenChar(char arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Character.isLetterOrDigit, java.lang.Character.isISOControl, org.apache.http.message.BasicTokenIterator.isHttpSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isHttpSeparator(char arg0) {
        // Байткод инструкций: 10
        // Строковые константы: " ,;=()<>@:\"/[]?{}	"
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
