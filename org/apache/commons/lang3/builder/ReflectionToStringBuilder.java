package org.apache.commons.lang3.builder;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/builder/ReflectionToStringBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ReflectionToStringBuilder extends org.apache.commons.lang3.builder.ToStringBuilder {

    // ========== ПОЛЯ ==========
    private boolean appendStatics;
    private boolean appendTransients;
    protected java.lang.String[] excludeFieldNames;
    private java.lang.Class upToClass;

    // ========== МЕТОДЫ ==========

    public static java.lang.String toString(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.lang.Object arg0, org.apache.commons.lang3.builder.ToStringStyle arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.lang.Object arg0, org.apache.commons.lang3.builder.ToStringStyle arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.lang.Object arg0, org.apache.commons.lang3.builder.ToStringStyle arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.lang.Object arg0, org.apache.commons.lang3.builder.ToStringStyle arg1, boolean arg2, boolean arg3, java.lang.Class arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.<init>, org.apache.commons.lang3.builder.ReflectionToStringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toStringExclude(java.lang.Object arg0, java.util.Collection arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toNoNullStringArray, org.apache.commons.lang3.builder.ReflectionToStringBuilder.toStringExclude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] toNoNullStringArray(java.util.Collection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collection.toArray, org.apache.commons.lang3.builder.ReflectionToStringBuilder.toNoNullStringArray
        // Доступ к полям: org.apache.commons.lang3.ArrayUtils.EMPTY_STRING_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] toNoNullStringArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Object.toString, java.util.List.add, java.util.List.toArray
        // Доступ к полям: org.apache.commons.lang3.ArrayUtils.EMPTY_STRING_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toStringExclude(java.lang.Object arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.<init>, org.apache.commons.lang3.builder.ReflectionToStringBuilder.setExcludeFieldNames, org.apache.commons.lang3.builder.ReflectionToStringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object checkNotNull(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "The Object passed in should no..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ReflectionToStringBuilder(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.checkNotNull, org.apache.commons.lang3.builder.ToStringBuilder.<init>
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendStatics, org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendTransients, org.apache.commons.lang3.builder.ReflectionToStringBuilder.upToClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReflectionToStringBuilder(java.lang.Object arg0, org.apache.commons.lang3.builder.ToStringStyle arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.checkNotNull, org.apache.commons.lang3.builder.ToStringBuilder.<init>
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendStatics, org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendTransients, org.apache.commons.lang3.builder.ReflectionToStringBuilder.upToClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReflectionToStringBuilder(java.lang.Object arg0, org.apache.commons.lang3.builder.ToStringStyle arg1, java.lang.StringBuffer arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.checkNotNull, org.apache.commons.lang3.builder.ToStringBuilder.<init>
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendStatics, org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendTransients, org.apache.commons.lang3.builder.ReflectionToStringBuilder.upToClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReflectionToStringBuilder(java.lang.Object arg0, org.apache.commons.lang3.builder.ToStringStyle arg1, java.lang.StringBuffer arg2, java.lang.Class arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.checkNotNull, org.apache.commons.lang3.builder.ToStringBuilder.<init>, org.apache.commons.lang3.builder.ReflectionToStringBuilder.setUpToClass, org.apache.commons.lang3.builder.ReflectionToStringBuilder.setAppendTransients, org.apache.commons.lang3.builder.ReflectionToStringBuilder.setAppendStatics
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendStatics, org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendTransients, org.apache.commons.lang3.builder.ReflectionToStringBuilder.upToClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean accept(java.lang.reflect.Field arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.reflect.Field.getName, java.lang.String.indexOf, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isTransient, org.apache.commons.lang3.builder.ReflectionToStringBuilder.isAppendTransients
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.excludeFieldNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void appendFieldsIn(java.lang.Class arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "Unexpected IllegalAccessExcept..."
        // Вызовы методов: java.lang.Class.isArray, org.apache.commons.lang3.builder.ReflectionToStringBuilder.getObject, org.apache.commons.lang3.builder.ReflectionToStringBuilder.reflectionAppendArray, java.lang.Class.getDeclaredFields, java.lang.reflect.AccessibleObject.setAccessible и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getExcludeFieldNames() {
        // Байткод инструкций: 5
        // Вызовы методов: [Ljava.lang.String;.clone
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.excludeFieldNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class getUpToClass() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.upToClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object getValue(java.lang.reflect.Field arg0) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.getObject, java.lang.reflect.Field.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAppendStatics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendStatics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAppendTransients() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendTransients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.lang3.builder.ReflectionToStringBuilder reflectionAppendArray(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.getStyle, org.apache.commons.lang3.builder.ReflectionToStringBuilder.getStringBuffer, org.apache.commons.lang3.builder.ToStringStyle.reflectionAppendArrayDetail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAppendStatics(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendStatics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAppendTransients(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendTransients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.builder.ReflectionToStringBuilder setExcludeFieldNames(java.lang.String[] arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toNoNullStringArray, java.util.Arrays.sort
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.excludeFieldNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUpToClass(java.lang.Class arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Specified class is not a super..."
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.getObject, java.lang.Class.isInstance, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.lang3.builder.ReflectionToStringBuilder.upToClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.getObject, org.apache.commons.lang3.builder.ReflectionToStringBuilder.getStyle, org.apache.commons.lang3.builder.ToStringStyle.getNullText, java.lang.Object.getClass, org.apache.commons.lang3.builder.ReflectionToStringBuilder.appendFieldsIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
