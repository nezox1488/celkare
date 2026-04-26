package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/CallbackReference$DefaultCallbackProxy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class CallbackReference$DefaultCallbackProxy implements com.sun.jna.CallbackProxy {

    // ========== ПОЛЯ ==========
    private final java.lang.reflect.Method callbackMethod;
    private com.sun.jna.ToNativeConverter toNative;
    private final com.sun.jna.FromNativeConverter[] fromNative;
    private final java.lang.String encoding;
    final com.sun.jna.CallbackReference this$0;

    // ========== МЕТОДЫ ==========

    public CallbackReference$DefaultCallbackProxy(com.sun.jna.CallbackReference arg0, java.lang.reflect.Method arg1, com.sun.jna.TypeMapper arg2, java.lang.String arg3) {
        // Байткод инструкций: 106
        // Строковые константы: "Callback method is inaccessibl..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.reflect.Method.getParameterTypes, java.lang.reflect.Method.getReturnType, java.lang.Class.isAssignableFrom, com.sun.jna.NativeMappedConverter.getInstance и другие...
        // Доступ к полям: com.sun.jna.CallbackReference$DefaultCallbackProxy.this$0, com.sun.jna.CallbackReference$DefaultCallbackProxy.callbackMethod, com.sun.jna.CallbackReference$DefaultCallbackProxy.encoding, com.sun.jna.CallbackReference$DefaultCallbackProxy.fromNative, com.sun.jna.CallbackReference$DefaultCallbackProxy.toNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.Callback getCallback() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.CallbackReference.access$000
        // Доступ к полям: com.sun.jna.CallbackReference$DefaultCallbackProxy.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object invokeCallback(java.lang.Object[] arg0) {
        // Байткод инструкций: 128
        // Вызовы методов: java.lang.reflect.Method.getParameterTypes, com.sun.jna.CallbackParameterContext.<init>, com.sun.jna.FromNativeConverter.fromNative, com.sun.jna.CallbackReference$DefaultCallbackProxy.convertArgument, com.sun.jna.CallbackReference$DefaultCallbackProxy.getCallback и другие...
        // Доступ к полям: com.sun.jna.CallbackReference$DefaultCallbackProxy.callbackMethod, com.sun.jna.CallbackReference$DefaultCallbackProxy.fromNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object callback(java.lang.Object[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.jna.CallbackReference$DefaultCallbackProxy.invokeCallback, com.sun.jna.Native.getCallbackExceptionHandler, com.sun.jna.CallbackReference$DefaultCallbackProxy.getCallback, com.sun.jna.Callback$UncaughtExceptionHandler.uncaughtException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object convertArgument(java.lang.Object arg0, java.lang.Class arg1) {
        // Байткод инструкций: 133
        // Вызовы методов: com.sun.jna.Pointer.getString, com.sun.jna.Pointer.getWideString, com.sun.jna.WString.<init>, com.sun.jna.Pointer.getStringArray, com.sun.jna.Pointer.getWideStringArray и другие...
        // Доступ к полям: com.sun.jna.CallbackReference$DefaultCallbackProxy.encoding, java.lang.Boolean.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object convertResult(java.lang.Object arg0) {
        // Байткод инструкций: 122
        // Вызовы методов: com.sun.jna.CallbackResultContext.<init>, com.sun.jna.ToNativeConverter.toNative, java.lang.Object.getClass, java.lang.Class.isAssignableFrom, com.sun.jna.Structure.getPointer и другие...
        // Доступ к полям: com.sun.jna.CallbackReference$DefaultCallbackProxy.toNative, com.sun.jna.CallbackReference$DefaultCallbackProxy.callbackMethod, java.lang.Boolean.TYPE, java.lang.Boolean.TRUE, com.sun.jna.Function.INTEGER_TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class[] getParameterTypes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.Method.getParameterTypes
        // Доступ к полям: com.sun.jna.CallbackReference$DefaultCallbackProxy.callbackMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class getReturnType() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.reflect.Method.getReturnType
        // Доступ к полям: com.sun.jna.CallbackReference$DefaultCallbackProxy.callbackMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
