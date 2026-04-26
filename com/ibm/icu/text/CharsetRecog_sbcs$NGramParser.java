package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CharsetRecog_sbcs$NGramParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class CharsetRecog_sbcs$NGramParser {

    // ========== ПОЛЯ ==========
    private static final int N_GRAM_MASK = 16777215;
    protected int byteIndex;
    private int ngram;
    private int[] ngramList;
    protected byte[] byteMap;
    private int ngramCount;
    private int hitCount;
    protected byte spaceChar;

    // ========== МЕТОДЫ ==========

    public CharsetRecog_sbcs$NGramParser(int[] arg0, byte[] arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.byteIndex, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.ngram, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.ngramList, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.byteMap, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.hitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int search(int[] arg0, int arg1) {
        // Байткод инструкций: 76
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lookup(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.search
        // Доступ к полям: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.ngramCount, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.ngramList, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.hitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addByte(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 16777215
        // Вызовы методов: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.lookup
        // Доступ к полям: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.ngram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int nextByte(com.ibm.icu.text.CharsetDetector arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.byteIndex, com.ibm.icu.text.CharsetDetector.fInputLen, com.ibm.icu.text.CharsetDetector.fInputBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void parseCharacters(com.ibm.icu.text.CharsetDetector arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.nextByte, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.addByte
        // Доступ к полям: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.byteMap, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.spaceChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int parse(com.ibm.icu.text.CharsetDetector arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int parse(com.ibm.icu.text.CharsetDetector arg0, byte arg1) {
        // Байткод инструкций: 30
        // Числовые константы: 0.33, 300.0
        // Вызовы методов: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.parseCharacters, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.addByte
        // Доступ к полям: com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.spaceChar, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.hitCount, com.ibm.icu.text.CharsetRecog_sbcs$NGramParser.ngramCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
