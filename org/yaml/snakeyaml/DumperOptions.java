package org.yaml.snakeyaml;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/DumperOptions.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DumperOptions {

    // ========== ПОЛЯ ==========
    private org.yaml.snakeyaml.DumperOptions$ScalarStyle defaultStyle;
    private org.yaml.snakeyaml.DumperOptions$FlowStyle defaultFlowStyle;
    private boolean canonical;
    private boolean allowUnicode;
    private boolean allowReadOnlyProperties;
    private int indent;
    private int indicatorIndent;
    private boolean indentWithIndicator;
    private int bestWidth;
    private boolean splitLines;
    private org.yaml.snakeyaml.DumperOptions$LineBreak lineBreak;
    private boolean explicitStart;
    private boolean explicitEnd;
    private java.util.TimeZone timeZone;
    private int maxSimpleKeyLength;
    private boolean processComments;
    private org.yaml.snakeyaml.DumperOptions$NonPrintableStyle nonPrintableStyle;
    private org.yaml.snakeyaml.DumperOptions$Version version;
    private java.util.Map tags;
    private java.lang.Boolean prettyFlow;
    private org.yaml.snakeyaml.serializer.AnchorGenerator anchorGenerator;

    // ========== МЕТОДЫ ==========

    public DumperOptions() {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.<init>, java.lang.Boolean.valueOf, org.yaml.snakeyaml.serializer.NumberAnchorGenerator.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions$ScalarStyle.PLAIN, org.yaml.snakeyaml.DumperOptions.defaultStyle, org.yaml.snakeyaml.DumperOptions$FlowStyle.AUTO, org.yaml.snakeyaml.DumperOptions.defaultFlowStyle, org.yaml.snakeyaml.DumperOptions.canonical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAllowUnicode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.allowUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAllowUnicode(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.allowUnicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.DumperOptions$ScalarStyle getDefaultScalarStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.defaultStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultScalarStyle(org.yaml.snakeyaml.DumperOptions$ScalarStyle arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Use ScalarStyle enum."
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.defaultStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIndent(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Indent must be at least 1", "Indent must be at most 10"
        // Вызовы методов: org.yaml.snakeyaml.error.YAMLException.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIndent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIndicatorIndent(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Indicator indent must be non-n...", "Indicator indent must be at mo..."
        // Вызовы методов: org.yaml.snakeyaml.error.YAMLException.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.indicatorIndent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIndicatorIndent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.indicatorIndent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean getIndentWithIndicator() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.indentWithIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIndentWithIndicator(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.indentWithIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVersion(org.yaml.snakeyaml.DumperOptions$Version arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.DumperOptions$Version getVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCanonical(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.canonical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCanonical() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.canonical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPrettyFlow(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.valueOf
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.prettyFlow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPrettyFlow() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Boolean.booleanValue
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.prettyFlow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setWidth(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.bestWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.bestWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSplitLines(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.splitLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getSplitLines() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.splitLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.DumperOptions$LineBreak getLineBreak() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.lineBreak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultFlowStyle(org.yaml.snakeyaml.DumperOptions$FlowStyle arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Use FlowStyle enum."
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.defaultFlowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.DumperOptions$FlowStyle getDefaultFlowStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.defaultFlowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLineBreak(org.yaml.snakeyaml.DumperOptions$LineBreak arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Specify line break."
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.lineBreak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExplicitStart() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.explicitStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setExplicitStart(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.explicitStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExplicitEnd() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.explicitEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setExplicitEnd(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.explicitEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getTags() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTags(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAllowReadOnlyProperties() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.allowReadOnlyProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAllowReadOnlyProperties(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.allowReadOnlyProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.serializer.AnchorGenerator getAnchorGenerator() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.anchorGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAnchorGenerator(org.yaml.snakeyaml.serializer.AnchorGenerator arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.anchorGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxSimpleKeyLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.maxSimpleKeyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxSimpleKeyLength(int arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "The simple key must not span m..."
        // Вызовы методов: org.yaml.snakeyaml.error.YAMLException.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.maxSimpleKeyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setProcessComments(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.processComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isProcessComments() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.processComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.DumperOptions$NonPrintableStyle getNonPrintableStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.nonPrintableStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNonPrintableStyle(org.yaml.snakeyaml.DumperOptions$NonPrintableStyle arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions.nonPrintableStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
