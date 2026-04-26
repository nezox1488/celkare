package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/external/com/google/gdata/util/common/base/UnicodeEscaper$1.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class UnicodeEscaper$1 implements java.lang.Appendable {

    // ========== ПОЛЯ ==========
    int pendingHighSurrogate;
    char[] decodedChars;
    final java.lang.Appendable val$out;
    final org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper this$0;

    // ========== МЕТОДЫ ==========

    UnicodeEscaper$1(org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.this$0, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.val$out, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.pendingHighSurrogate, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.decodedChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.length, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 142
        // Строковые константы: "Expected low surrogate charact..."
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.isLowSurrogate, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.pendingHighSurrogate, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.this$0, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.val$out, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.decodedChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 110
        // Строковые константы: "Expected low surrogate charact...", "' with value ", "Unexpected low surrogate chara..." и еще 1
        // Вызовы методов: java.lang.Character.isLowSurrogate, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.pendingHighSurrogate, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.this$0, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.val$out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void outputChars(char[] arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Appendable.append
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.val$out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
