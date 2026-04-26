package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/Native.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Native implements com.sun.jna.Version {

    // ========== ПОЛЯ ==========
    public static final java.lang.String DEFAULT_ENCODING;
    public static boolean DEBUG_LOAD;
    public static boolean DEBUG_JNA_LOAD;
    static java.lang.String jnidispatchPath;
    private static final java.util.Map typeOptions;
    private static final java.util.Map libraries;
    private static final java.lang.String _OPTION_ENCLOSING_LIBRARY = "enclosing-library";
    private static final com.sun.jna.Callback$UncaughtExceptionHandler DEFAULT_HANDLER;
    private static com.sun.jna.Callback$UncaughtExceptionHandler callbackExceptionHandler;
    public static final int POINTER_SIZE;
    public static final int LONG_SIZE;
    public static final int WCHAR_SIZE;
    public static final int SIZE_T_SIZE;
    public static final int BOOL_SIZE;
    private static final int TYPE_VOIDP = 0;
    private static final int TYPE_LONG = 1;
    private static final int TYPE_WCHAR_T = 2;
    private static final int TYPE_SIZE_T = 3;
    private static final int TYPE_BOOL = 4;
    static final int MAX_ALIGNMENT;
    static final int MAX_PADDING;
    private static final java.lang.Object finalizer;
    static final java.lang.String JNA_TMPLIB_PREFIX = "jna";
    private static java.util.Map registeredClasses;
    private static java.util.Map registeredLibraries;
    static final int CB_HAS_INITIALIZER = 1;
    private static final int CVT_UNSUPPORTED = -1;
    private static final int CVT_DEFAULT = 0;
    private static final int CVT_POINTER = 1;
    private static final int CVT_STRING = 2;
    private static final int CVT_STRUCTURE = 3;
    private static final int CVT_STRUCTURE_BYVAL = 4;
    private static final int CVT_BUFFER = 5;
    private static final int CVT_ARRAY_BYTE = 6;
    private static final int CVT_ARRAY_SHORT = 7;
    private static final int CVT_ARRAY_CHAR = 8;
    private static final int CVT_ARRAY_INT = 9;
    private static final int CVT_ARRAY_LONG = 10;
    private static final int CVT_ARRAY_FLOAT = 11;
    private static final int CVT_ARRAY_DOUBLE = 12;
    private static final int CVT_ARRAY_BOOLEAN = 13;
    private static final int CVT_BOOLEAN = 14;
    private static final int CVT_CALLBACK = 15;
    private static final int CVT_FLOAT = 16;
    private static final int CVT_NATIVE_MAPPED = 17;
    private static final int CVT_NATIVE_MAPPED_STRING = 18;
    private static final int CVT_NATIVE_MAPPED_WSTRING = 19;
    private static final int CVT_WSTRING = 20;
    private static final int CVT_INTEGER_TYPE = 21;
    private static final int CVT_POINTER_TYPE = 22;
    private static final int CVT_TYPE_MAPPER = 23;
    private static final int CVT_TYPE_MAPPER_STRING = 24;
    private static final int CVT_TYPE_MAPPER_WSTRING = 25;
    static final int CB_OPTION_DIRECT = 1;
    static final int CB_OPTION_IN_DLL = 2;
    private static final java.lang.ThreadLocal nativeThreadTerminationFlag;
    private static final java.util.Map nativeThreads;

    // ========== МЕТОДЫ ==========

    public static float parseVersion(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "."
        // Вызовы методов: java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.Float.parseFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static boolean isCompatibleVersion(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "\.", "\."
        // Вызовы методов: java.lang.String.split, java.lang.Integer.parseInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void dispose() {
        // Байткод инструкций: 11
        // Строковые константы: "jna.loaded", "false"
        // Вызовы методов: com.sun.jna.CallbackReference.disposeAll, com.sun.jna.Memory.disposeAll, com.sun.jna.NativeLibrary.disposeAll, com.sun.jna.Native.unregisterAll, java.lang.System.setProperty
        // Доступ к полям: com.sun.jna.Native.jnidispatchPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean deleteLibrary(java.io.File arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.File.delete, com.sun.jna.Native.markTemporaryFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private Native() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native void initIDs();

    public static synchronized native void setProtected(boolean arg0);

    public static synchronized native boolean isProtected();

    public static void setPreserveLastError(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean getPreserveLastError() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long getWindowID(java.awt.Window arg0) throws java.awt.HeadlessException {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Native$AWT.getWindowID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getComponentID(java.awt.Component arg0) throws java.awt.HeadlessException {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Native$AWT.getComponentID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static com.sun.jna.Pointer getWindowPointer(java.awt.Window arg0) throws java.awt.HeadlessException {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Native$AWT.getWindowID, com.sun.jna.Pointer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Pointer getComponentPointer(java.awt.Component arg0) throws java.awt.HeadlessException {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Native$AWT.getComponentID, com.sun.jna.Pointer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static native long getWindowHandle0(java.awt.Component arg0);

    public static com.sun.jna.Pointer getDirectBufferPointer(java.nio.Buffer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.Native._getDirectBufferPointer, com.sun.jna.Pointer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long _getDirectBufferPointer(java.nio.Buffer arg0);

    public static java.lang.String toString(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.Native.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 70
        // Строковые константы: "", "JNA Warning: Encoding '", "' is unsupported" и еще 2
        // Вызовы методов: java.lang.String.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(char[] arg0) {
        // Байткод инструкций: 32
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List toStringList(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Native.toStringList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List toStringList(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.String.<init>, java.util.List.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object loadLibrary(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object loadLibrary(java.lang.Class arg0, java.util.Map arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Native.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object loadLibrary(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Collections.emptyMap, com.sun.jna.Native.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object loadLibrary(java.lang.String arg0, java.lang.Class arg1, java.util.Map arg2) {
        // Байткод инструкций: 56
        // Строковые константы: "Interface (", ") of library=", " does not extend "
        // Вызовы методов: java.lang.Class.isAssignableFrom, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getSimpleName, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void loadLibraryInstance(java.lang.Class arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "Could not access instance of ", " (", ")"
        // Вызовы методов: java.util.Map.containsKey, java.lang.Class.getFields, java.lang.reflect.Field.getType, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isStatic и другие...
        // Доступ к полям: com.sun.jna.Native.libraries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Class findEnclosingLibraryClass(java.lang.Class arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "enclosing-library"
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, java.lang.Class.isAssignableFrom, com.sun.jna.CallbackReference.findCallbackClass, java.lang.Class.getDeclaringClass и другие...
        // Доступ к полям: com.sun.jna.Native.libraries, com.sun.jna.Native.typeOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map getLibraryOptions(java.lang.Class arg0) {
        // Байткод инструкций: 180
        // Строковые константы: "OPTIONS", "Null options field", "OPTIONS must be a public field..." и еще 10
        // Вызовы методов: java.util.Map.get, com.sun.jna.Native.findEnclosingLibraryClass, com.sun.jna.Native.loadLibraryInstance, java.util.Map.put, java.lang.Class.getField и другие...
        // Доступ к полям: com.sun.jna.Native.libraries, com.sun.jna.Native.typeOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lookupField(java.lang.Class arg0, java.lang.String arg1, java.lang.Class arg2) {
        // Байткод инструкций: 42
        // Строковые константы: " must be a public field of typ...", " (", "): "
        // Вызовы методов: java.lang.Class.getField, java.lang.reflect.Field.setAccessible, java.lang.reflect.Field.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.TypeMapper getTypeMapper(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "type-mapper"
        // Вызовы методов: com.sun.jna.Native.getLibraryOptions, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getStringEncoding(java.lang.Class arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "string-encoding"
        // Вызовы методов: com.sun.jna.Native.getLibraryOptions, java.util.Map.get, com.sun.jna.Native.getDefaultStringEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDefaultStringEncoding() {
        // Байткод инструкций: 4
        // Строковые константы: "jna.encoding"
        // Вызовы методов: java.lang.System.getProperty
        // Доступ к полям: com.sun.jna.Native.DEFAULT_ENCODING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getStructureAlignment(java.lang.Class arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "structure-alignment"
        // Вызовы методов: com.sun.jna.Native.getLibraryOptions, java.util.Map.get, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] getBytes(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.Native.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] getBytes(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "JNA Warning: Encoding '", "' is unsupported", "JNA Warning: Encoding with fal..." и еще 1
        // Вызовы методов: java.lang.String.getBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.Native.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.jna.Native.getBytes, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] toCharArray(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.String.toCharArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void loadNativeDispatchLibrary() {
        // Байткод инструкций: 262
        // Строковые константы: "jna.nounpack", "JNA Warning: IOException remov...", "jna.boot.library.name" и еще 24
        // Вызовы методов: java.lang.Boolean.getBoolean, com.sun.jna.Native.removeTemporaryFiles, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage и другие...
        // Доступ к полям: java.lang.System.err, java.io.File.pathSeparator, com.sun.jna.Native.DEBUG_JNA_LOAD, java.lang.System.out, com.sun.jna.Native.jnidispatchPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void loadNativeDispatchLibraryFromClasspath() {
        // Байткод инструкций: 92
        // Строковые константы: "/com/sun/jna/", "/", "jnidispatch" и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.System.mapLibraryName, java.lang.String.replace, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.sun.jna.Platform.RESOURCE_PREFIX, com.sun.jna.Native.DEBUG_JNA_LOAD, java.lang.System.out, com.sun.jna.Native.jnidispatchPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isUnpacked(java.io.File arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "jna"
        // Вызовы методов: java.io.File.getName, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.io.File extractFromResourcePath(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.extractFromResourcePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File extractFromResourcePath(java.lang.String arg0, java.lang.ClassLoader arg1) throws java.io.IOException {
        // Байткод инструкций: 336
        // Строковые константы: "jnidispatch", "Looking in classpath from ", " for " и еще 20
        // Вызовы методов: java.lang.String.indexOf, java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.Class.getClassLoader, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.sun.jna.Native.DEBUG_LOAD, com.sun.jna.Native.DEBUG_JNA_LOAD, java.lang.System.out, com.sun.jna.Platform.RESOURCE_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native int sizeof(int arg0);

    private static native java.lang.String getNativeVersion();

    private static native java.lang.String getAPIChecksum();

    public static native int getLastError();

    public static native void setLastError(int arg0);

    public static com.sun.jna.Library synchronizedLibrary(com.sun.jna.Library arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Library must be a proxy class", "Unrecognized proxy handler: "
        // Вызовы методов: java.lang.Object.getClass, java.lang.reflect.Proxy.isProxyClass, java.lang.IllegalArgumentException.<init>, java.lang.reflect.Proxy.getInvocationHandler, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getWebStartLibraryPath(java.lang.String arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "javawebstart.version"
        // Вызовы методов: java.lang.System.getProperty, java.lang.Class.getClassLoader, com.sun.jna.Native$4.<init>, java.security.AccessController.doPrivileged, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void markTemporaryFile(java.io.File arg0) {
        // Байткод инструкций: 27
        // Строковые константы: ".x"
        // Вызовы методов: java.io.File.getParentFile, java.lang.StringBuilder.<init>, java.io.File.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.io.File getTempDir() throws java.io.IOException {
        // Байткод инструкций: 87
        // Строковые константы: "jna.tmpdir", "java.io.tmpdir", "jna-" и еще 5
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>, java.io.File.mkdirs, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void removeTemporaryFiles() throws java.io.IOException {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.jna.Native.getTempDir, com.sun.jna.Native$5.<init>, java.io.File.listFiles, java.io.File.getName, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getNativeSize(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 71
        // Строковые константы: "Arrays of length zero not allo...", "The type "", "" is not supported: "
        // Вызовы методов: java.lang.Class.isArray, java.lang.reflect.Array.getLength, java.lang.reflect.Array.get, java.lang.Class.getComponentType, com.sun.jna.Native.getNativeSize и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getNativeSize(java.lang.Class arg0) {
        // Байткод инструкций: 143
        // Строковые константы: "Native size for type "", "" is unknown"
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.sun.jna.NativeMappedConverter.getInstance, com.sun.jna.NativeMappedConverter.nativeType, com.sun.jna.Structure.size, com.sun.jna.Native$Buffers.isBuffer и другие...
        // Доступ к полям: java.lang.Boolean.TYPE, java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Character.TYPE, com.sun.jna.Native.WCHAR_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isSupportedNativeType(java.lang.Class arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.sun.jna.Native.getNativeSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setCallbackExceptionHandler(com.sun.jna.Callback$UncaughtExceptionHandler arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Native.DEFAULT_HANDLER, com.sun.jna.Native.callbackExceptionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.jna.Callback$UncaughtExceptionHandler getCallbackExceptionHandler() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.jna.Native.callbackExceptionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void register(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Native.getCallingClass, com.sun.jna.Native.findDirectMappedClass, com.sun.jna.Native.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void register(com.sun.jna.NativeLibrary arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Native.getCallingClass, com.sun.jna.Native.findDirectMappedClass, com.sun.jna.Native.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Class findDirectMappedClass(java.lang.Class arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "$", "Can't determine class with nat...", ")"
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getModifiers, java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Class getCallingClass() {
        // Байткод инструкций: 27
        // Строковые константы: "The SecurityManager implementa...", "This method must be called fro..."
        // Вызовы методов: com.sun.jna.Native$6.<init>, com.sun.jna.Native$6.getClassContext, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setCallbackThreadInitializer(com.sun.jna.Callback arg0, com.sun.jna.CallbackThreadInitializer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.CallbackReference.setCallbackThreadInitializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterAll() {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: com.sun.jna.Native.registeredClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregister() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.getCallingClass, com.sun.jna.Native.findDirectMappedClass, com.sun.jna.Native.unregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregister(java.lang.Class arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Map.get, com.sun.jna.Native.unregister, java.util.Map.remove
        // Доступ к полям: com.sun.jna.Native.registeredClasses, com.sun.jna.Native.registeredLibraries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean registered(java.lang.Class arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.sun.jna.Native.registeredClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static native void unregister(java.lang.Class arg0, long[] arg1);

    static java.lang.String getSignature(java.lang.Class arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "[", "V", "Z" и еще 11
        // Вызовы методов: java.lang.Class.isArray, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getComponentType, com.sun.jna.Native.getSignature и другие...
        // Доступ к полям: java.lang.Void.TYPE, java.lang.Boolean.TYPE, java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Character.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String replace(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.indexOf, java.lang.StringBuilder.append, java.lang.String.substring, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getConversion(java.lang.Class arg0, com.sun.jna.TypeMapper arg1) {
        // Байткод инструкций: 246
        // Вызовы методов: com.sun.jna.TypeMapper.getFromNativeConverter, com.sun.jna.TypeMapper.getToNativeConverter, com.sun.jna.FromNativeConverter.nativeType, com.sun.jna.ToNativeConverter.nativeType, java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: java.lang.Boolean.TYPE, java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Character.TYPE, java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void register(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "classloader"
        // Вызовы методов: java.lang.Class.getClassLoader, java.util.Collections.singletonMap, com.sun.jna.NativeLibrary.getInstance, com.sun.jna.Native.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void register(java.lang.Class arg0, com.sun.jna.NativeLibrary arg1) {
        // Байткод инструкций: 467
        // Строковые константы: "type-mapper", "(", " is not a supported return typ..." и еще 9
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.util.ArrayList.<init>, com.sun.jna.NativeLibrary.getOptions, java.util.Map.get, com.sun.jna.Native.cacheOptions и другие...
        // Доступ к полям: com.sun.jna.Pointer.peer, com.sun.jna.Function.peer, com.sun.jna.Function.encoding, com.sun.jna.Native.registeredClasses, com.sun.jna.Native.registeredLibraries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Map cacheOptions(java.lang.Class arg0, java.util.Map arg1, java.lang.Object arg2) {
        // Байткод инструкций: 84
        // Строковые константы: "enclosing-library"
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put, java.lang.ref.WeakReference.<init>, java.lang.Class.isInterface, java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: com.sun.jna.Native.libraries, com.sun.jna.Native.typeOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long registerMethod(java.lang.Class arg0, java.lang.String arg1, java.lang.String arg2, int[] arg3, long[] arg4, long[] arg5, int arg6, long arg7, long arg8, java.lang.reflect.Method arg9, long arg10, int arg11, boolean arg12, com.sun.jna.ToNativeConverter[] arg13, com.sun.jna.FromNativeConverter arg14, java.lang.String arg15);

    private static com.sun.jna.NativeMapped fromNative(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.NativeMappedConverter.getInstance, com.sun.jna.FromNativeContext.<init>, com.sun.jna.NativeMappedConverter.fromNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.jna.NativeMapped fromNative(java.lang.reflect.Method arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.reflect.Method.getReturnType, com.sun.jna.NativeMappedConverter.getInstance, com.sun.jna.MethodResultContext.<init>, com.sun.jna.NativeMappedConverter.fromNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class nativeType(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.NativeMappedConverter.getInstance, com.sun.jna.NativeMappedConverter.nativeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object toNative(com.sun.jna.ToNativeConverter arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.ToNativeContext.<init>, com.sun.jna.ToNativeConverter.toNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object fromNative(com.sun.jna.FromNativeConverter arg0, java.lang.Object arg1, java.lang.reflect.Method arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.reflect.Method.getReturnType, com.sun.jna.MethodResultContext.<init>, com.sun.jna.FromNativeConverter.fromNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ffi_prep_cif(int arg0, int arg1, long arg2, long arg3);

    public static native void ffi_call(long arg0, long arg1, long arg2, long arg3);

    public static native long ffi_prep_closure(long arg0, com.sun.jna.Native$ffi_callback arg1);

    public static native void ffi_free_closure(long arg0);

    static native int initialize_ffi_type(long arg0);

    public static void main(java.lang.String[] arg0) {
        // Байткод инструкций: 102
        // Строковые константы: "Java Native Access (JNA)", "4.4.0", "4.4.0 (package information mis..." и еще 12
        // Вызовы методов: java.lang.Class.getPackage, java.lang.Package.getSpecificationTitle, java.lang.Package.getSpecificationVersion, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: java.lang.System.out, com.sun.jna.Platform.RESOURCE_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static synchronized native void freeNativeCallback(long arg0);

    static synchronized native long createNativeCallback(com.sun.jna.Callback arg0, java.lang.reflect.Method arg1, java.lang.Class[] arg2, java.lang.Class arg3, int arg4, int arg5, java.lang.String arg6);

    static native int invokeInt(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3);

    static native long invokeLong(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3);

    static native void invokeVoid(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3);

    static native float invokeFloat(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3);

    static native double invokeDouble(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3);

    static native long invokePointer(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3);

    private static native void invokeStructure(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3, long arg4, long arg5);

    static com.sun.jna.Structure invokeStructure(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3, com.sun.jna.Structure arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.jna.Structure.getPointer, com.sun.jna.Structure.getTypeInfo, com.sun.jna.Native.invokeStructure
        // Доступ к полям: com.sun.jna.Pointer.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static native java.lang.Object invokeObject(com.sun.jna.Function arg0, long arg1, int arg2, java.lang.Object[] arg3);

    static long open(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static native long open(java.lang.String arg0, int arg1);

    static native void close(long arg0);

    static native long findSymbol(long arg0, java.lang.String arg1);

    static native long indexOf(com.sun.jna.Pointer arg0, long arg1, long arg2, byte arg3);

    static native void read(com.sun.jna.Pointer arg0, long arg1, long arg2, byte[] arg3, int arg4, int arg5);

    static native void read(com.sun.jna.Pointer arg0, long arg1, long arg2, short[] arg3, int arg4, int arg5);

    static native void read(com.sun.jna.Pointer arg0, long arg1, long arg2, char[] arg3, int arg4, int arg5);

    static native void read(com.sun.jna.Pointer arg0, long arg1, long arg2, int[] arg3, int arg4, int arg5);

    static native void read(com.sun.jna.Pointer arg0, long arg1, long arg2, long[] arg3, int arg4, int arg5);

    static native void read(com.sun.jna.Pointer arg0, long arg1, long arg2, float[] arg3, int arg4, int arg5);

    static native void read(com.sun.jna.Pointer arg0, long arg1, long arg2, double[] arg3, int arg4, int arg5);

    static native void write(com.sun.jna.Pointer arg0, long arg1, long arg2, byte[] arg3, int arg4, int arg5);

    static native void write(com.sun.jna.Pointer arg0, long arg1, long arg2, short[] arg3, int arg4, int arg5);

    static native void write(com.sun.jna.Pointer arg0, long arg1, long arg2, char[] arg3, int arg4, int arg5);

    static native void write(com.sun.jna.Pointer arg0, long arg1, long arg2, int[] arg3, int arg4, int arg5);

    static native void write(com.sun.jna.Pointer arg0, long arg1, long arg2, long[] arg3, int arg4, int arg5);

    static native void write(com.sun.jna.Pointer arg0, long arg1, long arg2, float[] arg3, int arg4, int arg5);

    static native void write(com.sun.jna.Pointer arg0, long arg1, long arg2, double[] arg3, int arg4, int arg5);

    static native byte getByte(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static native char getChar(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static native short getShort(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static native int getInt(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static native long getLong(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static native float getFloat(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static native double getDouble(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static com.sun.jna.Pointer getPointer(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.Native._getPointer, com.sun.jna.Pointer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long _getPointer(long arg0);

    static native java.lang.String getWideString(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static java.lang.String getString(com.sun.jna.Pointer arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.Native.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getString(com.sun.jna.Pointer arg0, long arg1, java.lang.String arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.jna.Native.getStringBytes, java.lang.String.<init>
        // Доступ к полям: com.sun.jna.Pointer.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static native byte[] getStringBytes(com.sun.jna.Pointer arg0, long arg1, long arg2);

    static native void setMemory(com.sun.jna.Pointer arg0, long arg1, long arg2, long arg3, byte arg4);

    static native void setByte(com.sun.jna.Pointer arg0, long arg1, long arg2, byte arg3);

    static native void setShort(com.sun.jna.Pointer arg0, long arg1, long arg2, short arg3);

    static native void setChar(com.sun.jna.Pointer arg0, long arg1, long arg2, char arg3);

    static native void setInt(com.sun.jna.Pointer arg0, long arg1, long arg2, int arg3);

    static native void setLong(com.sun.jna.Pointer arg0, long arg1, long arg2, long arg3);

    static native void setFloat(com.sun.jna.Pointer arg0, long arg1, long arg2, float arg3);

    static native void setDouble(com.sun.jna.Pointer arg0, long arg1, long arg2, double arg3);

    static native void setPointer(com.sun.jna.Pointer arg0, long arg1, long arg2, long arg3);

    static native void setWideString(com.sun.jna.Pointer arg0, long arg1, long arg2, java.lang.String arg3);

    static native java.nio.ByteBuffer getDirectByteBuffer(com.sun.jna.Pointer arg0, long arg1, long arg2, long arg3);

    public static native long malloc(long arg0);

    public static native void free(long arg0);

    public static native java.nio.ByteBuffer getDirectByteBuffer(long arg0, long arg1);

    public static void detach(boolean arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Thread.currentThread, java.util.Map.remove, java.lang.ThreadLocal.get, com.sun.jna.Native.setDetachState, java.util.Map.containsKey
        // Доступ к полям: com.sun.jna.Native.nativeThreads, com.sun.jna.Native.nativeThreadTerminationFlag, com.sun.jna.Pointer.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.jna.Pointer getTerminationFlag(java.lang.Thread arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.sun.jna.Native.nativeThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native void setDetachState(boolean arg0, long arg1);

    static void access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.jna.Native.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
