package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/CallbackReference.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CallbackReference extends java.lang.ref.WeakReference {

    // ========== ПОЛЯ ==========
    static final java.util.Map callbackMap;
    static final java.util.Map directCallbackMap;
    static final java.util.Map pointerCallbackMap;
    static final java.util.Map allocations;
    private static final java.util.Map allocatedMemory;
    private static final java.lang.reflect.Method PROXY_CALLBACK_METHOD;
    private static final java.util.Map initializers;
    com.sun.jna.Pointer cbstruct;
    com.sun.jna.Pointer trampoline;
    com.sun.jna.CallbackProxy proxy;
    java.lang.reflect.Method method;
    int callingConvention;

    // ========== МЕТОДЫ ==========

    static com.sun.jna.CallbackThreadInitializer setCallbackThreadInitializer(com.sun.jna.Callback arg0, com.sun.jna.CallbackThreadInitializer arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Map.put, java.util.Map.remove
        // Доступ к полям: com.sun.jna.CallbackReference.initializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.ThreadGroup initializeThread(com.sun.jna.Callback arg0, com.sun.jna.CallbackReference$AttachOptions arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.jna.CallbackReference$DefaultCallbackProxy.getCallback, java.util.Map.get, com.sun.jna.CallbackThreadInitializer.getThreadGroup, com.sun.jna.CallbackThreadInitializer.getName, com.sun.jna.CallbackThreadInitializer.isDaemon и другие...
        // Доступ к полям: com.sun.jna.CallbackReference.initializers, com.sun.jna.CallbackReference$AttachOptions.name, com.sun.jna.CallbackReference$AttachOptions.daemon, com.sun.jna.CallbackReference$AttachOptions.detach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Callback getCallback(java.lang.Class arg0, com.sun.jna.Pointer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.CallbackReference.getCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.jna.Callback getCallback(java.lang.Class arg0, com.sun.jna.Pointer arg1, boolean arg2) {
        // Байткод инструкций: 137
        // Строковые константы: "Callback type must be an inter...", "Pointer ", " already mapped to " и еще 2
        // Вызовы методов: java.lang.Class.isInterface, java.lang.IllegalArgumentException.<init>, java.util.Map.get, java.lang.ref.Reference.get, java.lang.Object.getClass и другие...
        // Доступ к полям: com.sun.jna.CallbackReference.directCallbackMap, com.sun.jna.CallbackReference.callbackMap, com.sun.jna.CallbackReference.pointerCallbackMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CallbackReference(com.sun.jna.Callback arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 284
        // Строковые константы: "Callback argument ", " requires custom type conversi...", "Callback return type " и еще 1
        // Вызовы методов: java.lang.ref.WeakReference.<init>, java.lang.Object.getClass, com.sun.jna.Native.getTypeMapper, com.sun.jna.Platform.isPPC, com.sun.jna.CallbackReference.getCallbackMethod и другие...
        // Доступ к полям: com.sun.jna.CallbackReference.callingConvention, java.lang.Float.TYPE, java.lang.Double.TYPE, com.sun.jna.CallbackReference.method, com.sun.jna.CallbackReference.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Class getNativeType(java.lang.Class arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.sun.jna.Structure.validate, com.sun.jna.NativeMappedConverter.getInstance, com.sun.jna.NativeMappedConverter.nativeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Method checkMethod(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Method signature exceeds the m..."
        // Вызовы методов: java.lang.reflect.Method.getParameterTypes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Class findCallbackClass(java.lang.Class arg0) {
        // Байткод инструкций: 70
        // Строковые константы: " is not derived from com.sun.j..."
        // Вызовы методов: java.lang.Class.isAssignableFrom, java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Method getCallbackMethod(com.sun.jna.Callback arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.getClass, com.sun.jna.CallbackReference.findCallbackClass, com.sun.jna.CallbackReference.getCallbackMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Method getCallbackMethod(java.lang.Class arg0) {
        // Байткод инструкций: 85
        // Строковые константы: "callback", "Callback must implement a sing..."
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.lang.Class.getMethods, java.util.Arrays.asList, java.util.HashSet.<init>, java.util.Set.retainAll и другие...
        // Доступ к полям: com.sun.jna.Callback.FORBIDDEN_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setCallbackOptions(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Pointer.setInt
        // Доступ к полям: com.sun.jna.CallbackReference.cbstruct, com.sun.jna.Pointer.SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.Pointer getTrampoline() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.jna.Pointer.getPointer
        // Доступ к полям: com.sun.jna.CallbackReference.trampoline, com.sun.jna.CallbackReference.cbstruct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void finalize() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.CallbackReference.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void dispose() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.jna.Native.freeNativeCallback, java.util.Map.remove
        // Доступ к полям: com.sun.jna.CallbackReference.cbstruct, com.sun.jna.Pointer.peer, com.sun.jna.CallbackReference.allocatedMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void disposeAll() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.keySet, java.util.LinkedList.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.jna.CallbackReference.allocatedMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.jna.Callback getCallback() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.CallbackReference.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.jna.Pointer getNativeFunctionPointer(com.sun.jna.Callback arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.getClass, java.lang.reflect.Proxy.isProxyClass, java.lang.reflect.Proxy.getInvocationHandler, com.sun.jna.CallbackReference$NativeFunctionHandler.getPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Pointer getFunctionPointer(com.sun.jna.Callback arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.CallbackReference.getFunctionPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.jna.Pointer getFunctionPointer(com.sun.jna.Callback arg0, boolean arg1) {
        // Байткод инструкций: 103
        // Строковые константы: "calling-convention", "calling-convention"
        // Вызовы методов: com.sun.jna.CallbackReference.getNativeFunctionPointer, java.lang.Object.getClass, com.sun.jna.Native.getLibraryOptions, java.util.Map.containsKey, java.util.Map.get и другие...
        // Доступ к полям: com.sun.jna.CallbackReference.directCallbackMap, com.sun.jna.CallbackReference.callbackMap, com.sun.jna.CallbackReference.pointerCallbackMap, com.sun.jna.CallbackReference.initializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isAllowableNativeType(java.lang.Class arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: java.lang.Void.TYPE, java.lang.Boolean.TYPE, java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Character.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.sun.jna.Pointer getNativeString(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.toString, com.sun.jna.NativeString.<init>, java.util.Map.put, com.sun.jna.NativeString.getPointer
        // Доступ к полям: com.sun.jna.CallbackReference.allocations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.jna.Callback access$000(com.sun.jna.CallbackReference arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.CallbackReference.getCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.jna.Pointer access$100(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.CallbackReference.getNativeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
