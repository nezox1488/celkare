package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RBNFPostProcessor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface RBNFPostProcessor {

    // ========== МЕТОДЫ ==========

    public abstract void init(com.ibm.icu.text.RuleBasedNumberFormat arg0, java.lang.String arg1);

    public abstract void process(java.lang.StringBuilder arg0, com.ibm.icu.text.NFRuleSet arg1);

}
