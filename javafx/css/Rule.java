package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/Rule.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Rule {

    // ========== ПОЛЯ ==========
    private java.util.List selectors;
    private java.util.List declarations;
    private javafx.css.Rule$Observables observables;
    private javafx.css.Stylesheet stylesheet;
    private byte[] serializedDecls;
    private final int bssVersion;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    java.util.List getUnobservedSelectorList() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: javafx.css.Rule.selectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.List getUnobservedDeclarationList() {
        // Байткод инструкций: 105
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readShort, java.util.ArrayList.<init>, javafx.css.Stylesheet.getStringStore и другие...
        // Доступ к полям: javafx.css.Rule.declarations, javafx.css.Rule.serializedDecls, javafx.css.Rule.bssVersion, javafx.css.Rule.stylesheet, javafx.css.Declaration.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getDeclarations() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.css.Rule$Observables.<init>, javafx.css.Rule$Observables.getDeclarations
        // Доступ к полям: javafx.css.Rule.observables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getSelectors() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.css.Rule$Observables.<init>, javafx.css.Rule$Observables.getSelectors
        // Доступ к полям: javafx.css.Rule.observables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.Stylesheet getStylesheet() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Rule.stylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setStylesheet(javafx.css.Stylesheet arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: javafx.css.Stylesheet.getUrl, java.util.List.size, java.util.List.get, javafx.css.Declaration.fixUrl
        // Доступ к полям: javafx.css.Rule.stylesheet, javafx.css.Rule.declarations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.css.StyleOrigin getOrigin() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.css.Stylesheet.getOrigin
        // Доступ к полям: javafx.css.Rule.stylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Rule(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Object.<init>, java.util.List.size, java.util.List.get, javafx.css.Selector.setRule и другие...
        // Доступ к полям: javafx.css.Rule.selectors, javafx.css.Rule.declarations, javafx.css.Rule.observables, javafx.css.Rule.serializedDecls, javafx.css.Rule.bssVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Rule(java.util.List arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.<init>, java.util.List.size, java.util.List.get, javafx.css.Selector.setRule
        // Доступ к полям: javafx.css.Rule.selectors, javafx.css.Rule.declarations, javafx.css.Rule.observables, javafx.css.Rule.serializedDecls, javafx.css.Rule.bssVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long applies(javafx.scene.Node arg0, java.util.Set[] arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.css.Selector.applies
        // Доступ к полям: javafx.css.Rule.selectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 84
        // Строковые константы: "{\n", "	", "\n" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.size, java.util.List.get, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: javafx.css.Rule.selectors, javafx.css.Rule.declarations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 88
        // Вызовы методов: java.util.List.size, java.io.DataOutputStream.writeShort, java.util.List.get, javafx.css.Selector.writeBinary, javafx.css.Rule.getUnobservedDeclarationList и другие...
        // Доступ к полям: javafx.css.Rule.selectors, javafx.css.Rule.declarations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.css.Rule readBinary(int arg0, java.io.DataInputStream arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 81
        // Вызовы методов: java.io.DataInputStream.readShort, java.util.ArrayList.<init>, javafx.css.Selector.readBinary, java.util.List.add, javafx.css.Declaration.readBinary и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
