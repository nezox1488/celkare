package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RuleBasedBreakIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RuleBasedBreakIterator extends com.ibm.icu.text.BreakIterator {

    // ========== ПОЛЯ ==========
    private static final int START_STATE = 1;
    private static final int STOP_STATE = 0;
    private static final int RBBI_START = 0;
    private static final int RBBI_RUN = 1;
    private static final int RBBI_END = 2;
    private java.text.CharacterIterator fText;
    public com.ibm.icu.impl.RBBIDataWrapper fRData;
    private int fPosition;
    private int fRuleStatusIndex;
    private boolean fDone;
    private com.ibm.icu.text.RuleBasedBreakIterator$BreakCache fBreakCache;
    private int fDictionaryCharCount;
    private com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache fDictionaryCache;
    private static final java.lang.String RBBI_DEBUG_ARG = "rbbi";
    private static final boolean TRACE;
    private static final com.ibm.icu.text.UnhandledBreakEngine gUnhandledBreakEngine;
    private static final java.util.List gAllBreakEngines;
    private java.util.List fBreakEngines;
    public static final java.lang.String fDebugEnv;
    private static final int kMaxLookaheads = 8;
    private com.ibm.icu.text.RuleBasedBreakIterator$LookAheadResults fLookAheadMatches;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private RuleBasedBreakIterator() {
        // Байткод инструкций: 52
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.BreakIterator.<init>, java.text.StringCharacterIterator.<init>, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.<init>, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.<init>, com.ibm.icu.text.RuleBasedBreakIterator$LookAheadResults.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache, com.ibm.icu.text.RuleBasedBreakIterator.fDictionaryCache, com.ibm.icu.text.RuleBasedBreakIterator.fLookAheadMatches, com.ibm.icu.text.RuleBasedBreakIterator.fDictionaryCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.RuleBasedBreakIterator getInstanceFromCompiledRules(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.<init>, com.ibm.icu.impl.ICUBinary.getByteBufferFromInputStreamAndCloseStream, com.ibm.icu.impl.RBBIDataWrapper.get
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.RuleBasedBreakIterator getInstanceFromCompiledRules(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.<init>, com.ibm.icu.impl.RBBIDataWrapper.get
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public RuleBasedBreakIterator(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "RuleBasedBreakIterator rule co..."
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.<init>, java.io.ByteArrayOutputStream.<init>, com.ibm.icu.text.RuleBasedBreakIterator.compileRules, java.io.ByteArrayOutputStream.toByteArray, java.nio.ByteBuffer.wrap
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 67
        // Вызовы методов: com.ibm.icu.text.BreakIterator.clone, java.text.CharacterIterator.clone, java.util.ArrayList.<init>, com.ibm.icu.text.RuleBasedBreakIterator$LookAheadResults.<init>, java.lang.Object.getClass и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.gAllBreakEngines, com.ibm.icu.text.RuleBasedBreakIterator.fBreakEngines, com.ibm.icu.text.RuleBasedBreakIterator.fLookAheadMatches, com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: java.lang.String.equals, java.lang.Object.equals и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRData, com.ibm.icu.impl.RBBIDataWrapper.fRuleSource, com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRData, com.ibm.icu.impl.RBBIDataWrapper.fRuleSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRData, com.ibm.icu.impl.RBBIDataWrapper.fRuleSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void dump(java.io.PrintStream arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.RBBIDataWrapper.dump
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RuleBasedBreakIterator.fRData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void compileRules(java.lang.String arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.RBBIRuleBuilder.compileRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int first() {
        // Байткод инструкций: 43
        // Вызовы методов: java.text.CharacterIterator.first, java.text.CharacterIterator.getIndex, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.seek, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.populateNear, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.current
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache, com.ibm.icu.text.RuleBasedBreakIterator.$assertionsDisabled, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int last() {
        // Байткод инструкций: 40
        // Вызовы методов: java.text.CharacterIterator.getEndIndex, com.ibm.icu.text.RuleBasedBreakIterator.isBoundary, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.$assertionsDisabled, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int next(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.next, com.ibm.icu.text.RuleBasedBreakIterator.previous, com.ibm.icu.text.RuleBasedBreakIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int next() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.next
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache, com.ibm.icu.text.RuleBasedBreakIterator.fDone, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previous() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.previous
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache, com.ibm.icu.text.RuleBasedBreakIterator.fDone, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int following(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.text.CharacterIterator.getBeginIndex, com.ibm.icu.text.RuleBasedBreakIterator.first, com.ibm.icu.text.RuleBasedBreakIterator.CISetIndex32, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.following
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache, com.ibm.icu.text.RuleBasedBreakIterator.fDone, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int preceding(int arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.text.CharacterIterator.getEndIndex, com.ibm.icu.text.RuleBasedBreakIterator.last, java.text.CharacterIterator.getBeginIndex, com.ibm.icu.text.RuleBasedBreakIterator.first, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.preceding
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache, com.ibm.icu.text.RuleBasedBreakIterator.fDone, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static final void checkOffset(int arg0, java.text.CharacterIterator arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "offset out of bounds"
        // Вызовы методов: java.text.CharacterIterator.getBeginIndex, java.text.CharacterIterator.getEndIndex, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBoundary(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.checkOffset, com.ibm.icu.text.RuleBasedBreakIterator.CISetIndex32, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.seek, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.populateNear, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.current
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int current() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleStatus() {
        // Байткод инструкций: 18
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRuleStatusIndex, com.ibm.icu.text.RuleBasedBreakIterator.fRData, com.ibm.icu.impl.RBBIDataWrapper.fStatusTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleStatusVec(int[] arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRData, com.ibm.icu.impl.RBBIDataWrapper.fStatusTable, com.ibm.icu.text.RuleBasedBreakIterator.fRuleStatusIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.text.CharacterIterator getText() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setText(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.text.CharacterIterator.getBeginIndex, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.reset, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.reset, com.ibm.icu.text.RuleBasedBreakIterator.first
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fBreakCache, com.ibm.icu.text.RuleBasedBreakIterator.fDictionaryCache, com.ibm.icu.text.RuleBasedBreakIterator.fText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.LanguageBreakEngine getLanguageBreakEngine(int arg0) {
        // Байткод инструкций: 148
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.LanguageBreakEngine.handles, java.util.List.add и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fBreakEngines, com.ibm.icu.text.RuleBasedBreakIterator.gAllBreakEngines, com.ibm.icu.text.RuleBasedBreakIterator.gUnhandledBreakEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int handleNext() {
        // Байткод инструкций: 340
        // Строковые константы: "Handle Next   pos      char  s...", "            ", "            " и еще 2
        // Числовые константы: 55296, 2147483647, 2147483647, 55296, 65536 и еще 3
        // Вызовы методов: java.io.PrintStream.println, java.text.CharacterIterator.setIndex, java.text.CharacterIterator.current, com.ibm.icu.impl.CharacterIteration.nextTrail32, com.ibm.icu.impl.RBBIDataWrapper.getRowIndex и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.TRACE, java.lang.System.out, com.ibm.icu.text.RuleBasedBreakIterator.fRuleStatusIndex, com.ibm.icu.text.RuleBasedBreakIterator.fDictionaryCharCount, com.ibm.icu.text.RuleBasedBreakIterator.fText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleSafePrevious(int arg0) {
        // Байткод инструкций: 146
        // Строковые константы: "Handle Previous   pos   char  ...", "            ", "result = "
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.CISetIndex32, java.io.PrintStream.print, java.text.CharacterIterator.getIndex, java.text.CharacterIterator.getBeginIndex, com.ibm.icu.impl.CharacterIteration.previous32 и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText, com.ibm.icu.text.RuleBasedBreakIterator.fRData, com.ibm.icu.impl.RBBIDataWrapper.fTrie, com.ibm.icu.impl.RBBIDataWrapper.fRTable, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.fTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int CISetIndex32(java.text.CharacterIterator arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.text.CharacterIterator.getBeginIndex, java.text.CharacterIterator.first, java.text.CharacterIterator.getEndIndex, java.text.CharacterIterator.setIndex, java.lang.Character.isLowSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.text.CharacterIterator access$000(com.ibm.icu.text.RuleBasedBreakIterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.LanguageBreakEngine access$100(com.ibm.icu.text.RuleBasedBreakIterator arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.getLanguageBreakEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$202(com.ibm.icu.text.RuleBasedBreakIterator arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$302(com.ibm.icu.text.RuleBasedBreakIterator arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$402(com.ibm.icu.text.RuleBasedBreakIterator arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRuleStatusIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$500(com.ibm.icu.text.RuleBasedBreakIterator arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.handleSafePrevious
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$600(com.ibm.icu.text.RuleBasedBreakIterator arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.handleNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(com.ibm.icu.text.RuleBasedBreakIterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fRuleStatusIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache access$700(com.ibm.icu.text.RuleBasedBreakIterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fDictionaryCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$800(com.ibm.icu.text.RuleBasedBreakIterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator.fDictionaryCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
