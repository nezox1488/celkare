package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/BytesTrie.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class BytesTrie implements java.lang.Cloneable, java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private static com.ibm.icu.util.BytesTrie$Result[] valueResults_;
    static final int kMaxBranchLinearSubNodeLength = 5;
    static final int kMinLinearMatch = 16;
    static final int kMaxLinearMatchLength = 16;
    static final int kMinValueLead = 32;
    private static final int kValueIsFinal = 1;
    static final int kMinOneByteValueLead = 16;
    static final int kMaxOneByteValue = 64;
    static final int kMinTwoByteValueLead = 81;
    static final int kMaxTwoByteValue = 6911;
    static final int kMinThreeByteValueLead = 108;
    static final int kFourByteValueLead = 126;
    static final int kMaxThreeByteValue = 1179647;
    static final int kFiveByteValueLead = 127;
    static final int kMaxOneByteDelta = 191;
    static final int kMinTwoByteDeltaLead = 192;
    static final int kMinThreeByteDeltaLead = 240;
    static final int kFourByteDeltaLead = 254;
    static final int kFiveByteDeltaLead = 255;
    static final int kMaxTwoByteDelta = 12287;
    static final int kMaxThreeByteDelta = 917503;
    private byte[] bytes_;
    private int root_;
    private int pos_;
    private int remainingMatchLength_;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public BytesTrie(byte[] arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.root_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BytesTrie(com.ibm.icu.util.BytesTrie arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.root_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.BytesTrie clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie reset() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.util.BytesTrie.root_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getState64() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.pos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.ibm.icu.util.BytesTrie resetToState64(long arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.pos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie saveState(com.ibm.icu.util.BytesTrie$State arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.BytesTrie$State.access$002, com.ibm.icu.util.BytesTrie$State.access$102, com.ibm.icu.util.BytesTrie$State.access$202, com.ibm.icu.util.BytesTrie$State.access$302
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.root_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie resetToState(com.ibm.icu.util.BytesTrie$State arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "incompatible trie state"
        // Вызовы методов: com.ibm.icu.util.BytesTrie$State.access$000, com.ibm.icu.util.BytesTrie$State.access$100, com.ibm.icu.util.BytesTrie$State.access$200, com.ibm.icu.util.BytesTrie$State.access$300, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.root_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result current() {
        // Байткод инструкций: 31
        // Доступ к полям: com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie$Result.NO_MATCH, com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.valueResults_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result first(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.BytesTrie.nextImpl
        // Доступ к полям: com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.root_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result next(int arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: com.ibm.icu.util.BytesTrie.stop, com.ibm.icu.util.BytesTrie.nextImpl и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie$Result.NO_MATCH, com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.valueResults_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result next(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 180
        // Вызовы методов: com.ibm.icu.util.BytesTrie.current, com.ibm.icu.util.BytesTrie.stop, com.ibm.icu.util.BytesTrie.branchNext, com.ibm.icu.util.BytesTrie.skipValue, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie$Result.NO_MATCH, com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.valueResults_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getValue() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.BytesTrie.readValue
        // Доступ к полям: com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getUniqueValue() {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.BytesTrie.findUniqueValue
        // Доступ к полям: com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getNextBytes(java.lang.Appendable arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: com.ibm.icu.util.BytesTrie.append, com.ibm.icu.util.BytesTrie.skipValue, java.lang.AssertionError.<init>, com.ibm.icu.util.BytesTrie.getNextBranchBytes и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.util.BytesTrie$Iterator iterator() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Iterator.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Iterator iterator(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Iterator.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.BytesTrie$Iterator iterator(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Iterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void stop() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.util.BytesTrie.pos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int readValue(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 121
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int skipValue(int arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int skipValue(byte[] arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.BytesTrie.skipValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int jumpByDelta(byte[] arg0, int arg1) {
        // Байткод инструкций: 130
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int skipDelta(byte[] arg0, int arg1) {
        // Байткод инструкций: 33
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.ibm.icu.util.BytesTrie$Result branchNext(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 298
        // Вызовы методов: com.ibm.icu.util.BytesTrie.jumpByDelta, com.ibm.icu.util.BytesTrie.skipDelta, java.lang.AssertionError.<init>, com.ibm.icu.util.BytesTrie.skipValue, com.ibm.icu.util.BytesTrie.stop и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.$assertionsDisabled, com.ibm.icu.util.BytesTrie$Result.FINAL_VALUE, com.ibm.icu.util.BytesTrie.valueResults_, com.ibm.icu.util.BytesTrie$Result.NO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.BytesTrie$Result nextImpl(int arg0, int arg1) {
        // Байткод инструкций: 96
        // Вызовы методов: com.ibm.icu.util.BytesTrie.branchNext, com.ibm.icu.util.BytesTrie.skipValue, java.lang.AssertionError.<init>, com.ibm.icu.util.BytesTrie.stop и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie.bytes_, com.ibm.icu.util.BytesTrie.remainingMatchLength_, com.ibm.icu.util.BytesTrie.pos_, com.ibm.icu.util.BytesTrie.valueResults_, com.ibm.icu.util.BytesTrie$Result.NO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long findUniqueValueFromBranch(byte[] arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 116
        // Числовые константы: 8589934591
        // Вызовы методов: com.ibm.icu.util.BytesTrie.jumpByDelta, com.ibm.icu.util.BytesTrie.findUniqueValueFromBranch, com.ibm.icu.util.BytesTrie.skipDelta, com.ibm.icu.util.BytesTrie.readValue, com.ibm.icu.util.BytesTrie.skipValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long findUniqueValue(byte[] arg0, int arg1, long arg2) {
        // Байткод инструкций: 105
        // Вызовы методов: com.ibm.icu.util.BytesTrie.findUniqueValueFromBranch, com.ibm.icu.util.BytesTrie.readValue, com.ibm.icu.util.BytesTrie.skipValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void getNextBranchBytes(byte[] arg0, int arg1, int arg2, java.lang.Appendable arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.util.BytesTrie.jumpByDelta, com.ibm.icu.util.BytesTrie.getNextBranchBytes, com.ibm.icu.util.BytesTrie.skipDelta, com.ibm.icu.util.BytesTrie.append, com.ibm.icu.util.BytesTrie.skipValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void append(java.lang.Appendable arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.BytesTrie.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.BytesTrie.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$900(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.BytesTrie.readValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1100(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BytesTrie.skipValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1200(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BytesTrie.skipDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1300(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BytesTrie.jumpByDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
