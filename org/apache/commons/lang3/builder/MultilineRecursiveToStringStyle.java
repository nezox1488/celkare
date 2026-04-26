package org.apache.commons.lang3.builder;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/builder/MultilineRecursiveToStringStyle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MultilineRecursiveToStringStyle extends org.apache.commons.lang3.builder.RecursiveToStringStyle {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private int indent;
    private int spaces;

    // ========== МЕТОДЫ ==========

    public MultilineRecursiveToStringStyle() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.builder.RecursiveToStringStyle.<init>, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetIndent() {
        // Байткод инструкций: 97
        // Строковые константы: "{", ",", "}" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spacer, java.lang.StringBuilder.toString, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.setArrayStart и другие...
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.LINE_SEPARATOR, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StringBuilder spacer(int arg0) {
        // Байткод инструкций: 19
        // Строковые константы: " "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.getClass, org.apache.commons.lang3.ClassUtils.isPrimitiveWrapper, java.lang.Object.equals, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.accept, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void reflectionAppendArrayDetail(java.lang.StringBuffer arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, long[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, int[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, short[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, byte[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, char[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, double[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, float[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, boolean[] arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.resetIndent, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // Доступ к полям: org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.spaces, org.apache.commons.lang3.builder.MultilineRecursiveToStringStyle.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
