package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/ClassUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ClassUtils {

    // ========== ПОЛЯ ==========
    public static final char PACKAGE_SEPARATOR_CHAR = 46;
    public static final java.lang.String PACKAGE_SEPARATOR;
    public static final char INNER_CLASS_SEPARATOR_CHAR = 36;
    public static final java.lang.String INNER_CLASS_SEPARATOR;
    private static final java.util.Map namePrimitiveMap;
    private static final java.util.Map primitiveWrapperMap;
    private static final java.util.Map wrapperPrimitiveMap;
    private static final java.util.Map abbreviationMap;
    private static final java.util.Map reverseAbbreviationMap;

    // ========== МЕТОДЫ ==========

    public ClassUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getShortClassName(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.getClass, org.apache.commons.lang3.ClassUtils.getShortClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getShortClassName(java.lang.Class arg0) {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.lang3.ClassUtils.getShortClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getShortClassName(java.lang.String arg0) {
        // Байткод инструкций: 104
        // Строковые константы: "", "[", "[]"
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.StringBuilder.<init>, java.lang.String.startsWith, java.lang.String.charAt, java.lang.String.substring и другие...
        // Доступ к полям: org.apache.commons.lang3.ClassUtils.reverseAbbreviationMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getSimpleName(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Строковые константы: ""
        // Вызовы методов: java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getSimpleName(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.getClass, org.apache.commons.lang3.ClassUtils.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPackageName(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.getClass, org.apache.commons.lang3.ClassUtils.getPackageName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPackageName(java.lang.Class arg0) {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.lang3.ClassUtils.getPackageName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPackageName(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "", ""
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.String.charAt, java.lang.String.substring, java.lang.String.length, java.lang.String.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getAbbreviatedName(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.lang3.ClassUtils.getAbbreviatedName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getAbbreviatedName(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 93
        // Строковые константы: "len must be > 0", ""
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.StringUtils.countMatches, java.lang.String.length, java.lang.String.lastIndexOf, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getAllSuperclasses(java.lang.Class arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Class.getSuperclass, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getAllInterfaces(java.lang.Class arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.LinkedHashSet.<init>, org.apache.commons.lang3.ClassUtils.getAllInterfaces, java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void getAllInterfaces(java.lang.Class arg0, java.util.HashSet arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Class.getInterfaces, java.util.HashSet.add, org.apache.commons.lang3.ClassUtils.getAllInterfaces, java.lang.Class.getSuperclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List convertClassNamesToClasses(java.util.List arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List convertClassesToClassNames(java.util.List arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isAssignable(java.lang.Class[] arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.SystemUtils.isJavaVersionAtLeast, org.apache.commons.lang3.ClassUtils.isAssignable
        // Доступ к полям: org.apache.commons.lang3.JavaVersion.JAVA_1_5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAssignable(java.lang.Class[] arg0, java.lang.Class[] arg1, boolean arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.commons.lang3.ArrayUtils.isSameLength, org.apache.commons.lang3.ClassUtils.isAssignable
        // Доступ к полям: org.apache.commons.lang3.ArrayUtils.EMPTY_CLASS_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPrimitiveOrWrapper(java.lang.Class arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Class.isPrimitive, org.apache.commons.lang3.ClassUtils.isPrimitiveWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPrimitiveWrapper(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: org.apache.commons.lang3.ClassUtils.wrapperPrimitiveMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAssignable(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.SystemUtils.isJavaVersionAtLeast, org.apache.commons.lang3.ClassUtils.isAssignable
        // Доступ к полям: org.apache.commons.lang3.JavaVersion.JAVA_1_5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAssignable(java.lang.Class arg0, java.lang.Class arg1, boolean arg2) {
        // Байткод инструкций: 225
        // Вызовы методов: java.lang.Class.isPrimitive, org.apache.commons.lang3.ClassUtils.primitiveToWrapper, org.apache.commons.lang3.ClassUtils.wrapperToPrimitive, java.lang.Object.equals, java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: java.lang.Integer.TYPE, java.lang.Long.TYPE, java.lang.Float.TYPE, java.lang.Double.TYPE, java.lang.Boolean.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class primitiveToWrapper(java.lang.Class arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Class.isPrimitive, java.util.Map.get
        // Доступ к полям: org.apache.commons.lang3.ClassUtils.primitiveWrapperMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class[] primitivesToWrappers(java.lang.Class[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.primitiveToWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class wrapperToPrimitive(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.commons.lang3.ClassUtils.wrapperPrimitiveMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class[] wrappersToPrimitives(java.lang.Class[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.wrapperToPrimitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isInnerClass(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Class.getEnclosingClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class getClass(java.lang.ClassLoader arg0, java.lang.String arg1, boolean arg2) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.apache.commons.lang3.ClassUtils.toCanonicalName, java.lang.Class.forName, java.lang.String.lastIndexOf и другие...
        // Доступ к полям: org.apache.commons.lang3.ClassUtils.namePrimitiveMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class getClass(java.lang.ClassLoader arg0, java.lang.String arg1) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class getClass(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class getClass(java.lang.String arg0, boolean arg1) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.Class.getClassLoader, org.apache.commons.lang3.ClassUtils.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Method getPublicMethod(java.lang.Class arg0, java.lang.String arg1, java.lang.Class[] arg2) throws java.lang.SecurityException, java.lang.NoSuchMethodException {
        // Байткод инструкций: 82
        // Строковые константы: "Can't find a public method for...", " "
        // Вызовы методов: java.lang.Class.getMethod, java.lang.reflect.Method.getDeclaringClass, java.lang.Class.getModifiers, java.lang.reflect.Modifier.isPublic, java.util.ArrayList.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toCanonicalName(java.lang.String arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "className must not be null.", "[]", "[]" и еще 3
        // Вызовы методов: org.apache.commons.lang3.StringUtils.deleteWhitespace, java.lang.NullPointerException.<init>, java.lang.String.endsWith, java.lang.StringBuilder.<init>, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.lang3.ClassUtils.abbreviationMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class[] toClass(java.lang.Object[] arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.getClass
        // Доступ к полям: org.apache.commons.lang3.ArrayUtils.EMPTY_CLASS_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getShortCanonicalName(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, org.apache.commons.lang3.ClassUtils.getShortCanonicalName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getShortCanonicalName(java.lang.Class arg0) {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.lang3.ClassUtils.getShortCanonicalName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getShortCanonicalName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.getCanonicalName, org.apache.commons.lang3.ClassUtils.getShortClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPackageCanonicalName(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, org.apache.commons.lang3.ClassUtils.getPackageCanonicalName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPackageCanonicalName(java.lang.Class arg0) {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.lang3.ClassUtils.getPackageCanonicalName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPackageCanonicalName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.getCanonicalName, org.apache.commons.lang3.ClassUtils.getPackageName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getCanonicalName(java.lang.String arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "[", "L", ";" и еще 1
        // Вызовы методов: org.apache.commons.lang3.StringUtils.deleteWhitespace, java.lang.String.startsWith, java.lang.String.substring, java.lang.String.endsWith, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.lang3.ClassUtils.reverseAbbreviationMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable hierarchy(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.ClassUtils.hierarchy
        // Доступ к полям: org.apache.commons.lang3.ClassUtils$Interfaces.EXCLUDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable hierarchy(java.lang.Class arg0, org.apache.commons.lang3.ClassUtils$Interfaces arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.lang3.ClassUtils$1.<init>, org.apache.commons.lang3.ClassUtils$2.<init>
        // Доступ к полям: org.apache.commons.lang3.ClassUtils$Interfaces.INCLUDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
