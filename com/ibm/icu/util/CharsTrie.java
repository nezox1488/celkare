package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CharsTrie.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CharsTrie implements java.lang.Cloneable, java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private static com.ibm.icu.util.BytesTrie$Result[] valueResults_;
    static final int kMaxBranchLinearSubNodeLength = 5;
    static final int kMinLinearMatch = 48;
    static final int kMaxLinearMatchLength = 16;
    static final int kMinValueLead = 64;
    static final int kNodeTypeMask = 63;
    static final int kValueIsFinal = 32768;
    static final int kMaxOneUnitValue = 16383;
    static final int kMinTwoUnitValueLead = 16384;
    static final int kThreeUnitValueLead = 32767;
    static final int kMaxTwoUnitValue = 1073676287;
    static final int kMaxOneUnitNodeValue = 255;
    static final int kMinTwoUnitNodeValueLead = 16448;
    static final int kThreeUnitNodeValueLead = 32704;
    static final int kMaxTwoUnitNodeValue = 16646143;
    static final int kMaxOneUnitDelta = 64511;
    static final int kMinTwoUnitDeltaLead = 64512;
    static final int kThreeUnitDeltaLead = 65535;
    static final int kMaxTwoUnitDelta = 67043327;
    private java.lang.CharSequence chars_;
    private int root_;
    private int pos_;
    private int remainingMatchLength_;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CharsTrie(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.root_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharsTrie(com.ibm.icu.util.CharsTrie arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.root_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.CharsTrie clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CharsTrie reset() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.util.CharsTrie.root_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getState64() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.pos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.ibm.icu.util.CharsTrie resetToState64(long arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.pos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CharsTrie saveState(com.ibm.icu.util.CharsTrie$State arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.CharsTrie$State.access$002, com.ibm.icu.util.CharsTrie$State.access$102, com.ibm.icu.util.CharsTrie$State.access$202, com.ibm.icu.util.CharsTrie$State.access$302
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.root_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CharsTrie resetToState(com.ibm.icu.util.CharsTrie$State arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "incompatible trie state"
        // Вызовы методов: com.ibm.icu.util.CharsTrie$State.access$000, com.ibm.icu.util.CharsTrie$State.access$100, com.ibm.icu.util.CharsTrie$State.access$200, com.ibm.icu.util.CharsTrie$State.access$300, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.root_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result current() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.BytesTrie$Result.NO_MATCH, com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.valueResults_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result first(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.CharsTrie.nextImpl
        // Доступ к полям: com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.root_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result firstForCodePoint(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.util.CharsTrie.first, com.ibm.icu.text.UTF16.getLeadSurrogate, com.ibm.icu.util.BytesTrie$Result.hasNext, com.ibm.icu.text.UTF16.getTrailSurrogate, com.ibm.icu.util.CharsTrie.next
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Result.NO_MATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result next(int arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.stop, com.ibm.icu.util.CharsTrie.nextImpl и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.BytesTrie$Result.NO_MATCH, com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.valueResults_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result nextForCodePoint(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.util.CharsTrie.next, com.ibm.icu.text.UTF16.getLeadSurrogate, com.ibm.icu.util.BytesTrie$Result.hasNext, com.ibm.icu.text.UTF16.getTrailSurrogate
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Result.NO_MATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie$Result next(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 170
        // Числовые константы: 32768
        // Вызовы методов: com.ibm.icu.util.CharsTrie.current, java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.stop, com.ibm.icu.util.CharsTrie.branchNext, com.ibm.icu.util.CharsTrie.skipNodeValue и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.BytesTrie$Result.NO_MATCH, com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.valueResults_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getValue() {
        // Байткод инструкций: 39
        // Числовые константы: 32768
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.AssertionError.<init>, com.ibm.icu.util.CharsTrie.readValue, com.ibm.icu.util.CharsTrie.readNodeValue
        // Доступ к полям: com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getUniqueValue() {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.CharsTrie.findUniqueValue
        // Доступ к полям: com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getNextChars(java.lang.Appendable arg0) {
        // Байткод инструкций: 75
        // Числовые константы: 32768
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.append, com.ibm.icu.util.CharsTrie.skipNodeValue, com.ibm.icu.util.CharsTrie.getNextBranchChars и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.chars_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.util.CharsTrie$Iterator iterator() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.CharsTrie$Iterator.<init>
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CharsTrie$Iterator iterator(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.CharsTrie$Iterator.<init>
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.remainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.CharsTrie$Iterator iterator(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.CharsTrie$Iterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void stop() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.util.CharsTrie.pos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int readValue(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int skipValue(int arg0, int arg1) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int skipValue(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.skipValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int readNodeValue(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 57
        // Числовые константы: 32768
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.CharSequence.charAt и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int skipNodeValue(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Числовые константы: 32768
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.util.CharsTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int jumpByDelta(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 64512, 65535, 64512
        // Вызовы методов: java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int skipDelta(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 18
        // Числовые константы: 64512, 65535
        // Вызовы методов: java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.ibm.icu.util.BytesTrie$Result branchNext(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 177
        // Числовые константы: 32768
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.jumpByDelta, com.ibm.icu.util.CharsTrie.skipDelta, com.ibm.icu.util.CharsTrie.skipValue, com.ibm.icu.util.CharsTrie.stop и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.BytesTrie$Result.FINAL_VALUE, com.ibm.icu.util.CharsTrie.valueResults_, com.ibm.icu.util.BytesTrie$Result.NO_VALUE, com.ibm.icu.util.CharsTrie.pos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.BytesTrie$Result nextImpl(int arg0, int arg1) {
        // Байткод инструкций: 79
        // Числовые константы: 32768
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.branchNext, com.ibm.icu.util.CharsTrie.skipNodeValue, com.ibm.icu.util.CharsTrie.stop и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie.chars_, com.ibm.icu.util.CharsTrie.remainingMatchLength_, com.ibm.icu.util.CharsTrie.pos_, com.ibm.icu.util.CharsTrie.valueResults_, com.ibm.icu.util.BytesTrie$Result.NO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long findUniqueValueFromBranch(java.lang.CharSequence arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 116
        // Числовые константы: 32768, 8589934591
        // Вызовы методов: com.ibm.icu.util.CharsTrie.jumpByDelta, com.ibm.icu.util.CharsTrie.findUniqueValueFromBranch, com.ibm.icu.util.CharsTrie.skipDelta, java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.readValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long findUniqueValue(java.lang.CharSequence arg0, int arg1, long arg2) {
        // Байткод инструкций: 124
        // Числовые константы: 32768
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.findUniqueValueFromBranch, com.ibm.icu.util.CharsTrie.readValue, com.ibm.icu.util.CharsTrie.readNodeValue, com.ibm.icu.util.CharsTrie.skipNodeValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void getNextBranchChars(java.lang.CharSequence arg0, int arg1, int arg2, java.lang.Appendable arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: com.ibm.icu.util.CharsTrie.jumpByDelta, com.ibm.icu.util.CharsTrie.getNextBranchChars, com.ibm.icu.util.CharsTrie.skipDelta, java.lang.CharSequence.charAt, com.ibm.icu.util.CharsTrie.append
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
        // Вызовы методов: com.ibm.icu.util.CharsTrie.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.CharsTrie.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$500(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CharsTrie.skipNodeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$600(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.CharsTrie.readValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$700(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.CharsTrie.readNodeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$800(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CharsTrie.skipDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$900(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CharsTrie.jumpByDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1000(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CharsTrie.skipValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
