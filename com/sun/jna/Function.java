package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/Function.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Function extends com.sun.jna.Pointer {

    // ========== ПОЛЯ ==========
    public static final int MAX_NARGS = 256;
    public static final int C_CONVENTION = 0;
    public static final int ALT_CONVENTION = 63;
    private static final int MASK_CC = 63;
    public static final int THROW_LAST_ERROR = 64;
    public static final int USE_VARARGS = 384;
    static final java.lang.Integer INTEGER_TRUE;
    static final java.lang.Integer INTEGER_FALSE;
    private com.sun.jna.NativeLibrary library;
    private final java.lang.String functionName;
    final java.lang.String encoding;
    final int callFlags;
    final java.util.Map options;
    static final java.lang.String OPTION_INVOKING_METHOD = "invoking-method";
    private static final com.sun.jna.VarArgsChecker IS_VARARGS;

    // ========== МЕТОДЫ ==========

    public static com.sun.jna.Function getFunction(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.NativeLibrary.getInstance, com.sun.jna.NativeLibrary.getFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Function getFunction(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.NativeLibrary.getInstance, com.sun.jna.NativeLibrary.getFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Function getFunction(java.lang.String arg0, java.lang.String arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.NativeLibrary.getInstance, com.sun.jna.NativeLibrary.getFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Function getFunction(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Function.getFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Function getFunction(com.sun.jna.Pointer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Function.getFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Function getFunction(com.sun.jna.Pointer arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Function.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Function(com.sun.jna.NativeLibrary arg0, java.lang.String arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 66
        // Строковые константы: "Function name must not be null", "Error looking up function '", "': "
        // Вызовы методов: com.sun.jna.Pointer.<init>, com.sun.jna.Function.checkCallingConvention, java.lang.NullPointerException.<init>, com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.NativeLibrary.getSymbolAddress и другие...
        // Доступ к полям: com.sun.jna.Function.library, com.sun.jna.Function.functionName, com.sun.jna.Function.callFlags, com.sun.jna.NativeLibrary.options, com.sun.jna.Function.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Function(com.sun.jna.Pointer arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 45
        // Строковые константы: "Function address may not be nu..."
        // Вызовы методов: com.sun.jna.Pointer.<init>, com.sun.jna.Function.checkCallingConvention, java.lang.NullPointerException.<init>, com.sun.jna.Pointer.toString, com.sun.jna.Native.getDefaultStringEncoding
        // Доступ к полям: com.sun.jna.Pointer.peer, com.sun.jna.Function.functionName, com.sun.jna.Function.callFlags, com.sun.jna.Function.peer, java.util.Collections.EMPTY_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkCallingConvention(int arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 19
        // Строковые константы: "Unrecognized calling conventio..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.Function.functionName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCallingConvention() {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.jna.Function.callFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object invoke(java.lang.Class arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Function.invoke
        // Доступ к полям: com.sun.jna.Function.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invoke(java.lang.Class arg0, java.lang.Object[] arg1, java.util.Map arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "invoking-method"
        // Вызовы методов: java.util.Map.get, java.lang.reflect.Method.getParameterTypes, com.sun.jna.Function.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object invoke(java.lang.reflect.Method arg0, java.lang.Class[] arg1, java.lang.Class arg2, java.lang.Object[] arg3, java.util.Map arg4) {
        // Байткод инструкций: 279
        // Строковые константы: "Maximum argument count is 256", "type-mapper", "allow-objects"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, java.lang.System.arraycopy, java.util.Map.get, java.lang.Boolean.equals, com.sun.jna.Function.isVarArgs и другие...
        // Доступ к полям: java.lang.Boolean.TRUE, com.sun.jna.Pointer.SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object invoke(java.lang.Object[] arg0, java.lang.Class arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Function.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object invoke(java.lang.Object[] arg0, java.lang.Class arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 406
        // Строковые константы: "Return type ", " does not match result ", "Unsupported return type " и еще 1
        // Вызовы методов: com.sun.jna.Native.invokeVoid, com.sun.jna.Native.invokeInt, com.sun.jna.Function.valueOf, java.lang.Byte.valueOf, java.lang.Short.valueOf и другие...
        // Доступ к полям: com.sun.jna.Function.callFlags, java.lang.Void.TYPE, com.sun.jna.Function.peer, java.lang.Boolean.TYPE, java.lang.Byte.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.jna.Pointer invokePointer(int arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.jna.Native.invokePointer, com.sun.jna.Pointer.<init>
        // Доступ к полям: com.sun.jna.Function.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object convertArgument(java.lang.Object[] arg0, int arg1, java.lang.reflect.Method arg2, com.sun.jna.TypeMapper arg3, boolean arg4, java.lang.Class arg5) {
        // Байткод инструкций: 440
        // Строковые константы: "Function ", " declared Structure[] at param...", " but array of " и еще 10
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isAssignableFrom, com.sun.jna.NativeMappedConverter.getInstance, com.sun.jna.TypeMapper.getToNativeConverter, com.sun.jna.MethodParameterContext.<init> и другие...
        // Доступ к полям: com.sun.jna.Function.IS_VARARGS, java.lang.Boolean.TRUE, com.sun.jna.Function.INTEGER_TRUE, com.sun.jna.Function.INTEGER_FALSE, com.sun.jna.Function.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isPrimitiveArray(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.isArray, java.lang.Class.getComponentType, java.lang.Class.isPrimitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void invoke(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Function.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String invokeString(int arg0, java.lang.Object[] arg1, boolean arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.jna.Function.invokePointer, com.sun.jna.Pointer.getWideString, com.sun.jna.Pointer.getString
        // Доступ к полям: com.sun.jna.Function.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 37
        // Строковые константы: "native function ", "(", ")@0x" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.sun.jna.NativeLibrary.getName, java.lang.Long.toHexString, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.jna.Function.library, com.sun.jna.Function.functionName, com.sun.jna.Function.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeObject(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Function.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Pointer invokePointer(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Function.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String invokeString(java.lang.Object[] arg0, boolean arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.jna.Function.invoke, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int invokeInt(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Function.invoke, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long invokeLong(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Function.invoke, java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float invokeFloat(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Function.invoke, java.lang.Float.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double invokeDouble(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Function.invoke, java.lang.Double.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void invokeVoid(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Function.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.getClass, java.util.Map.equals
        // Доступ к полям: com.sun.jna.Function.callFlags, com.sun.jna.Function.options, com.sun.jna.Function.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.hashCode, com.sun.jna.Pointer.hashCode
        // Доступ к полям: com.sun.jna.Function.callFlags, com.sun.jna.Function.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Object[] concatenateVarArgs(java.lang.Object[] arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isArray, java.lang.Float.floatValue, java.lang.Double.valueOf, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isVarArgs(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.VarArgsChecker.isVarArgs
        // Доступ к полям: com.sun.jna.Function.IS_VARARGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int fixedArgs(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.VarArgsChecker.fixedArgs
        // Доступ к полям: com.sun.jna.Function.IS_VARARGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Boolean valueOf(boolean arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: java.lang.Boolean.TRUE, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
