package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Currency$CurrencyNameResultHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Currency$CurrencyNameResultHandler implements com.ibm.icu.impl.TextTrieMap$ResultHandler {

    // ========== ПОЛЯ ==========
    private int bestMatchLength;
    private java.lang.String bestCurrencyISOCode;

    // ========== МЕТОДЫ ==========

    private Currency$CurrencyNameResultHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlePrefixMatch(int arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.util.Currency$CurrencyStringInfo.getISOCode
        // Доступ к полям: com.ibm.icu.util.Currency$CurrencyNameResultHandler.bestCurrencyISOCode, com.ibm.icu.util.Currency$CurrencyNameResultHandler.bestMatchLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getBestCurrencyISOCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Currency$CurrencyNameResultHandler.bestCurrencyISOCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBestMatchLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Currency$CurrencyNameResultHandler.bestMatchLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Currency$CurrencyNameResultHandler(com.ibm.icu.util.Currency$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.Currency$CurrencyNameResultHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
