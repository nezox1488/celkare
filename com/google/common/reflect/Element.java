package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/Element.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Element extends java.lang.reflect.AccessibleObject implements java.lang.reflect.Member {

    // ========== ПОЛЯ ==========
    private final java.lang.reflect.AccessibleObject accessibleObject;
    private final java.lang.reflect.Member member;

    // ========== МЕТОДЫ ==========

    Element(java.lang.reflect.AccessibleObject arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.reflect.AccessibleObject.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.reflect.Element.accessibleObject, com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.reflect.TypeToken getOwnerType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getDeclaringClass, com.google.common.reflect.TypeToken.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isAnnotationPresent(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.AccessibleObject.isAnnotationPresent
        // Доступ к полям: com.google.common.reflect.Element.accessibleObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.annotation.Annotation getAnnotation(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.AccessibleObject.getAnnotation
        // Доступ к полям: com.google.common.reflect.Element.accessibleObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.annotation.Annotation[] getAnnotations() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.AccessibleObject.getAnnotations
        // Доступ к полям: com.google.common.reflect.Element.accessibleObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.annotation.Annotation[] getDeclaredAnnotations() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.AccessibleObject.getDeclaredAnnotations
        // Доступ к полям: com.google.common.reflect.Element.accessibleObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAccessible(boolean arg0) throws java.lang.SecurityException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.AccessibleObject.setAccessible
        // Доступ к полям: com.google.common.reflect.Element.accessibleObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isAccessible() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.AccessibleObject.isAccessible
        // Доступ к полям: com.google.common.reflect.Element.accessibleObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Class getDeclaringClass() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.Member.getDeclaringClass
        // Доступ к полям: com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.Member.getName
        // Доступ к полям: com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getModifiers() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.Member.getModifiers
        // Доступ к полям: com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isSynthetic() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.Member.isSynthetic
        // Доступ к полям: com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isPublic() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isPublic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isProtected() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isProtected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isPackagePrivate() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.reflect.Element.isPrivate, com.google.common.reflect.Element.isPublic, com.google.common.reflect.Element.isProtected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isPrivate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isPrivate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isStatic() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isStatic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isFinal() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAbstract() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isAbstract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isNative() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSynchronized() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isSynchronized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean isVolatile() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isVolatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean isTransient() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.getModifiers, java.lang.reflect.Modifier.isTransient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.reflect.Element.getOwnerType, com.google.common.reflect.TypeToken.equals, java.lang.Object.equals
        // Доступ к полям: com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.google.common.reflect.Element.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
