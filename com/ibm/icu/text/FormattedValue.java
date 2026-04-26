package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/FormattedValue.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface FormattedValue implements java.lang.CharSequence {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String toString();

    public abstract java.lang.Appendable appendTo(java.lang.Appendable arg0);

    public abstract boolean nextPosition(com.ibm.icu.text.ConstrainedFieldPosition arg0);

    public abstract java.text.AttributedCharacterIterator toCharacterIterator();

}
