package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CollationElementIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationElementIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.coll.CollationIterator iter_;
    private com.ibm.icu.text.RuleBasedCollator rbc_;
    private int otherHalf_;
    private byte dir_;
    private com.ibm.icu.impl.coll.UVector32 offsets_;
    private java.lang.String string_;
    public static final int NULLORDER = -1;
    public static final int IGNORABLE = 0;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static final int primaryOrder(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int secondaryOrder(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int tertiaryOrder(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getFirstHalf(long arg0, int arg1) {
        // Байткод инструкций: 17
        // Числовые константы: -65536, 65280
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getSecondHalf(long arg0, int arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 65280
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final boolean ceNeedsTwoParts(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 281470698455103
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private CollationElementIterator(com.ibm.icu.text.RuleBasedCollator arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.iter_, com.ibm.icu.text.CollationElementIterator.rbc_, com.ibm.icu.text.CollationElementIterator.otherHalf_, com.ibm.icu.text.CollationElementIterator.dir_, com.ibm.icu.text.CollationElementIterator.offsets_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CollationElementIterator(java.lang.String arg0, com.ibm.icu.text.RuleBasedCollator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.<init>, com.ibm.icu.text.CollationElementIterator.setText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CollationElementIterator(java.text.CharacterIterator arg0, com.ibm.icu.text.RuleBasedCollator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.<init>, com.ibm.icu.text.CollationElementIterator.setText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CollationElementIterator(com.ibm.icu.text.UCharacterIterator arg0, com.ibm.icu.text.RuleBasedCollator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.<init>, com.ibm.icu.text.CollationElementIterator.setText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.impl.coll.UVector32.isEmpty, com.ibm.icu.impl.coll.CollationIterator.getCEsLength, com.ibm.icu.impl.coll.UVector32.size, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.UVector32.elementAti
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.dir_, com.ibm.icu.text.CollationElementIterator.offsets_, com.ibm.icu.text.CollationElementIterator.iter_, com.ibm.icu.text.CollationElementIterator.otherHalf_, com.ibm.icu.text.CollationElementIterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int next() {
        // Байткод инструкций: 78
        // Строковые константы: "Illegal change of direction"
        // Числовые константы: 4311744768
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.ibm.icu.impl.coll.CollationIterator.clearCEsIfNoneRemaining, com.ibm.icu.impl.coll.CollationIterator.nextCE, com.ibm.icu.text.CollationElementIterator.getFirstHalf, com.ibm.icu.text.CollationElementIterator.getSecondHalf и другие...
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.dir_, com.ibm.icu.text.CollationElementIterator.otherHalf_, com.ibm.icu.text.CollationElementIterator.iter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previous() {
        // Байткод инструкций: 120
        // Строковые константы: "Illegal change of direction"
        // Числовые константы: 4311744768
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.coll.CollationIterator.resetToOffset, java.lang.IllegalStateException.<init>, com.ibm.icu.impl.coll.UVector32.<init>, com.ibm.icu.impl.coll.CollationIterator.getCEsLength и другие...
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.dir_, com.ibm.icu.text.CollationElementIterator.otherHalf_, com.ibm.icu.text.CollationElementIterator.iter_, com.ibm.icu.text.CollationElementIterator.string_, com.ibm.icu.text.CollationElementIterator.offsets_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.resetToOffset
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.iter_, com.ibm.icu.text.CollationElementIterator.otherHalf_, com.ibm.icu.text.CollationElementIterator.dir_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOffset(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.RuleBasedCollator.isUnsafe, java.lang.Character.isHighSurrogate, java.lang.String.codePointAt и другие...
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.string_, com.ibm.icu.text.CollationElementIterator.rbc_, com.ibm.icu.text.CollationElementIterator.iter_, com.ibm.icu.text.CollationElementIterator.otherHalf_, com.ibm.icu.text.CollationElementIterator.dir_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(java.lang.String arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.isNumeric, com.ibm.icu.impl.coll.CollationSettings.dontCheckFCD, com.ibm.icu.impl.coll.UTF16CollationIterator.<init>, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.string_, com.ibm.icu.text.CollationElementIterator.rbc_, com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.text.CollationElementIterator.iter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(com.ibm.icu.text.UCharacterIterator arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getText, com.ibm.icu.text.UCharacterIterator.clone, com.ibm.icu.text.CollationElementIterator.setText, com.ibm.icu.text.UCharacterIterator.setToStart, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly и другие...
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.string_, com.ibm.icu.text.CollationElementIterator.rbc_, com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.text.CollationElementIterator.iter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.impl.CharacterIteratorWrapper.<init>, com.ibm.icu.text.UCharacterIterator.setToStart, com.ibm.icu.text.UCharacterIterator.getText, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.isNumeric и другие...
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.string_, com.ibm.icu.text.CollationElementIterator.rbc_, com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.text.CollationElementIterator.iter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static final java.util.Map computeMaxExpansions(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.HashMap.<init>, com.ibm.icu.text.CollationElementIterator$MaxExpSink.<init>, com.ibm.icu.impl.coll.ContractionsAndExpansions.<init>, com.ibm.icu.impl.coll.ContractionsAndExpansions.forData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxExpansion(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.getMaxExpansion
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.rbc_, com.ibm.icu.text.RuleBasedCollator.tailoring, com.ibm.icu.impl.coll.CollationTailoring.maxExpansions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getMaxExpansion(java.util.Map arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte normalizeDir() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.dir_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.equals, com.ibm.icu.text.CollationElementIterator.normalizeDir, java.lang.String.equals, com.ibm.icu.impl.coll.CollationIterator.equals
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.rbc_, com.ibm.icu.text.CollationElementIterator.otherHalf_, com.ibm.icu.text.CollationElementIterator.string_, com.ibm.icu.text.CollationElementIterator.iter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.RuleBasedCollator getRuleBasedCollator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CollationElementIterator.rbc_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.ceNeedsTwoParts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$100(long arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.getSecondHalf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(long arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.getFirstHalf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
