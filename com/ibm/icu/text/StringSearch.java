package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/StringSearch.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StringSearch extends com.ibm.icu.text.SearchIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.StringSearch$Pattern pattern_;
    private com.ibm.icu.text.RuleBasedCollator collator_;
    private com.ibm.icu.text.CollationElementIterator textIter_;
    private com.ibm.icu.text.StringSearch$CollationPCE textProcessedIter_;
    private com.ibm.icu.text.CollationElementIterator utilIter_;
    private com.ibm.icu.text.Normalizer2 nfd_;
    private int strength_;
    int ceMask_;
    int variableTop_;
    private boolean toShift_;
    private static final int INITIAL_ARRAY_SIZE_ = 256;
    private static final int PRIMARYORDERMASK = -65536;
    private static final int SECONDARYORDERMASK = 65280;
    private static final int TERTIARYORDERMASK = 255;
    private static final int CE_MATCH = -1;
    private static final int CE_NO_MATCH = 0;
    private static final int CE_SKIP_TARG = 1;
    private static final int CE_SKIP_PATN = 2;
    private static int CE_LEVEL2_BASE;
    private static int CE_LEVEL3_BASE;

    // ========== МЕТОДЫ ==========

    public StringSearch(java.lang.String arg0, java.text.CharacterIterator arg1, com.ibm.icu.text.RuleBasedCollator arg2, com.ibm.icu.text.BreakIterator arg3) {
        // Байткод инструкций: 88
        // Строковые константы: "Numeric collation is not suppo..."
        // Вызовы методов: com.ibm.icu.text.SearchIterator.<init>, com.ibm.icu.text.RuleBasedCollator.getNumericCollation, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.text.RuleBasedCollator.getStrength, com.ibm.icu.text.StringSearch.getMask и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.collator_, com.ibm.icu.text.StringSearch.strength_, com.ibm.icu.text.StringSearch.ceMask_, com.ibm.icu.text.StringSearch.toShift_, com.ibm.icu.text.StringSearch.variableTop_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringSearch(java.lang.String arg0, java.text.CharacterIterator arg1, com.ibm.icu.text.RuleBasedCollator arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.StringSearch.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringSearch(java.lang.String arg0, java.text.CharacterIterator arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.StringSearch.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringSearch(java.lang.String arg0, java.text.CharacterIterator arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.Collator.getInstance, com.ibm.icu.text.StringSearch.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringSearch(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.text.StringCharacterIterator.<init>, com.ibm.icu.text.Collator.getInstance, com.ibm.icu.text.StringSearch.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.RuleBasedCollator getCollator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.StringSearch.collator_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCollator(com.ibm.icu.text.RuleBasedCollator arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "Collator can not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.RuleBasedCollator.getStrength, com.ibm.icu.text.StringSearch.getMask, com.ibm.icu.text.RuleBasedCollator.getLocale, com.ibm.icu.text.BreakIterator.getCharacterInstance и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.collator_, com.ibm.icu.text.StringSearch.ceMask_, com.ibm.icu.util.ULocale.VALID_LOCALE, com.ibm.icu.text.StringSearch.search_, com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.text_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPattern(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Pattern to search for can not ..."
        // Вызовы методов: java.lang.String.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.StringSearch.initialize
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.text_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCanonical() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.isCanonicalMatch_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCanonical(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.isCanonicalMatch_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTarget(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.SearchIterator.setTarget, com.ibm.icu.text.CollationElementIterator.setText
        // Доступ к полям: com.ibm.icu.text.StringSearch.textIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIndex() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.getOffset, com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.SearchIterator$Search.endIndex, com.ibm.icu.text.StringSearch.isOutOfBounds
        // Доступ к полям: com.ibm.icu.text.StringSearch.textIter_, com.ibm.icu.text.StringSearch.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIndex(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.SearchIterator.setIndex, com.ibm.icu.text.CollationElementIterator.setOffset
        // Доступ к полям: com.ibm.icu.text.StringSearch.textIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 112
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.getStrength, com.ibm.icu.text.StringSearch.getMask, com.ibm.icu.text.RuleBasedCollator.isAlternateHandlingShifted, com.ibm.icu.text.RuleBasedCollator.getVariableTop, com.ibm.icu.text.StringSearch.initialize и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.collator_, com.ibm.icu.text.StringSearch.strength_, com.ibm.icu.text.StringSearch.ceMask_, com.ibm.icu.text.StringSearch.toShift_, com.ibm.icu.text.StringSearch.variableTop_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleNext(int arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: com.ibm.icu.text.StringSearch.getIndex, com.ibm.icu.text.SearchIterator$Search.setMatchedLength, com.ibm.icu.text.CollationElementIterator.setOffset, com.ibm.icu.text.SearchIterator$Search.endIndex, com.ibm.icu.text.SearchIterator$Search.matchedLength и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.CELength_, com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_, com.ibm.icu.text.StringSearch.textIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handlePrevious(int arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.text.StringSearch.getIndex, com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.StringSearch.setMatchNotFound, com.ibm.icu.text.CollationElementIterator.setOffset, com.ibm.icu.text.SearchIterator$Search.setMatchedLength и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.CELength_, com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_, com.ibm.icu.text.StringSearch.textIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getMask(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: -65536
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getCE(int arg0) {
        // Байткод инструкций: 37
        // Числовые константы: -65536, 65535
        // Доступ к полям: com.ibm.icu.text.StringSearch.ceMask_, com.ibm.icu.text.StringSearch.toShift_, com.ibm.icu.text.StringSearch.variableTop_, com.ibm.icu.text.StringSearch.strength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int[] addToIntArray(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long[] addToLongArray(long[] arg0, int arg1, int arg2, long arg3, int arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int initializePatternCETable() {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.CollationElementIterator.<init>, com.ibm.icu.text.CollationElementIterator.setText, com.ibm.icu.text.CollationElementIterator.next, com.ibm.icu.text.StringSearch.getCE и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.text_, com.ibm.icu.text.StringSearch.utilIter_, com.ibm.icu.text.StringSearch.collator_, com.ibm.icu.text.StringSearch$Pattern.CE_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int initializePatternPCETable() {
        // Байткод инструкций: 85
        // Числовые константы: -1
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.CollationElementIterator.<init>, com.ibm.icu.text.CollationElementIterator.setText, com.ibm.icu.text.StringSearch$CollationPCE.<init>, com.ibm.icu.text.StringSearch$CollationPCE.nextProcessed и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.text_, com.ibm.icu.text.StringSearch.utilIter_, com.ibm.icu.text.StringSearch.collator_, com.ibm.icu.text.StringSearch$Pattern.PCE_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int initializePattern() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.StringSearch.initializePatternCETable
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.PCE_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void initialize() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.StringSearch.initializePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setMatchNotFound() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.SearchIterator.setMatchNotFound, com.ibm.icu.text.SearchIterator$Search.text, java.text.CharacterIterator.getEndIndex, com.ibm.icu.text.CollationElementIterator.setOffset
        // Доступ к полям: com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.isForwardSearching_, com.ibm.icu.text.StringSearch.textIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final boolean isOutOfBounds(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkIdentical(int arg0, int arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.text.StringSearch.getString, com.ibm.icu.text.Normalizer.quickCheck, com.ibm.icu.text.Normalizer.decompose, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.StringSearch.strength_, com.ibm.icu.text.StringSearch.targetText, com.ibm.icu.text.Normalizer.NFD, com.ibm.icu.text.Normalizer.NO, com.ibm.icu.text.StringSearch.pattern_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean initTextProcessedIter() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.StringSearch$CollationPCE.<init>, com.ibm.icu.text.StringSearch$CollationPCE.init
        // Доступ к полям: com.ibm.icu.text.StringSearch.textProcessedIter_, com.ibm.icu.text.StringSearch.textIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int nextBoundaryAfter(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.breakIter, com.ibm.icu.text.BreakIterator.following
        // Доступ к полям: com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.internalBreakIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isBreakBoundary(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.breakIter, com.ibm.icu.text.BreakIterator.isBoundary
        // Доступ к полям: com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.internalBreakIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int compareCE64s(long arg0, long arg1, com.ibm.icu.text.SearchIterator$ElementComparisonType arg2) {
        // Байткод инструкций: 131
        // Числовые константы: 4294901760, 65535, 4294901760
        // Доступ к полям: com.ibm.icu.text.SearchIterator$ElementComparisonType.STANDARD_ELEMENT_COMPARISON, com.ibm.icu.text.SearchIterator$ElementComparisonType.ANY_BASE_WEIGHT_IS_WILDCARD, com.ibm.icu.text.StringSearch.CE_LEVEL2_BASE, com.ibm.icu.text.StringSearch.CE_LEVEL3_BASE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean search(int arg0, com.ibm.icu.text.StringSearch$Match arg1) {
        // Байткод инструкций: 408
        // Строковые константы: "search(", ", m) - expected position to be...", " and " и еще 2
        // Числовые константы: -1, -1, -1, 4294901760, 4294901760
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.SearchIterator$Search.endIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.CELength_, com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.StringSearch$Pattern.PCE_, com.ibm.icu.text.StringSearch.textIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int codePointAt(java.text.CharacterIterator arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.text.CharacterIterator.getIndex, java.text.CharacterIterator.setIndex, java.lang.Character.isHighSurrogate, java.text.CharacterIterator.next, java.lang.Character.isLowSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int codePointBefore(java.text.CharacterIterator arg0, int arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.text.CharacterIterator.getIndex, java.text.CharacterIterator.setIndex, java.text.CharacterIterator.previous, java.lang.Character.isLowSurrogate, java.lang.Character.isHighSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean searchBackwards(int arg0, com.ibm.icu.text.StringSearch$Match arg1) {
        // Байткод инструкций: 390
        // Строковые константы: "searchBackwards(", ", m) - expected position to be...", " and " и еще 2
        // Числовые константы: -1, -1, 4294901760
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.SearchIterator$Search.endIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.CELength_, com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.StringSearch$Pattern.PCE_, com.ibm.icu.text.SearchIterator$Search.internalBreakIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean handleNextExact() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.StringSearch.handleNextCommonImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean handleNextCanonical() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.StringSearch.handleNextCommonImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean handleNextCommonImpl() {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.getOffset, com.ibm.icu.text.StringSearch$Match.<init>, com.ibm.icu.text.StringSearch.search, com.ibm.icu.text.SearchIterator$Search.setMatchedLength, com.ibm.icu.text.StringSearch.setMatchNotFound
        // Доступ к полям: com.ibm.icu.text.StringSearch.textIter_, com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.StringSearch$Match.start_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_, com.ibm.icu.text.StringSearch$Match.limit_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean handlePreviousExact() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.StringSearch.handlePreviousCommonImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean handlePreviousCanonical() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.StringSearch.handlePreviousCommonImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean handlePreviousCommonImpl() {
        // Байткод инструкций: 97
        // Числовые константы: -1
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.matchedLength, com.ibm.icu.text.StringSearch.initializePatternPCETable, com.ibm.icu.text.StringSearch.initTextProcessedIter, com.ibm.icu.text.StringSearch.setMatchNotFound, com.ibm.icu.text.StringSearch$CollationPCE.nextProcessed и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.isOverlap_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_, com.ibm.icu.text.StringSearch.pattern_, com.ibm.icu.text.StringSearch$Pattern.PCELength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final java.lang.String getString(java.text.CharacterIterator arg0, int arg1, int arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.StringBuilder.<init>, java.text.CharacterIterator.getIndex, java.text.CharacterIterator.setIndex, java.text.CharacterIterator.current, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.StringSearch$Pattern access$500(com.ibm.icu.text.StringSearch arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.StringSearch.pattern_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$600(com.ibm.icu.text.StringSearch arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.StringSearch.initTextProcessedIter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.ibm.icu.text.StringSearch$CollationPCE access$800(com.ibm.icu.text.StringSearch arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.StringSearch.textProcessedIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
