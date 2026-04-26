package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SpoofChecker.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SpoofChecker {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.text.UnicodeSet INCLUSION;
    public static final com.ibm.icu.text.UnicodeSet RECOMMENDED;
    public static final int SINGLE_SCRIPT_CONFUSABLE = 1;
    public static final int MIXED_SCRIPT_CONFUSABLE = 2;
    public static final int WHOLE_SCRIPT_CONFUSABLE = 4;
    public static final int CONFUSABLE = 7;
    public static final int ANY_CASE = 8;
    public static final int RESTRICTION_LEVEL = 16;
    public static final int SINGLE_SCRIPT = 16;
    public static final int INVISIBLE = 32;
    public static final int CHAR_LIMIT = 64;
    public static final int MIXED_NUMBERS = 128;
    public static final int HIDDEN_OVERLAY = 256;
    public static final int ALL_CHECKS = -1;
    static final com.ibm.icu.text.UnicodeSet ASCII;
    private int fChecks;
    private com.ibm.icu.text.SpoofChecker$SpoofData fSpoofData;
    private java.util.Set fAllowedLocales;
    private com.ibm.icu.text.UnicodeSet fAllowedCharsSet;
    private com.ibm.icu.text.SpoofChecker$RestrictionLevel fRestrictionLevel;
    private static com.ibm.icu.text.Normalizer2 nfdNormalizer;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private SpoofChecker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.SpoofChecker$RestrictionLevel getRestrictionLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getChecks() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set getAllowedLocales() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getAllowedJavaLocales() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Set.size, java.util.HashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getAllowedChars() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedCharsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean failsChecks(java.lang.String arg0, com.ibm.icu.text.SpoofChecker$CheckResult arg1) {
        // Байткод инструкций: 216
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.SpoofChecker.getRestrictionLevel, com.ibm.icu.text.SpoofChecker$RestrictionLevel.compareTo, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.SpoofChecker.getNumerics и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$CheckResult.position, com.ibm.icu.text.SpoofChecker$CheckResult.numerics, com.ibm.icu.text.SpoofChecker$CheckResult.restrictionLevel, com.ibm.icu.text.SpoofChecker.fChecks, com.ibm.icu.text.SpoofChecker.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean failsChecks(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.SpoofChecker.failsChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int areConfusable(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "No confusable checks are enabl..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.SpoofChecker.getSkeleton, java.lang.String.equals, com.ibm.icu.text.SpoofChecker$ScriptSet.<init>, com.ibm.icu.text.SpoofChecker.getResolvedScriptSet и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getSkeleton(java.lang.CharSequence arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.Normalizer2.normalize, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.Character.codePointAt, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.nfdNormalizer, com.ibm.icu.text.SpoofChecker.fSpoofData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSkeleton(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SpoofChecker.getSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData.equals, java.util.Set.equals, com.ibm.icu.text.UnicodeSet.equals и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fSpoofData, com.ibm.icu.text.SpoofChecker.fChecks, com.ibm.icu.text.SpoofChecker.fAllowedLocales, com.ibm.icu.text.SpoofChecker.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData.hashCode, java.util.Set.hashCode, com.ibm.icu.text.UnicodeSet.hashCode, com.ibm.icu.text.SpoofChecker$RestrictionLevel.ordinal
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fChecks, com.ibm.icu.text.SpoofChecker.fSpoofData, com.ibm.icu.text.SpoofChecker.fAllowedLocales, com.ibm.icu.text.SpoofChecker.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void getAugmentedScriptSet(int arg0, com.ibm.icu.text.SpoofChecker$ScriptSet arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$ScriptSet.clear, com.ibm.icu.lang.UScript.getScriptExtensions, com.ibm.icu.text.SpoofChecker$ScriptSet.get, com.ibm.icu.text.SpoofChecker$ScriptSet.set, com.ibm.icu.text.SpoofChecker$ScriptSet.setAll и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getResolvedScriptSet(java.lang.CharSequence arg0, com.ibm.icu.text.SpoofChecker$ScriptSet arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.SpoofChecker.getResolvedScriptSetWithout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getResolvedScriptSetWithout(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.SpoofChecker$ScriptSet arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$ScriptSet.setAll, com.ibm.icu.text.SpoofChecker$ScriptSet.<init>, java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.Character.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getNumerics(java.lang.String arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clear, java.lang.String.length, java.lang.Character.codePointAt, java.lang.Character.charCount, com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.SpoofChecker$RestrictionLevel getRestrictionLevel(java.lang.String arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.containsAll, com.ibm.icu.text.SpoofChecker$ScriptSet.<init>, com.ibm.icu.text.SpoofChecker.getResolvedScriptSet, com.ibm.icu.text.SpoofChecker$ScriptSet.isEmpty, com.ibm.icu.text.SpoofChecker.getResolvedScriptSetWithout и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker$RestrictionLevel.UNRESTRICTIVE, com.ibm.icu.text.SpoofChecker.ASCII, com.ibm.icu.text.SpoofChecker$RestrictionLevel.ASCII, com.ibm.icu.text.SpoofChecker$RestrictionLevel.SINGLE_SCRIPT_RESTRICTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int findHiddenOverlay(java.lang.String arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.codePointAt, com.ibm.icu.lang.UCharacter.getCombiningClass, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isIllegalCombiningDotLeadCharacterNoLookup(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.lang.UCharacter.hasBinaryProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isIllegalCombiningDotLeadCharacter(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.SpoofChecker.isIllegalCombiningDotLeadCharacterNoLookup, java.lang.StringBuilder.setLength, com.ibm.icu.text.SpoofChecker$SpoofData.confusableLookup, java.lang.StringBuilder.length, com.ibm.icu.lang.UCharacter.codePointBefore
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fSpoofData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$000(com.ibm.icu.text.SpoofChecker arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.ibm.icu.text.SpoofChecker$SpoofData access$100(com.ibm.icu.text.SpoofChecker arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fSpoofData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.UnicodeSet access$200(com.ibm.icu.text.SpoofChecker arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedCharsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set access$300(com.ibm.icu.text.SpoofChecker arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.SpoofChecker$RestrictionLevel access$400(com.ibm.icu.text.SpoofChecker arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    SpoofChecker(com.ibm.icu.text.SpoofChecker$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.SpoofChecker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$002(com.ibm.icu.text.SpoofChecker arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.ibm.icu.text.SpoofChecker$SpoofData access$102(com.ibm.icu.text.SpoofChecker arg0, com.ibm.icu.text.SpoofChecker$SpoofData arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fSpoofData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.UnicodeSet access$202(com.ibm.icu.text.SpoofChecker arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedCharsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set access$302(com.ibm.icu.text.SpoofChecker arg0, java.util.Set arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fAllowedLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.SpoofChecker$RestrictionLevel access$402(com.ibm.icu.text.SpoofChecker arg0, com.ibm.icu.text.SpoofChecker$RestrictionLevel arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.SpoofChecker.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
