package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CollationIterator {

    // ========== ПОЛЯ ==========
    protected static final long NO_CP_AND_CE32 = -4294967104;
    protected final com.ibm.icu.impl.Trie2_32 trie;
    protected final com.ibm.icu.impl.coll.CollationData data;
    private com.ibm.icu.impl.coll.CollationIterator$CEBuffer ceBuffer;
    private int cesIndex;
    private com.ibm.icu.impl.coll.CollationIterator$SkippedState skipped;
    private int numCpFwd;
    private boolean isNumeric;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CollationIterator(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.trie, com.ibm.icu.impl.coll.CollationIterator.trie, com.ibm.icu.impl.coll.CollationIterator.data, com.ibm.icu.impl.coll.CollationIterator.numCpFwd, com.ibm.icu.impl.coll.CollationIterator.isNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CollationIterator(com.ibm.icu.impl.coll.CollationData arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.trie, com.ibm.icu.impl.coll.CollationIterator.trie, com.ibm.icu.impl.coll.CollationIterator.data, com.ibm.icu.impl.coll.CollationIterator.numCpFwd, com.ibm.icu.impl.coll.CollationIterator.isNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.get и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator.cesIndex, com.ibm.icu.impl.coll.CollationIterator.numCpFwd, com.ibm.icu.impl.coll.CollationIterator.isNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract void resetToOffset(int arg0);

    public abstract int getOffset();

    public final long nextCE() {
        // Байткод инструкций: 178
        // Числовые константы: -65536, 65280, 4311744768, -65536, 65280 и еще 1
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.get, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.incLength, com.ibm.icu.impl.coll.CollationIterator.handleNextCE32, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.set и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.cesIndex, com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.CollationIterator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final int fetchCEs() {
        // Байткод инструкций: 17
        // Числовые константы: 4311744768
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.nextCE
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator.cesIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final void setCurrentCE(long arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.set
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.CollationIterator.cesIndex, com.ibm.icu.impl.coll.CollationIterator.ceBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long previousCE(com.ibm.icu.impl.coll.UVector32 arg0) {
        // Байткод инструкций: 111
        // Числовые константы: 4311744768
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.get, com.ibm.icu.impl.coll.UVector32.removeAllElements, com.ibm.icu.impl.coll.CollationIterator.getOffset, com.ibm.icu.impl.coll.CollationIterator.previousCodePoint, com.ibm.icu.impl.coll.CollationData.isUnsafeBackward и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator.data, com.ibm.icu.impl.coll.CollationIterator.isNumeric, com.ibm.icu.impl.coll.CollationData.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final int getCEsLength() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long getCE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.get
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long[] getCEs() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.getCEs
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void clearCEs() {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator.cesIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void clearCEsIfNoneRemaining() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.clearCEs
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.cesIndex, com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int nextCodePoint();

    public abstract int previousCodePoint();

    protected final void reset() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$SkippedState.clear
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator.cesIndex, com.ibm.icu.impl.coll.CollationIterator.skipped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void reset(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.<init>, com.ibm.icu.impl.coll.CollationIterator.reset
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator.isNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long handleNextCE32() {
        // Байткод инструкций: 16
        // Числовые константы: -4294967104
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.nextCodePoint, com.ibm.icu.impl.coll.CollationData.getCE32, com.ibm.icu.impl.coll.CollationIterator.makeCodePointAndCE32Pair
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long makeCodePointAndCE32Pair(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected char handleGetTrailSurrogate() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected boolean forbidSurrogateCodePoints() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void forwardNumCodePoints(int arg0);

    protected abstract void backwardNumCodePoints(int arg0);

    protected int getDataCE32(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getCE32
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getCE32FromBuilderData(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "internal program error: should..."
        // Вызовы методов: com.ibm.icu.util.ICUException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void appendCEsFromCE32(com.ibm.icu.impl.coll.CollationData arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 492
        // Строковые константы: "internal program error: should..."
        // Числовые константы: 44032, -195323
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.isSpecialCE32, com.ibm.icu.impl.coll.Collation.tagFromCE32, com.ibm.icu.util.ICUException.<init>, com.ibm.icu.impl.coll.Collation.ceFromLongPrimaryCE32, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.append и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationData.ce32s, com.ibm.icu.impl.coll.CollationData.ces, com.ibm.icu.impl.coll.CollationIterator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final boolean isSurrogate(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 55296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static final boolean isLeadSurrogate(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 55296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static final boolean isTrailSurrogate(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 56320
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final long nextCEFromCE32(com.ibm.icu.impl.coll.CollationData arg0, int arg1, int arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.appendCEsFromCE32, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.get
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.ceBuffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator.cesIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final int getCE32FromPrefix(com.ibm.icu.impl.coll.CollationData arg0, int arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.indexFromCE32, com.ibm.icu.impl.coll.CollationData.getCE32FromContexts, com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.impl.coll.CollationIterator.previousCodePoint, com.ibm.icu.util.CharsTrie.nextForCodePoint
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.contexts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int nextSkippedCodePoint() {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$SkippedState.hasNext, com.ibm.icu.impl.coll.CollationIterator$SkippedState.next, com.ibm.icu.impl.coll.CollationIterator.nextCodePoint, com.ibm.icu.impl.coll.CollationIterator$SkippedState.isEmpty, com.ibm.icu.impl.coll.CollationIterator$SkippedState.incBeyond
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.skipped, com.ibm.icu.impl.coll.CollationIterator.numCpFwd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void backwardNumSkipped(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$SkippedState.isEmpty, com.ibm.icu.impl.coll.CollationIterator$SkippedState.backwardNumCodePoints, com.ibm.icu.impl.coll.CollationIterator.backwardNumCodePoints
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.skipped, com.ibm.icu.impl.coll.CollationIterator.numCpFwd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final int nextCE32FromContraction(com.ibm.icu.impl.coll.CollationData arg0, int arg1, java.lang.CharSequence arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 130
        // Вызовы методов: com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.impl.coll.CollationIterator$SkippedState.isEmpty, com.ibm.icu.impl.coll.CollationIterator$SkippedState.saveTrieState, com.ibm.icu.util.CharsTrie.firstForCodePoint, com.ibm.icu.util.BytesTrie$Result.hasValue и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.skipped, com.ibm.icu.util.BytesTrie$Result.NO_MATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int nextCE32FromDiscontiguousContraction(com.ibm.icu.impl.coll.CollationData arg0, com.ibm.icu.util.CharsTrie arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 238
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getFCD16, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationIterator.nextSkippedCodePoint, com.ibm.icu.impl.coll.CollationIterator.backwardNumSkipped, com.ibm.icu.impl.coll.CollationIterator$SkippedState.isEmpty и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.CollationIterator.skipped, com.ibm.icu.impl.coll.CollationIterator.data, com.ibm.icu.impl.coll.CollationData.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final long previousCEUnsafe(int arg0, com.ibm.icu.impl.coll.UVector32 arg1) {
        // Байткод инструкций: 142
        // Числовые константы: 4311744768
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.previousCodePoint, com.ibm.icu.impl.coll.CollationData.isUnsafeBackward, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationIterator.getOffset, com.ibm.icu.impl.coll.CollationIterator.nextCE и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.data, com.ibm.icu.impl.coll.CollationIterator.isNumeric, com.ibm.icu.impl.coll.CollationIterator.numCpFwd, com.ibm.icu.impl.coll.CollationIterator.cesIndex, com.ibm.icu.impl.coll.CollationIterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final void appendNumericCEs(int arg0, boolean arg1) {
        // Байткод инструкций: 150
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.coll.Collation.digitFromCE32, java.lang.StringBuilder.append, com.ibm.icu.impl.coll.CollationIterator.nextCodePoint, com.ibm.icu.impl.coll.CollationData.getCE32 и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.numCpFwd, com.ibm.icu.impl.coll.CollationIterator.data, com.ibm.icu.impl.coll.CollationData.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void appendNumericSegmentCEs(java.lang.CharSequence arg0) {
        // Байткод инструкций: 328
        // Вызовы методов: java.lang.CharSequence.length, java.lang.AssertionError.<init>, java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.Collation.makeCE, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.append и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.CollationIterator.data, com.ibm.icu.impl.coll.CollationData.numericPrimary, com.ibm.icu.impl.coll.CollationIterator.ceBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
