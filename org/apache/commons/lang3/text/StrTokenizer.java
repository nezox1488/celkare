package org.apache.commons.lang3.text;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/StrTokenizer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StrTokenizer implements java.util.ListIterator, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.lang3.text.StrTokenizer CSV_TOKENIZER_PROTOTYPE;
    private static final org.apache.commons.lang3.text.StrTokenizer TSV_TOKENIZER_PROTOTYPE;
    private char[] chars;
    private java.lang.String[] tokens;
    private int tokenPos;
    private org.apache.commons.lang3.text.StrMatcher delimMatcher;
    private org.apache.commons.lang3.text.StrMatcher quoteMatcher;
    private org.apache.commons.lang3.text.StrMatcher ignoredMatcher;
    private org.apache.commons.lang3.text.StrMatcher trimmerMatcher;
    private boolean emptyAsNull;
    private boolean ignoreEmptyTokens;

    // ========== МЕТОДЫ ==========

    private static org.apache.commons.lang3.text.StrTokenizer getCSVClone() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.clone
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.CSV_TOKENIZER_PROTOTYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrTokenizer getCSVInstance() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.getCSVClone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrTokenizer getCSVInstance(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.getCSVClone, org.apache.commons.lang3.text.StrTokenizer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrTokenizer getCSVInstance(char[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.getCSVClone, org.apache.commons.lang3.text.StrTokenizer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.commons.lang3.text.StrTokenizer getTSVClone() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.clone
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.TSV_TOKENIZER_PROTOTYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrTokenizer getTSVInstance() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.getTSVClone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrTokenizer getTSVInstance(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.getTSVClone, org.apache.commons.lang3.text.StrTokenizer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.StrTokenizer getTSVInstance(char[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.getTSVClone, org.apache.commons.lang3.text.StrTokenizer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public StrTokenizer() {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.text.StrMatcher.splitMatcher, org.apache.commons.lang3.text.StrMatcher.noneMatcher
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.delimMatcher, org.apache.commons.lang3.text.StrTokenizer.quoteMatcher, org.apache.commons.lang3.text.StrTokenizer.ignoredMatcher, org.apache.commons.lang3.text.StrTokenizer.trimmerMatcher, org.apache.commons.lang3.text.StrTokenizer.emptyAsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.text.StrMatcher.splitMatcher, org.apache.commons.lang3.text.StrMatcher.noneMatcher, java.lang.String.toCharArray
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.delimMatcher, org.apache.commons.lang3.text.StrTokenizer.quoteMatcher, org.apache.commons.lang3.text.StrTokenizer.ignoredMatcher, org.apache.commons.lang3.text.StrTokenizer.trimmerMatcher, org.apache.commons.lang3.text.StrTokenizer.emptyAsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setDelimiterChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setDelimiterString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(java.lang.String arg0, org.apache.commons.lang3.text.StrMatcher arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(java.lang.String arg0, char arg1, char arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setQuoteChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(java.lang.String arg0, org.apache.commons.lang3.text.StrMatcher arg1, org.apache.commons.lang3.text.StrMatcher arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setQuoteMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(char[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.text.StrMatcher.splitMatcher, org.apache.commons.lang3.text.StrMatcher.noneMatcher, org.apache.commons.lang3.ArrayUtils.clone
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.delimMatcher, org.apache.commons.lang3.text.StrTokenizer.quoteMatcher, org.apache.commons.lang3.text.StrTokenizer.ignoredMatcher, org.apache.commons.lang3.text.StrTokenizer.trimmerMatcher, org.apache.commons.lang3.text.StrTokenizer.emptyAsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(char[] arg0, char arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setDelimiterChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(char[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setDelimiterString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(char[] arg0, org.apache.commons.lang3.text.StrMatcher arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(char[] arg0, char arg1, char arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setQuoteChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrTokenizer(char[] arg0, org.apache.commons.lang3.text.StrMatcher arg1, org.apache.commons.lang3.text.StrMatcher arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.<init>, org.apache.commons.lang3.text.StrTokenizer.setQuoteMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.checkTokenized
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String nextToken() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.hasNext
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens, org.apache.commons.lang3.text.StrTokenizer.tokenPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String previousToken() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.hasPrevious
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens, org.apache.commons.lang3.text.StrTokenizer.tokenPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getTokenArray() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.checkTokenized, [Ljava.lang.String;.clone
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getTokenList() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.checkTokenized, java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer reset() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokenPos, org.apache.commons.lang3.text.StrTokenizer.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer reset(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.reset, java.lang.String.toCharArray
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer reset(char[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.reset, org.apache.commons.lang3.ArrayUtils.clone
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.checkTokenized
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokenPos, org.apache.commons.lang3.text.StrTokenizer.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String next() {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens, org.apache.commons.lang3.text.StrTokenizer.tokenPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokenPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.checkTokenized
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokenPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String previous() {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens, org.apache.commons.lang3.text.StrTokenizer.tokenPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokenPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "remove() is unsupported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "set() is unsupported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "add() is unsupported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTokenized() {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.tokenize, java.util.List.size, java.util.List.toArray
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens, org.apache.commons.lang3.text.StrTokenizer.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.List tokenize(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Строковые константы: ""
        // Вызовы методов: java.util.Collections.emptyList, org.apache.commons.lang3.text.StrBuilder.<init>, java.util.ArrayList.<init>, org.apache.commons.lang3.text.StrTokenizer.readNextToken, org.apache.commons.lang3.text.StrTokenizer.addToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addToken(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, org.apache.commons.lang3.text.StrTokenizer.isIgnoreEmptyTokens, org.apache.commons.lang3.text.StrTokenizer.isEmptyTokenAsNull, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readNextToken(char[] arg0, int arg1, int arg2, org.apache.commons.lang3.text.StrBuilder arg3, java.util.List arg4) {
        // Байткод инструкций: 108
        // Строковые константы: "", ""
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.getIgnoredMatcher, org.apache.commons.lang3.text.StrMatcher.isMatch, org.apache.commons.lang3.text.StrTokenizer.getTrimmerMatcher, java.lang.Math.max, org.apache.commons.lang3.text.StrTokenizer.getDelimiterMatcher и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readWithQuotes(char[] arg0, int arg1, int arg2, org.apache.commons.lang3.text.StrBuilder arg3, java.util.List arg4, int arg5, int arg6) {
        // Байткод инструкций: 175
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.clear, org.apache.commons.lang3.text.StrTokenizer.isQuote, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.size, org.apache.commons.lang3.text.StrTokenizer.getDelimiterMatcher и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isQuote(char[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.lang3.text.StrMatcher getDelimiterMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.delimMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setDelimiterMatcher(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.noneMatcher
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.delimMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setDelimiterChar(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.charMatcher, org.apache.commons.lang3.text.StrTokenizer.setDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setDelimiterString(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.stringMatcher, org.apache.commons.lang3.text.StrTokenizer.setDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrMatcher getQuoteMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.quoteMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setQuoteMatcher(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.quoteMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setQuoteChar(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.charMatcher, org.apache.commons.lang3.text.StrTokenizer.setQuoteMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrMatcher getIgnoredMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.ignoredMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setIgnoredMatcher(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.ignoredMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setIgnoredChar(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.charMatcher, org.apache.commons.lang3.text.StrTokenizer.setIgnoredMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrMatcher getTrimmerMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.trimmerMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrTokenizer setTrimmerMatcher(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.trimmerMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmptyTokenAsNull() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.emptyAsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.lang3.text.StrTokenizer setEmptyTokenAsNull(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.emptyAsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIgnoreEmptyTokens() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.ignoreEmptyTokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.lang3.text.StrTokenizer setIgnoreEmptyTokens(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.ignoreEmptyTokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContent() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.cloneReset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object cloneReset() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.clone, [C.clone, org.apache.commons.lang3.text.StrTokenizer.reset
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "StrTokenizer[not tokenized yet...", "StrTokenizer"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.text.StrTokenizer.getTokenList, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.text.StrTokenizer.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.text.StrTokenizer.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
