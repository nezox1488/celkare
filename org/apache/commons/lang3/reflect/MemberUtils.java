package org.apache.commons.lang3.reflect;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/reflect/MemberUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class MemberUtils {

    // ========== ПОЛЯ ==========
    private static final int ACCESS_TEST = 7;
    private static final java.lang.Class[] ORDERED_PRIMITIVE_TYPES;

    // ========== МЕТОДЫ ==========

    MemberUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean setAccessibleWorkaround(java.lang.reflect.AccessibleObject arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.reflect.AccessibleObject.isAccessible, java.lang.reflect.Member.getModifiers, java.lang.reflect.Modifier.isPublic, java.lang.reflect.Member.getDeclaringClass, java.lang.Class.getModifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isPackageAccess(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isAccessible(java.lang.reflect.Member arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.reflect.Member.getModifiers, java.lang.reflect.Modifier.isPublic, java.lang.reflect.Member.isSynthetic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int compareConstructorFit(java.lang.reflect.Constructor arg0, java.lang.reflect.Constructor arg1, java.lang.Class[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.reflect.MemberUtils$Executable.access$000, org.apache.commons.lang3.reflect.MemberUtils.compareParameterTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int compareMethodFit(java.lang.reflect.Method arg0, java.lang.reflect.Method arg1, java.lang.Class[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.reflect.MemberUtils$Executable.access$100, org.apache.commons.lang3.reflect.MemberUtils.compareParameterTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int compareParameterTypes(org.apache.commons.lang3.reflect.MemberUtils$Executable arg0, org.apache.commons.lang3.reflect.MemberUtils$Executable arg1, java.lang.Class[] arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.lang3.reflect.MemberUtils.getTotalTransformationCost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static float getTotalTransformationCost(java.lang.Class[] arg0, org.apache.commons.lang3.reflect.MemberUtils$Executable arg1) {
        // Байткод инструкций: 153
        // Числовые константы: 3.4028235E38, 0.001, 0.001, 0.001, 0.001
        // Вызовы методов: org.apache.commons.lang3.reflect.MemberUtils$Executable.getParameterTypes, org.apache.commons.lang3.reflect.MemberUtils$Executable.isVarArgs, org.apache.commons.lang3.reflect.MemberUtils.getObjectTransformationCost, java.lang.Class.isArray, java.lang.Class.getComponentType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static float getObjectTransformationCost(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 48
        // Числовые константы: 0.25, 1.5
        // Вызовы методов: java.lang.Class.isPrimitive, org.apache.commons.lang3.reflect.MemberUtils.getPrimitivePromotionCost, java.lang.Object.equals, java.lang.Class.isInterface, org.apache.commons.lang3.ClassUtils.isAssignable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static float getPrimitivePromotionCost(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 52
        // Числовые константы: 0.1, 0.1
        // Вызовы методов: java.lang.Class.isPrimitive, org.apache.commons.lang3.ClassUtils.wrapperToPrimitive и другие...
        // Доступ к полям: org.apache.commons.lang3.reflect.MemberUtils.ORDERED_PRIMITIVE_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static boolean isMatchingMethod(java.lang.reflect.Method arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.reflect.MemberUtils$Executable.access$100, org.apache.commons.lang3.reflect.MemberUtils.isMatchingExecutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isMatchingConstructor(java.lang.reflect.Constructor arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.reflect.MemberUtils$Executable.access$000, org.apache.commons.lang3.reflect.MemberUtils.isMatchingExecutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isMatchingExecutable(org.apache.commons.lang3.reflect.MemberUtils$Executable arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: org.apache.commons.lang3.reflect.MemberUtils$Executable.getParameterTypes, org.apache.commons.lang3.reflect.MemberUtils$Executable.isVarArgs, org.apache.commons.lang3.ClassUtils.isAssignable, java.lang.Class.getComponentType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
