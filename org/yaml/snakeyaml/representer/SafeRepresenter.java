package org.yaml.snakeyaml.representer;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/representer/SafeRepresenter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class SafeRepresenter extends org.yaml.snakeyaml.representer.BaseRepresenter {

    // ========== ПОЛЯ ==========
    protected java.util.Map classTags;
    protected java.util.TimeZone timeZone;
    protected org.yaml.snakeyaml.DumperOptions$NonPrintableStyle nonPrintableStyle;
    private static final java.util.regex.Pattern MULTILINE_PATTERN;

    // ========== МЕТОДЫ ==========

    public SafeRepresenter() {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions.<init>, org.yaml.snakeyaml.representer.SafeRepresenter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SafeRepresenter(org.yaml.snakeyaml.DumperOptions arg0) {
        // Байткод инструкций: 196
        // Вызовы методов: org.yaml.snakeyaml.representer.BaseRepresenter.<init>, org.yaml.snakeyaml.representer.SafeRepresenter$RepresentNull.<init>, org.yaml.snakeyaml.representer.SafeRepresenter$RepresentString.<init>, java.util.Map.put, org.yaml.snakeyaml.representer.SafeRepresenter$RepresentBoolean.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.representer.SafeRepresenter.timeZone, org.yaml.snakeyaml.representer.SafeRepresenter.nullRepresenter, org.yaml.snakeyaml.representer.SafeRepresenter.representers, org.yaml.snakeyaml.representer.SafeRepresenter.multiRepresenters, org.yaml.snakeyaml.representer.SafeRepresenter.classTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.yaml.snakeyaml.nodes.Tag getTag(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Tag arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get
        // Доступ к полям: org.yaml.snakeyaml.representer.SafeRepresenter.classTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.nodes.Tag addClassTag(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Tag arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Tag must be provided."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.put
        // Доступ к полям: org.yaml.snakeyaml.representer.SafeRepresenter.classTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.representer.SafeRepresenter.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.representer.SafeRepresenter.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.regex.Pattern access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.representer.SafeRepresenter.MULTILINE_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
