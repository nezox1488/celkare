package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/DoubleMetaphone.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DoubleMetaphone implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String VOWELS = "AEIOUY";
    private static final java.lang.String[] SILENT_START;
    private static final java.lang.String[] L_R_N_M_B_H_F_V_W_SPACE;
    private static final java.lang.String[] ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER;
    private static final java.lang.String[] L_T_K_S_N_M_B_Z;
    private int maxCodeLen;

    // ========== МЕТОДЫ ==========

    public DoubleMetaphone() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.language.DoubleMetaphone.maxCodeLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String doubleMetaphone(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.doubleMetaphone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String doubleMetaphone(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 344
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.cleanInput, org.apache.commons.codec.language.DoubleMetaphone.isSlavoGermanic, org.apache.commons.codec.language.DoubleMetaphone.isSilentStart, org.apache.commons.codec.language.DoubleMetaphone.getMaxCodeLen, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 14
        // Строковые константы: "DoubleMetaphone encode paramet..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.language.DoubleMetaphone.doubleMetaphone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.doubleMetaphone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDoubleMetaphoneEqual(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.isDoubleMetaphoneEqual
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDoubleMetaphoneEqual(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.doubleMetaphone, org.apache.commons.codec.binary.StringUtils.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMaxCodeLen() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.DoubleMetaphone.maxCodeLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxCodeLen(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.codec.language.DoubleMetaphone.maxCodeLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int handleAEIOUY(org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleC(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 275
        // Строковые константы: "CAESAR", "CH", "CZ" и еще 20
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.conditionC0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone.handleCH, org.apache.commons.codec.language.DoubleMetaphone.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleCC(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 83
        // Строковые константы: "I", "E", "H" и еще 4
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleCH(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 80
        // Строковые константы: "CHAE", "MC"
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.conditionCH0, org.apache.commons.codec.language.DoubleMetaphone.conditionCH1 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleD(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "DG", "I", "E" и еще 4
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleG(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 342
        // Строковые константы: "KN", "N", "EY" и еще 24
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.handleGH, org.apache.commons.codec.language.DoubleMetaphone.isVowel, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.contains и другие...
        // Доступ к полям: org.apache.commons.codec.language.DoubleMetaphone.ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleGH(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 176
        // Строковые константы: "B", "H", "D" и еще 10
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.isVowel, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleH(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.isVowel, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleJ(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 176
        // Строковые константы: "JOSE", "SAN ", "SAN " и еще 4
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone.charAt, java.lang.String.length, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.isVowel и другие...
        // Доступ к полям: org.apache.commons.codec.language.DoubleMetaphone.L_T_K_S_N_M_B_Z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleL(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.conditionL0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.appendPrimary, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleP(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "P", "B"
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleR(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 65
        // Строковые константы: "IE", "ME", "MA"
        // Вызовы методов: java.lang.String.length, org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.appendAlternate, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleS(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 282
        // Строковые константы: "ISL", "YSL", "SUGAR" и еще 19
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.handleSC, java.lang.String.length, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.appendAlternate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleSC(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 129
        // Строковые константы: "OO", "ER", "EN" и еще 12
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.isVowel и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleT(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 151
        // Строковые константы: "TION", "TIA", "TCH" и еще 9
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleW(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 147
        // Строковые константы: "WR", "WH", "EWSKI" и еще 8
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.isVowel, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleX(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2) {
        // Байткод инструкций: 83
        // Строковые константы: "IAU", "EAU", "AU" и еще 4
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, java.lang.String.length, org.apache.commons.codec.language.DoubleMetaphone.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleZ(java.lang.String arg0, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 79
        // Строковые константы: "ZO", "ZI", "ZA" и еще 2
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone$DoubleMetaphoneResult.append, org.apache.commons.codec.language.DoubleMetaphone.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean conditionC0(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 86
        // Строковые константы: "CHIA", "ACH", "BACHER" и еще 1
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.isVowel и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean conditionCH0(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "HARAC", "HARIS", "HOR" и еще 4
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean conditionCH1(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 115
        // Строковые константы: "VAN ", "VON ", "SCH" и еще 9
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.contains, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.codec.language.DoubleMetaphone.L_R_N_M_B_H_F_V_W_SPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean conditionL0(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 85
        // Строковые константы: "ILLO", "ILLA", "ALLE" и еще 5
        // Вызовы методов: java.lang.String.length, org.apache.commons.codec.language.DoubleMetaphone.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean conditionM0(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "UMB", "ER"
        // Вызовы методов: org.apache.commons.codec.language.DoubleMetaphone.charAt, org.apache.commons.codec.language.DoubleMetaphone.contains, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSlavoGermanic(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "CZ", "WITZ"
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isVowel(char arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "AEIOUY"
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSilentStart(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: org.apache.commons.codec.language.DoubleMetaphone.SILENT_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String cleanInput(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.String.trim, java.lang.String.length, java.lang.String.toUpperCase
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected char charAt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected static boolean contains(java.lang.String arg0, int arg1, int arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.String.length, java.lang.String.substring, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
