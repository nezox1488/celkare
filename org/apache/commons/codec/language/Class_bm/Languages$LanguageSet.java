package org.apache.commons.codec.language.bm;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/bm/Languages$LanguageSet.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class Languages$LanguageSet {

    // ========== МЕТОДЫ ==========

    public Languages$LanguageSet() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.codec.language.bm.Languages$LanguageSet from(java.util.Set arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Set.isEmpty, org.apache.commons.codec.language.bm.Languages$SomeLanguages.<init>
        // Доступ к полям: org.apache.commons.codec.language.bm.Languages.NO_LANGUAGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean contains(java.lang.String arg0);

    public abstract java.lang.String getAny();

    public abstract boolean isEmpty();

    public abstract boolean isSingleton();

    public abstract org.apache.commons.codec.language.bm.Languages$LanguageSet restrictTo(org.apache.commons.codec.language.bm.Languages$LanguageSet arg0);

    abstract org.apache.commons.codec.language.bm.Languages$LanguageSet merge(org.apache.commons.codec.language.bm.Languages$LanguageSet arg0);

}
