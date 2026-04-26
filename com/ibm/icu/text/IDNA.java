package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/IDNA.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class IDNA {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT = 0;
    public static final int ALLOW_UNASSIGNED = 1;
    public static final int USE_STD3_RULES = 2;
    public static final int CHECK_BIDI = 4;
    public static final int CHECK_CONTEXTJ = 8;
    public static final int NONTRANSITIONAL_TO_ASCII = 16;
    public static final int NONTRANSITIONAL_TO_UNICODE = 32;
    public static final int CHECK_CONTEXTO = 64;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.IDNA getUTS46Instance(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UTS46.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.StringBuilder labelToASCII(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2);

    public abstract java.lang.StringBuilder labelToUnicode(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2);

    public abstract java.lang.StringBuilder nameToASCII(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2);

    public abstract java.lang.StringBuilder nameToUnicode(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2);

    protected static void resetInfo(com.ibm.icu.text.IDNA$Info arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static boolean hasCertainErrors(com.ibm.icu.text.IDNA$Info arg0, java.util.EnumSet arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$100, java.util.EnumSet.isEmpty, java.util.Collections.disjoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static boolean hasCertainLabelErrors(com.ibm.icu.text.IDNA$Info arg0, java.util.EnumSet arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$200, java.util.EnumSet.isEmpty, java.util.Collections.disjoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static void addLabelError(com.ibm.icu.text.IDNA$Info arg0, com.ibm.icu.text.IDNA$Error arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$200, java.util.EnumSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void promoteAndResetLabelErrors(com.ibm.icu.text.IDNA$Info arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$200, java.util.EnumSet.isEmpty, com.ibm.icu.text.IDNA$Info.access$100, java.util.EnumSet.addAll, java.util.EnumSet.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void addError(com.ibm.icu.text.IDNA$Info arg0, com.ibm.icu.text.IDNA$Error arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$100, java.util.EnumSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void setTransitionalDifferent(com.ibm.icu.text.IDNA$Info arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$302
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void setBiDi(com.ibm.icu.text.IDNA$Info arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$402
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static boolean isBiDi(com.ibm.icu.text.IDNA$Info arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$400
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static void setNotOkBiDi(com.ibm.icu.text.IDNA$Info arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$502
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static boolean isOkBiDi(com.ibm.icu.text.IDNA$Info arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.IDNA$Info.access$500
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected IDNA() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.StringBuffer convertToASCII(java.lang.String arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.IDNA.convertToASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertToASCII(java.lang.StringBuffer arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.IDNA.convertToASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertToASCII(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.IDNA2003.convertToASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToASCII(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getText, com.ibm.icu.text.IDNA.convertIDNToASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToASCII(java.lang.StringBuffer arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuffer.toString, com.ibm.icu.text.IDNA.convertIDNToASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToASCII(java.lang.String arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.IDNA2003.convertIDNToASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertToUnicode(java.lang.String arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.IDNA.convertToUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertToUnicode(java.lang.StringBuffer arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.IDNA.convertToUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertToUnicode(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.IDNA2003.convertToUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToUnicode(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getText, com.ibm.icu.text.IDNA.convertIDNToUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToUnicode(java.lang.StringBuffer arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuffer.toString, com.ibm.icu.text.IDNA.convertIDNToUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToUnicode(java.lang.String arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.IDNA2003.convertIDNToUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int compare(java.lang.StringBuffer arg0, java.lang.StringBuffer arg1, int arg2) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 18
        // Строковые константы: "One of the source buffers is n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuffer.toString, com.ibm.icu.impl.IDNA2003.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(java.lang.String arg0, java.lang.String arg1, int arg2) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 16
        // Строковые константы: "One of the source buffers is n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.IDNA2003.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(com.ibm.icu.text.UCharacterIterator arg0, com.ibm.icu.text.UCharacterIterator arg1, int arg2) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 18
        // Строковые константы: "One of the source buffers is n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.UCharacterIterator.getText, com.ibm.icu.impl.IDNA2003.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
