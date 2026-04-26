package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/AnnotationUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class AnnotationUtils {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.lang3.builder.ToStringStyle TO_STRING_STYLE;

    // ========== МЕТОДЫ ==========

    public AnnotationUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equals(java.lang.annotation.Annotation arg0, java.lang.annotation.Annotation arg1) {
        // Байткод инструкций: 108
        // Строковые константы: "Annotation %s with null annota...", "Annotation %s with null annota..."
        // Вызовы методов: java.lang.annotation.Annotation.annotationType, org.apache.commons.lang3.Validate.notNull, java.lang.Object.equals, java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getParameterTypes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int hashCode(java.lang.annotation.Annotation arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "Annotation method %s returned ..."
        // Вызовы методов: java.lang.annotation.Annotation.annotationType, java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.invoke, java.lang.String.format, java.lang.IllegalStateException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String toString(java.lang.annotation.Annotation arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: org.apache.commons.lang3.builder.ToStringBuilder.<init>, java.lang.annotation.Annotation.annotationType, java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getParameterTypes, java.lang.reflect.Method.getName и другие...
        // Доступ к полям: org.apache.commons.lang3.AnnotationUtils.TO_STRING_STYLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValidAnnotationMemberType(java.lang.Class arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Class.isArray, java.lang.Class.getComponentType, java.lang.Class.isPrimitive, java.lang.Class.isEnum, java.lang.Class.isAnnotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int hashMember(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.hashCode, java.lang.Object.getClass, java.lang.Class.isArray, java.lang.Class.getComponentType, org.apache.commons.lang3.AnnotationUtils.arrayMemberHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean memberEquals(java.lang.Class arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Class.isArray, java.lang.Class.getComponentType, org.apache.commons.lang3.AnnotationUtils.arrayMemberEquals, java.lang.Class.isAnnotation, org.apache.commons.lang3.AnnotationUtils.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean arrayMemberEquals(java.lang.Class arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 124
        // Вызовы методов: java.lang.Class.isAnnotation, org.apache.commons.lang3.AnnotationUtils.annotationArrayMemberEquals, java.lang.Object.equals, java.util.Arrays.equals и другие...
        // Доступ к полям: java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Integer.TYPE, java.lang.Character.TYPE, java.lang.Long.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean annotationArrayMemberEquals(java.lang.annotation.Annotation[] arg0, java.lang.annotation.Annotation[] arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.lang3.AnnotationUtils.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int arrayMemberHash(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Object.equals, java.util.Arrays.hashCode и другие...
        // Доступ к полям: java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Integer.TYPE, java.lang.Character.TYPE, java.lang.Long.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
