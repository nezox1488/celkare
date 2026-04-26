package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/UrlEscapers.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UrlEscapers {

    // ========== ПОЛЯ ==========
    static final java.lang.String URL_FORM_PARAMETER_OTHER_SAFE_CHARS = "-_.*";
    static final java.lang.String URL_PATH_OTHER_SAFE_CHARS_LACKING_PLUS = "-._~!$'()*,;&=@:";
    private static final com.google.common.escape.Escaper URL_FORM_PARAMETER_ESCAPER;
    private static final com.google.common.escape.Escaper URL_PATH_SEGMENT_ESCAPER;
    private static final com.google.common.escape.Escaper URL_FRAGMENT_ESCAPER;

    // ========== МЕТОДЫ ==========

    private UrlEscapers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.escape.Escaper urlFormParameterEscaper() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.net.UrlEscapers.URL_FORM_PARAMETER_ESCAPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.escape.Escaper urlPathSegmentEscaper() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.net.UrlEscapers.URL_PATH_SEGMENT_ESCAPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.escape.Escaper urlFragmentEscaper() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.net.UrlEscapers.URL_FRAGMENT_ESCAPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
