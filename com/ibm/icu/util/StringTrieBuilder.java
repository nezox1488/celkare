package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/StringTrieBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class StringTrieBuilder {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.util.StringTrieBuilder$State state;
    protected java.lang.StringBuilder strings;
    private com.ibm.icu.util.StringTrieBuilder$Node root;
    private java.util.HashMap nodes;
    private com.ibm.icu.util.StringTrieBuilder$ValueNode lookupFinalValueNode;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected StringTrieBuilder() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.util.HashMap.<init>, com.ibm.icu.util.StringTrieBuilder$ValueNode.<init>
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$State.ADDING, com.ibm.icu.util.StringTrieBuilder.state, com.ibm.icu.util.StringTrieBuilder.strings, com.ibm.icu.util.StringTrieBuilder.nodes, com.ibm.icu.util.StringTrieBuilder.lookupFinalValueNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addImpl(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Cannot add (string, value) pai...", "The maximum string length is 0..."
        // Числовые константы: 65535
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.CharSequence.length, java.lang.IndexOutOfBoundsException.<init>, com.ibm.icu.util.StringTrieBuilder.createSuffixNode, com.ibm.icu.util.StringTrieBuilder$Node.add
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder.state, com.ibm.icu.util.StringTrieBuilder$State.ADDING, com.ibm.icu.util.StringTrieBuilder.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void buildImpl(com.ibm.icu.util.StringTrieBuilder$Option arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "No (string, value) pairs were ...", "Builder failed and must be cle..."
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$State.ordinal, java.lang.IndexOutOfBoundsException.<init>, java.lang.IllegalStateException.<init>, com.ibm.icu.util.StringTrieBuilder$Node.register, com.ibm.icu.util.StringTrieBuilder$Node.markRightEdgesFirst и другие...
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$1.$SwitchMap$com$ibm$icu$util$StringTrieBuilder$State, com.ibm.icu.util.StringTrieBuilder.state, com.ibm.icu.util.StringTrieBuilder.root, com.ibm.icu.util.StringTrieBuilder$Option.FAST, com.ibm.icu.util.StringTrieBuilder$State.BUILDING_FAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void clearImpl() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.setLength, java.util.HashMap.clear
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder.strings, com.ibm.icu.util.StringTrieBuilder.nodes, com.ibm.icu.util.StringTrieBuilder.root, com.ibm.icu.util.StringTrieBuilder$State.ADDING, com.ibm.icu.util.StringTrieBuilder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final com.ibm.icu.util.StringTrieBuilder$Node registerNode(com.ibm.icu.util.StringTrieBuilder$Node arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.HashMap.get, java.util.HashMap.put, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder.state, com.ibm.icu.util.StringTrieBuilder$State.BUILDING_FAST, com.ibm.icu.util.StringTrieBuilder.nodes, com.ibm.icu.util.StringTrieBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final com.ibm.icu.util.StringTrieBuilder$ValueNode registerFinalValue(int arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$ValueNode.access$000, java.util.HashMap.get, com.ibm.icu.util.StringTrieBuilder$ValueNode.<init>, java.util.HashMap.put, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder.lookupFinalValueNode, com.ibm.icu.util.StringTrieBuilder.nodes, com.ibm.icu.util.StringTrieBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.StringTrieBuilder$ValueNode createSuffixNode(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder.registerFinalValue, java.lang.CharSequence.length, java.lang.StringBuilder.length, java.lang.StringBuilder.append, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.<init>
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean matchNodesCanHaveValues();

    protected abstract int getMaxBranchLinearSubNodeLength();

    protected abstract int getMinLinearMatch();

    protected abstract int getMaxLinearMatchLength();

    protected abstract int write(int arg0);

    protected abstract int write(int arg0, int arg1);

    protected abstract int writeValueAndFinal(int arg0, boolean arg1);

    protected abstract int writeValueAndType(boolean arg0, int arg1, int arg2);

    protected abstract int writeDeltaTo(int arg0);

    static com.ibm.icu.util.StringTrieBuilder$ValueNode access$100(com.ibm.icu.util.StringTrieBuilder arg0, java.lang.CharSequence arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder.createSuffixNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.StringTrieBuilder$Node access$200(com.ibm.icu.util.StringTrieBuilder arg0, com.ibm.icu.util.StringTrieBuilder$Node arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder.registerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
