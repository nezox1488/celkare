package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/MatchRatingApproachEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MatchRatingApproachEncoder implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SPACE = " ";
    private static final java.lang.String EMPTY = "";
    private static final int ONE = 1;
    private static final int TWO = 2;
    private static final int THREE = 3;
    private static final int FOUR = 4;
    private static final int FIVE = 5;
    private static final int SIX = 6;
    private static final int SEVEN = 7;
    private static final int EIGHT = 8;
    private static final int ELEVEN = 11;
    private static final int TWELVE = 12;
    private static final java.lang.String PLAIN_ASCII = "AaEeIiOoUuAaEeIiOoUuYyAaEeIiOoUuYyAaOoNnAaEeIiOoUuYyAaCcOoUu";
    private static final java.lang.String UNICODE = "????????????????????????????????????????????????????????????";
    private static final java.lang.String[] DOUBLE_CONSONANT;

    // ========== МЕТОДЫ ==========

    public MatchRatingApproachEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String cleanName(java.lang.String arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "\-", "[&]", "\'" и еще 5
        // Вызовы методов: java.lang.String.toUpperCase, java.lang.String.replaceAll, org.apache.commons.codec.language.MatchRatingApproachEncoder.removeAccents и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 14
        // Строковые константы: "Parameter supplied to Match Ra..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.language.MatchRatingApproachEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "", " ", ""
        // Вызовы методов: java.lang.String.equalsIgnoreCase, java.lang.String.length, org.apache.commons.codec.language.MatchRatingApproachEncoder.cleanName, org.apache.commons.codec.language.MatchRatingApproachEncoder.removeVowels, org.apache.commons.codec.language.MatchRatingApproachEncoder.removeDoubleConsonants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getFirst3Last3(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getMinRating(int arg0) {
        // Байткод инструкций: 41
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEncodeEquals(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 117
        // Строковые константы: "", " ", "" и еще 1
        // Вызовы методов: java.lang.String.equalsIgnoreCase, java.lang.String.length, org.apache.commons.codec.language.MatchRatingApproachEncoder.cleanName, org.apache.commons.codec.language.MatchRatingApproachEncoder.removeVowels, org.apache.commons.codec.language.MatchRatingApproachEncoder.removeDoubleConsonants и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isVowel(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "E", "A", "O" и еще 2
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int leftToRightThenRightToLeftProcessing(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 139
        // Строковые константы: "", "", "" и еще 5
        // Вызовы методов: java.lang.String.toCharArray, java.lang.String.length, java.lang.String.substring, java.lang.String.equals, java.lang.String.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.String removeAccents(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "??????????????????????????????...", "AaEeIiOoUuAaEeIiOoUuYyAaEeIiOo..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.String.indexOf, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String removeDoubleConsonants(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.toUpperCase, java.lang.String.contains, java.lang.String.substring, java.lang.String.replace
        // Доступ к полям: org.apache.commons.codec.language.MatchRatingApproachEncoder.DOUBLE_CONSONANT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String removeVowels(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "A", "", "E" и еще 9
        // Вызовы методов: java.lang.String.substring, java.lang.String.replaceAll, org.apache.commons.codec.language.MatchRatingApproachEncoder.isVowel, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
