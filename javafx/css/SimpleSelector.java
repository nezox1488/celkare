package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/SimpleSelector.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class SimpleSelector extends javafx.css.Selector {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final com.sun.javafx.css.StyleClassSet styleClassSet;
    private final java.lang.String field4;
    private final com.sun.javafx.css.PseudoClassState pseudoClassState;
    private final boolean matchOnName;
    private final boolean matchOnId;
    private final boolean matchOnStyleClass;
    private final javafx.geometry.NodeOrientation nodeOrientation;

    // ========== МЕТОДЫ ==========

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.SimpleSelector.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getStyleClasses() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.css.StyleClassSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.css.StyleClass.getStyleClassName
        // Доступ к полям: javafx.css.SimpleSelector.styleClassSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getStyleClassSet() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.SimpleSelector.styleClassSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getId() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.SimpleSelector.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set getPseudoClassStates() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.List getPseudoclasses() {
        // Байткод инструкций: 43
        // Строковые константы: "dir(rtl)", "dir(ltr)"
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.css.PseudoClassState.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.css.PseudoClass.getPseudoClassName
        // Доступ к полям: javafx.css.SimpleSelector.pseudoClassState, javafx.css.SimpleSelector.nodeOrientation, javafx.geometry.NodeOrientation.RIGHT_TO_LEFT, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.NodeOrientation getNodeOrientation() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.SimpleSelector.nodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    SimpleSelector(java.lang.String arg0, java.util.List arg1, java.util.List arg2, java.lang.String arg3) {
        // Байткод инструкций: 177
        // Строковые константы: "*", "", "*" и еще 4
        // Вызовы методов: javafx.css.Selector.<init>, java.lang.String.equals, com.sun.javafx.css.StyleClassSet.<init>, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: javafx.css.SimpleSelector.name, javafx.css.SimpleSelector.matchOnName, javafx.css.SimpleSelector.styleClassSet, javafx.css.SimpleSelector.matchOnStyleClass, javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.css.Match createMatch() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.css.StyleClassSet.size, javafx.css.Match.<init>
        // Доступ к полям: javafx.css.SimpleSelector.matchOnId, javafx.css.SimpleSelector.styleClassSet, javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean applies(javafx.css.Styleable arg0) {
        // Байткод инструкций: 116
        // Вызовы методов: javafx.scene.Node.getNodeOrientation, javafx.scene.Node.getEffectiveNodeOrientation, javafx.css.Styleable.getId, java.lang.String.equals, javafx.css.Styleable.getTypeSelector и другие...
        // Доступ к полям: javafx.css.SimpleSelector.nodeOrientation, javafx.geometry.NodeOrientation.INHERIT, javafx.css.SimpleSelector.matchOnId, javafx.css.SimpleSelector.id, javafx.css.SimpleSelector.matchOnName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean applies(javafx.css.Styleable arg0, java.util.Set[] arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.SimpleSelector.applies, com.sun.javafx.css.PseudoClassState.<init>, java.util.Set.addAll
        // Доступ к полям: javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean stateMatches(javafx.css.Styleable arg0, java.util.Set arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Set.containsAll
        // Доступ к полям: javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean matchStyleClasses(com.sun.javafx.css.StyleClassSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.StyleClassSet.containsAll
        // Доступ к полям: javafx.css.SimpleSelector.styleClassSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals, com.sun.javafx.css.StyleClassSet.equals, com.sun.javafx.css.PseudoClassState.equals и другие...
        // Доступ к полям: javafx.css.SimpleSelector.name, javafx.css.SimpleSelector.id, javafx.css.SimpleSelector.styleClassSet, javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.String.hashCode, com.sun.javafx.css.StyleClassSet.hashCode, com.sun.javafx.css.PseudoClassState.hashCode и другие...
        // Доступ к полям: javafx.css.SimpleSelector.name, javafx.css.SimpleSelector.styleClassSet, javafx.css.SimpleSelector.id, javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 85
        // Строковые константы: "*"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.isEmpty, java.lang.StringBuilder.append, com.sun.javafx.css.StyleClassSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: javafx.css.SimpleSelector.name, javafx.css.SimpleSelector.styleClassSet, javafx.css.SimpleSelector.id, javafx.css.SimpleSelector.pseudoClassState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 105
        // Строковые константы: "dir(rtl)", "dir(ltr)"
        // Вызовы методов: javafx.css.Selector.writeBinary, javafx.css.StyleConverter$StringStore.addString, java.io.DataOutputStream.writeShort, com.sun.javafx.css.StyleClassSet.size, com.sun.javafx.css.StyleClassSet.iterator и другие...
        // Доступ к полям: javafx.css.SimpleSelector.name, javafx.css.SimpleSelector.styleClassSet, javafx.css.SimpleSelector.id, javafx.css.SimpleSelector.pseudoClassState, javafx.css.SimpleSelector.nodeOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.css.SimpleSelector readBinary(int arg0, java.io.DataInputStream arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 64
        // Вызовы методов: java.io.DataInputStream.readShort, java.util.ArrayList.<init>, java.util.List.add, javafx.css.SimpleSelector.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
