package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeToken.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class TypeToken extends com.google.common.reflect.TypeCapture implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.lang.reflect.Type runtimeType;
    private transient com.google.common.reflect.TypeResolver typeResolver;

    // ========== МЕТОДЫ ==========

    protected TypeToken() {
        // Байткод инструкций: 20
        // Строковые константы: "Cannot construct a TypeToken f..."
        // Вызовы методов: com.google.common.reflect.TypeCapture.<init>, com.google.common.reflect.TypeToken.capture, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected TypeToken(java.lang.Class arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.reflect.TypeCapture.<init>, com.google.common.reflect.TypeCapture.capture, com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.resolveType
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TypeToken(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.reflect.TypeCapture.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.reflect.TypeToken method7(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken$SimpleTypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.reflect.TypeToken method7(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken$SimpleTypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Class getRawType() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.reflect.TypeToken.getRawTypes, com.google.common.collect.ImmutableSet.iterator, com.google.common.collect.UnmodifiableIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.reflect.Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken where(com.google.common.reflect.TypeParameter arg0, com.google.common.reflect.TypeToken arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.reflect.TypeResolver.<init>, com.google.common.reflect.TypeResolver$TypeVariableKey.<init>, com.google.common.collect.ImmutableMap.of, com.google.common.reflect.TypeResolver.where, com.google.common.reflect.TypeResolver.resolveType
        // Доступ к полям: com.google.common.reflect.TypeParameter.typeVariable, com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken where(com.google.common.reflect.TypeParameter arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.where
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken resolveType(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.reflect.TypeResolver.accordingTo, com.google.common.reflect.TypeResolver.resolveType, com.google.common.reflect.TypeToken.of
        // Доступ к полям: com.google.common.reflect.TypeToken.typeResolver, com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.reflect.Type[] resolveInPlace(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.reflect.TypeToken.resolveType, com.google.common.reflect.TypeToken.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.reflect.TypeToken resolveSupertype(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.reflect.TypeToken.resolveType
        // Доступ к полям: com.google.common.reflect.TypeToken.typeResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.google.common.reflect.TypeToken getGenericSuperclass() {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.reflect.TypeVariable.getBounds, com.google.common.reflect.TypeToken.boundAsSuperclass, java.lang.reflect.WildcardType.getUpperBounds, com.google.common.reflect.TypeToken.getRawType, java.lang.Class.getGenericSuperclass
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.reflect.TypeToken boundAsSuperclass(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.getRawType, java.lang.Class.isInterface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.google.common.collect.ImmutableList getGenericInterfaces() {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.reflect.TypeVariable.getBounds, com.google.common.reflect.TypeToken.boundsAsInterfaces, java.lang.reflect.WildcardType.getUpperBounds, com.google.common.collect.ImmutableList.builder, com.google.common.reflect.TypeToken.getRawType и другие...
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.ImmutableList boundsAsInterfaces(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.ImmutableList.builder, com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.getRawType, java.lang.Class.isInterface, com.google.common.collect.ImmutableList$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken$TypeSet getTypes() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken$TypeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken getSupertype(java.lang.Class arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "%s is not a super class of %s"
        // Вызовы методов: com.google.common.reflect.TypeToken.someRawTypeIsSubclassOf, com.google.common.base.Preconditions.checkArgument, java.lang.reflect.TypeVariable.getBounds, com.google.common.reflect.TypeToken.getSupertypeFromUpperBounds, java.lang.reflect.WildcardType.getUpperBounds
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken getSubtype(java.lang.Class arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Cannot get subtype of type var...", "%s isn't a subclass of %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.reflect.WildcardType.getLowerBounds, com.google.common.reflect.TypeToken.getSubtypeFromLowerBounds, com.google.common.reflect.TypeToken.isArray, com.google.common.reflect.TypeToken.getArraySubtype
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isSupertypeOf(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken.getType, com.google.common.reflect.TypeToken.isSubtypeOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSupertypeOf(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.getType, com.google.common.reflect.TypeToken.isSubtypeOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSubtypeOf(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken.getType, com.google.common.reflect.TypeToken.isSubtypeOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSubtypeOf(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.reflect.WildcardType.getLowerBounds, com.google.common.reflect.TypeToken.any, com.google.common.reflect.TypeToken$Bounds.isSupertypeOf, java.lang.reflect.WildcardType.getUpperBounds и другие...
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isArray() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.reflect.TypeToken.getComponentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isPrimitive() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Class.isPrimitive
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.reflect.TypeToken wrap() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.reflect.TypeToken.isPrimitive, com.google.common.primitives.Primitives.wrap, com.google.common.reflect.TypeToken.of
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isWrapper() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.Primitives.allWrapperTypes, java.util.Set.contains
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.reflect.TypeToken unwrap() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.reflect.TypeToken.isWrapper, com.google.common.primitives.Primitives.unwrap, com.google.common.reflect.TypeToken.of
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken getComponentType() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.reflect.Types.getComponentType, com.google.common.reflect.TypeToken.of
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.Invokable method(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "%s not declared by %s"
        // Вызовы методов: java.lang.reflect.Method.getDeclaringClass, com.google.common.reflect.TypeToken.someRawTypeIsSubclassOf, com.google.common.base.Preconditions.checkArgument, com.google.common.reflect.TypeToken$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.Invokable constructor(java.lang.reflect.Constructor arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "%s not declared by %s"
        // Вызовы методов: java.lang.reflect.Constructor.getDeclaringClass, com.google.common.reflect.TypeToken.getRawType, com.google.common.base.Preconditions.checkArgument, com.google.common.reflect.TypeToken$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Types.toString
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object writeReplace() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.reflect.TypeResolver.<init>, com.google.common.reflect.TypeResolver.resolveType, com.google.common.reflect.TypeToken.of
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.google.common.reflect.TypeToken rejectTypeVariables() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.reflect.TypeToken$3.<init>, com.google.common.reflect.TypeToken$3.visit
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean someRawTypeIsSubclassOf(java.lang.Class arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.reflect.TypeToken.getRawTypes, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSubtypeOfParameterizedType(java.lang.reflect.ParameterizedType arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.getRawType, com.google.common.reflect.TypeToken.someRawTypeIsSubclassOf, java.lang.Class.getTypeParameters, java.lang.reflect.ParameterizedType.getActualTypeArguments и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSubtypeOfArrayType(java.lang.reflect.GenericArrayType arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Class.isArray, java.lang.Class.getComponentType, com.google.common.reflect.TypeToken.of, java.lang.reflect.GenericArrayType.getGenericComponentType, com.google.common.reflect.TypeToken.isSubtypeOf
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSupertypeOfArray(java.lang.reflect.GenericArrayType arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Class.isArray, java.lang.Class.isAssignableFrom, java.lang.reflect.GenericArrayType.getGenericComponentType, com.google.common.reflect.TypeToken.of, java.lang.Class.getComponentType
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean method1(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.equals, java.lang.reflect.WildcardType.getUpperBounds, com.google.common.reflect.TypeToken.every, com.google.common.reflect.TypeToken$Bounds.isSupertypeOf, java.lang.reflect.WildcardType.getLowerBounds
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.google.common.reflect.TypeToken$Bounds every(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeToken$Bounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.reflect.TypeToken$Bounds any(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeToken$Bounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.ImmutableSet getRawTypes() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.ImmutableSet.builder, com.google.common.reflect.TypeToken$4.<init>, com.google.common.reflect.TypeToken$4.visit, com.google.common.collect.ImmutableSet$Builder.build
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isOwnedBySubtypeOf(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.reflect.TypeToken.getTypes, com.google.common.reflect.TypeToken$TypeSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.reflect.TypeToken.getOwnerTypeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.reflect.Type getOwnerTypeIfPresent() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.reflect.ParameterizedType.getOwnerType, java.lang.Class.getEnclosingClass
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.reflect.TypeToken toGenericType(java.lang.Class arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Class.isArray, java.lang.Class.getComponentType, com.google.common.reflect.TypeToken.toGenericType, com.google.common.reflect.Types.newArrayType, com.google.common.reflect.TypeToken.of и другие...
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.reflect.TypeToken getSupertypeFromUpperBounds(java.lang.Class arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 46
        // Строковые константы: " isn't a super type of "
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.isSubtypeOf, com.google.common.reflect.TypeToken.getSupertype, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.reflect.TypeToken getSubtypeFromLowerBounds(java.lang.Class arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 36
        // Строковые константы: " isn't a subclass of "
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.getSubtype, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.reflect.TypeToken getArraySupertype(java.lang.Class arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "%s isn't a super type of %s"
        // Вызовы методов: com.google.common.reflect.TypeToken.getComponentType, com.google.common.base.Preconditions.checkNotNull, java.lang.Class.getComponentType, com.google.common.reflect.TypeToken.getSupertype, com.google.common.reflect.TypeToken.newArrayClassOrGenericArrayType
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.reflect.TypeToken getArraySubtype(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.reflect.TypeToken.getComponentType, java.lang.Class.getComponentType, com.google.common.reflect.TypeToken.getSubtype, com.google.common.reflect.TypeToken.newArrayClassOrGenericArrayType, com.google.common.reflect.TypeToken.of
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.reflect.Type resolveTypeArgsForSubclass(java.lang.Class arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Class.getTypeParameters, com.google.common.reflect.TypeToken.getRawType, com.google.common.reflect.TypeToken.toGenericType, com.google.common.reflect.TypeToken.getSupertype, com.google.common.reflect.TypeResolver.<init>
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Type newArrayClassOrGenericArrayType(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Types$JavaVersion.newArrayType
        // Доступ к полям: com.google.common.reflect.Types$JavaVersion.JAVA7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.Type[] access$000(com.google.common.reflect.TypeToken arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.TypeToken.resolveInPlace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableSet access$200(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.TypeToken.getRawTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.Type access$400(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.TypeToken.runtimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TypeToken(java.lang.reflect.Type arg0, com.google.common.reflect.TypeToken$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
