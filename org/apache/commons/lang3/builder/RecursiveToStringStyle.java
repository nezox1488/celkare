package org.apache.commons.lang3.builder;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/builder/RecursiveToStringStyle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RecursiveToStringStyle extends org.apache.commons.lang3.builder.ToStringStyle {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    public RecursiveToStringStyle() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.builder.ToStringStyle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.getClass, org.apache.commons.lang3.ClassUtils.isPrimitiveWrapper, java.lang.Object.equals, org.apache.commons.lang3.builder.RecursiveToStringStyle.accept, org.apache.commons.lang3.builder.ReflectionToStringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendDetail(java.lang.StringBuffer arg0, java.lang.String arg1, java.util.Collection arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.builder.RecursiveToStringStyle.appendClassName, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendIdentityHashCode, java.util.Collection.toArray, org.apache.commons.lang3.builder.RecursiveToStringStyle.appendDetail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean accept(java.lang.Class arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
