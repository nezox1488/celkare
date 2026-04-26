package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BreakIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class BreakIterator implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final boolean DEBUG;
    public static final int DONE = -1;
    public static final int WORD_NONE = 0;
    public static final int WORD_NONE_LIMIT = 100;
    public static final int WORD_NUMBER = 100;
    public static final int WORD_NUMBER_LIMIT = 200;
    public static final int WORD_LETTER = 200;
    public static final int WORD_LETTER_LIMIT = 300;
    public static final int WORD_KANA = 300;
    public static final int WORD_KANA_LIMIT = 400;
    public static final int WORD_IDEO = 400;
    public static final int WORD_IDEO_LIMIT = 500;
    public static final int KIND_CHARACTER = 0;
    public static final int KIND_WORD = 1;
    public static final int KIND_LINE = 2;
    public static final int KIND_SENTENCE = 3;
    public static final int KIND_TITLE = 4;
    private static final int KIND_COUNT = 5;
    private static final com.ibm.icu.impl.CacheValue[] iterCache;
    private static com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim shim;
    private com.ibm.icu.util.ULocale validLocale;
    private com.ibm.icu.util.ULocale actualLocale;

    // ========== МЕТОДЫ ==========

    protected BreakIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int first();

    public abstract int last();

    public abstract int next(int arg0);

    public abstract int next();

    public abstract int previous();

    public abstract int following(int arg0);

    public int preceding(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.BreakIterator.following, com.ibm.icu.text.BreakIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isBoundary(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.BreakIterator.following
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int current();

    public int getRuleStatus() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleStatusVec(int[] arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract java.text.CharacterIterator getText();

    public void setText(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.text.StringCharacterIterator.<init>, com.ibm.icu.text.BreakIterator.setText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(java.lang.CharSequence arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.CSCharacterIterator.<init>, com.ibm.icu.text.BreakIterator.setText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void setText(java.text.CharacterIterator arg0);

    public static com.ibm.icu.text.BreakIterator getWordInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.BreakIterator.getWordInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getWordInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getWordInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getLineInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.BreakIterator.getLineInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getLineInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getLineInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getCharacterInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.BreakIterator.getCharacterInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getCharacterInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getCharacterInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getSentenceInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.BreakIterator.getSentenceInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getSentenceInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getSentenceInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getTitleInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.BreakIterator.getTitleInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getTitleInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getTitleInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object registerInstance(com.ibm.icu.text.BreakIterator arg0, java.util.Locale arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.BreakIterator.registerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object registerInstance(com.ibm.icu.text.BreakIterator arg0, com.ibm.icu.util.ULocale arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.CacheValue.get, com.ibm.icu.text.BreakIterator$BreakIteratorCache.getLocale, com.ibm.icu.util.ULocale.equals, com.ibm.icu.text.BreakIterator.getShim, com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim.registerInstance
        // Доступ к полям: com.ibm.icu.text.BreakIterator.iterCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "registry key must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim.unregister
        // Доступ к полям: com.ibm.icu.text.BreakIterator.shim, com.ibm.icu.text.BreakIterator.iterCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.text.BreakIterator getBreakInstance(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Specified locale is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.CacheValue.get, com.ibm.icu.text.BreakIterator$BreakIteratorCache.getLocale, com.ibm.icu.util.ULocale.equals, com.ibm.icu.text.BreakIterator$BreakIteratorCache.createBreakInstance
        // Доступ к полям: com.ibm.icu.text.BreakIterator.iterCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getShim, com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim.getAvailableLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getShim, com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim.getAvailableULocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim getShim() {
        // Байткод инструкций: 32
        // Строковые константы: "com.ibm.icu.text.BreakIterator..."
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.newInstance, java.lang.Exception.printStackTrace, java.lang.Exception.getMessage, java.lang.RuntimeException.<init>
        // Доступ к полям: com.ibm.icu.text.BreakIterator.shim, com.ibm.icu.text.BreakIterator.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.ULocale getLocale(com.ibm.icu.util.ULocale$Type arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.ULocale.ACTUAL_LOCALE, com.ibm.icu.text.BreakIterator.actualLocale, com.ibm.icu.text.BreakIterator.validLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.BreakIterator.validLocale, com.ibm.icu.text.BreakIterator.actualLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
