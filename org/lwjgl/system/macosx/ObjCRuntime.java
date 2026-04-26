package org.lwjgl.system.macosx;

// Декомпилировано с демаппингом из: org/lwjgl/system/macosx/ObjCRuntime.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjCRuntime {

    // ========== ПОЛЯ ==========
    public static final long nil = 0;
    public static final byte YES = 1;
    public static final byte NO = 0;
    public static final char _C_ID = 64;
    public static final char _C_CLASS = 35;
    public static final char _C_SEL = 58;
    public static final char _C_CHR = 99;
    public static final char _C_UCHR = 67;
    public static final char _C_SHT = 115;
    public static final char _C_USHT = 83;
    public static final char _C_INT = 105;
    public static final char _C_UINT = 73;
    public static final char _C_LNG = 108;
    public static final char _C_ULNG = 76;
    public static final char _C_LNG_LNG = 113;
    public static final char _C_ULNG_LNG = 81;
    public static final char _C_FLT = 102;
    public static final char _C_DBL = 100;
    public static final char _C_BFLD = 98;
    public static final char _C_BOOL = 66;
    public static final char _C_VOID = 118;
    public static final char _C_UNDEF = 63;
    public static final char _C_PTR = 94;
    public static final char _C_CHARPTR = 42;
    public static final char _C_ATOM = 37;
    public static final char _C_ARY_B = 91;
    public static final char _C_ARY_E = 93;
    public static final char _C_UNION_B = 40;
    public static final char _C_UNION_E = 41;
    public static final char _C_STRUCT_B = 123;
    public static final char _C_STRUCT_E = 125;
    public static final char _C_VECTOR = 33;
    public static final char _C_CONST = 114;
    public static final int OBJC_ASSOCIATION_ASSIGN = 0;
    public static final int OBJC_ASSOCIATION_RETAIN_NONATOMIC = 1;
    public static final int OBJC_ASSOCIATION_COPY_NONATOMIC = 3;
    public static final int OBJC_ASSOCIATION_RETAIN = 1401;
    public static final int OBJC_ASSOCIATION_COPY = 1403;
    private static final org.lwjgl.system.SharedLibrary OBJC;

    // ========== МЕТОДЫ ==========

    protected ObjCRuntime() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.system.SharedLibrary getLibrary() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime.OBJC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long object_copy(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_copy, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_dispose(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_dispose, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_getClass(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_setClass(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_setClass, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobject_getClassName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_getClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String object_getClassName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nobject_getClassName, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long object_getIndexedIvars(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_getIndexedIvars, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_getIvar(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_getIvar, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void object_setIvar(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_setIvar, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nobject_setInstanceVariable(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_setInstanceVariable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_setInstanceVariable(long arg0, java.nio.ByteBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobject_setInstanceVariable
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_setInstanceVariable(long arg0, java.lang.CharSequence arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryUtil.memAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobject_getInstanceVariable(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.object_getInstanceVariable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_getInstanceVariable(long arg0, java.nio.ByteBuffer arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobject_getInstanceVariable
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long object_getInstanceVariable(long arg0, java.lang.CharSequence arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_getClass(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getClass(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getClass
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getClass(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_getMetaClass(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_getMetaClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getMetaClass(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getMetaClass
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getMetaClass(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getMetaClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_lookUpClass(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_lookUpClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_lookUpClass(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_lookUpClass
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_lookUpClass(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_lookUpClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_getRequiredClass(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_getRequiredClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getRequiredClass(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getRequiredClass
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getRequiredClass(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getRequiredClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int nobjc_getClassList(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePI
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_getClassList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int objc_getClassList(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getClassList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nobjc_copyClassList(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_copyClassList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer objc_copyClassList() {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_copyClassList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nclass_getName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String class_getName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nclass_getName, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean class_isMetaClass(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_isMetaClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long class_getSuperclass(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getSuperclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int class_getVersion(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePI
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getVersion, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void class_setVersion(long arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_setVersion, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long class_getInstanceSize(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getInstanceSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nclass_getInstanceVariable(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getInstanceVariable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getInstanceVariable(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_getInstanceVariable
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getInstanceVariable(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_getInstanceVariable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nclass_getClassVariable(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getClassVariable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getClassVariable(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_getClassVariable
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getClassVariable(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_getClassVariable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nclass_copyIvarList(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_copyIvarList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer class_copyIvarList(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_copyIvarList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long class_getInstanceMethod(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getInstanceMethod, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getClassMethod(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getClassMethod, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getMethodImplementation(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getMethodImplementation, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean class_respondsToSelector(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_respondsToSelector, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nclass_copyMethodList(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_copyMethodList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer class_copyMethodList(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_copyMethodList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean class_conformsToProtocol(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_conformsToProtocol, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nclass_copyProtocolList(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_copyProtocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer class_copyProtocolList(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_copyProtocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nclass_getProperty(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getProperty(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_getProperty
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_getProperty(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nclass_copyPropertyList(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_copyPropertyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer class_copyPropertyList(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_copyPropertyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nclass_getIvarLayout(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getIvarLayout, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String class_getIvarLayout(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nclass_getIvarLayout, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nclass_getWeakIvarLayout(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getWeakIvarLayout, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String class_getWeakIvarLayout(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nclass_getWeakIvarLayout, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean nclass_addMethod(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_addMethod, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean class_addMethod(long arg0, long arg1, long arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_addMethod
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean class_addMethod(long arg0, long arg1, long arg2, java.lang.CharSequence arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_addMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nclass_replaceMethod(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_replaceMethod, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_replaceMethod(long arg0, long arg1, long arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_replaceMethod
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long class_replaceMethod(long arg0, long arg1, long arg2, java.lang.CharSequence arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_replaceMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean nclass_addIvar(long arg0, long arg1, long arg2, byte arg3, long arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_addIvar, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean class_addIvar(long arg0, java.nio.ByteBuffer arg1, long arg2, byte arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_addIvar
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean class_addIvar(long arg0, java.lang.CharSequence arg1, long arg2, byte arg3, java.lang.CharSequence arg4) {
        // Байткод инструкций: 43
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_addIvar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean class_addProtocol(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_addProtocol, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean nclass_addProperty(long arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.ObjCPropertyAttribute.validate, org.lwjgl.system.JNI.invokePPPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_addProperty, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean class_addProperty(long arg0, java.nio.ByteBuffer arg1, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.address, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.remaining, org.lwjgl.system.macosx.ObjCRuntime.nclass_addProperty
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean class_addProperty(long arg0, java.lang.CharSequence arg1, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nclass_replaceProperty(long arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.ObjCPropertyAttribute.validate, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_replaceProperty, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void class_replaceProperty(long arg0, java.nio.ByteBuffer arg1, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.address, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.remaining, org.lwjgl.system.macosx.ObjCRuntime.nclass_replaceProperty
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void class_replaceProperty(long arg0, java.lang.CharSequence arg1, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nclass_setIvarLayout(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_setIvarLayout, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void class_setIvarLayout(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_setIvarLayout
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void class_setIvarLayout(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_setIvarLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nclass_setWeakIvarLayout(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_setWeakIvarLayout, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void class_setWeakIvarLayout(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_setWeakIvarLayout
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void class_setWeakIvarLayout(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nclass_setWeakIvarLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long class_createInstance(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_createInstance, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_constructInstance(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_constructInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_constructInstance(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.class_getInstanceSize, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.macosx.ObjCRuntime.nobjc_constructInstance
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_destructInstance(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_destructInstance, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_allocateClassPair(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.invokePPPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_allocateClassPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_allocateClassPair(long arg0, java.nio.ByteBuffer arg1, long arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_allocateClassPair
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_allocateClassPair(long arg0, java.lang.CharSequence arg1, long arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_allocateClassPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void objc_registerClassPair(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_registerClassPair, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void objc_disposeClassPair(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_disposeClassPair, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long method_getName(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_getName, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long method_getImplementation(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_getImplementation, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nmethod_getTypeEncoding(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_getTypeEncoding, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String method_getTypeEncoding(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nmethod_getTypeEncoding, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int method_getNumberOfArguments(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePI
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_getNumberOfArguments, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nmethod_copyReturnType(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_copyReturnType, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String method_copyReturnType(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nmethod_copyReturnType, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nmethod_copyArgumentType(long arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_copyArgumentType, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String method_copyArgumentType(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nmethod_copyArgumentType, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nmethod_getReturnType(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_getReturnType, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void method_getReturnType(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.macosx.ObjCRuntime.nmethod_getReturnType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String method_getReturnType(long arg0, long arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.malloc, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nmethod_getReturnType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nmethod_getArgumentType(long arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_getArgumentType, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void method_getArgumentType(long arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.macosx.ObjCRuntime.nmethod_getArgumentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String method_getArgumentType(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.malloc, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nmethod_getArgumentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long method_setImplementation(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_setImplementation, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void method_exchangeImplementations(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.method_exchangeImplementations, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nivar_getName(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.ivar_getName, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String ivar_getName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nivar_getName, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nivar_getTypeEncoding(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.ivar_getTypeEncoding, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String ivar_getTypeEncoding(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nivar_getTypeEncoding, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long ivar_getOffset(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.ivar_getOffset, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nproperty_getName(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.property_getName, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String property_getName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nproperty_getName, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nproperty_getAttributes(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.property_getAttributes, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String property_getAttributes(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nproperty_getAttributes, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nproperty_copyAttributeList(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.property_copyAttributeList, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer property_copyAttributeList(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nproperty_copyAttributeList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nproperty_copyAttributeValue(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.property_copyAttributeValue, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String property_copyAttributeValue(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nproperty_copyAttributeValue, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String property_copyAttributeValue(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nproperty_copyAttributeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nobjc_getProtocol(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_getProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getProtocol(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getProtocol
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_getProtocol(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_getProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_copyProtocolList(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_copyProtocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer objc_copyProtocolList() {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_copyProtocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean protocol_conformsToProtocol(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_conformsToProtocol, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean protocol_isEqual(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_isEqual, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nprotocol_getName(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_getName, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String protocol_getName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nprotocol_getName, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nprotocol_getMethodDescription(long arg0, long arg1, boolean arg2, boolean arg3, long arg4, long arg5);

    public static void nprotocol_getMethodDescription(long arg0, long arg1, boolean arg2, boolean arg3, long arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_getMethodDescription
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_getMethodDescription, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.system.macosx.ObjCMethodDescription protocol_getMethodDescription(long arg0, long arg1, boolean arg2, boolean arg3, org.lwjgl.system.macosx.ObjCMethodDescription arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.macosx.ObjCMethodDescription.address, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_getMethodDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nprotocol_copyMethodDescriptionList(long arg0, boolean arg1, boolean arg2, long arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_copyMethodDescriptionList, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.system.macosx.ObjCMethodDescription$Buffer protocol_copyMethodDescriptionList(long arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_copyMethodDescriptionList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nprotocol_getProperty(long arg0, long arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_getProperty, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long protocol_getProperty(long arg0, java.nio.ByteBuffer arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_getProperty
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long protocol_getProperty(long arg0, java.lang.CharSequence arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nprotocol_copyPropertyList(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_copyPropertyList, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer protocol_copyPropertyList(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_copyPropertyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nprotocol_copyProtocolList(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_copyProtocolList, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer protocol_copyProtocolList(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_copyProtocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nobjc_allocateProtocol(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_allocateProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_allocateProtocol(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_allocateProtocol
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_allocateProtocol(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_allocateProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void objc_registerProtocol(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_registerProtocol, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nprotocol_addMethodDescription(long arg0, long arg1, long arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_addMethodDescription, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void protocol_addMethodDescription(long arg0, long arg1, java.nio.ByteBuffer arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_addMethodDescription
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void protocol_addMethodDescription(long arg0, long arg1, java.lang.CharSequence arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_addMethodDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void protocol_addProtocol(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_addProtocol, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nprotocol_addProperty(long arg0, long arg1, long arg2, int arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.ObjCPropertyAttribute.validate, org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.protocol_addProperty, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void protocol_addProperty(long arg0, java.nio.ByteBuffer arg1, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.address, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.remaining, org.lwjgl.system.macosx.ObjCRuntime.nprotocol_addProperty
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void protocol_addProperty(long arg0, java.lang.CharSequence arg1, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCPropertyAttribute$Buffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nobjc_copyImageNames(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_copyImageNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer objc_copyImageNames() {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_copyImageNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nclass_getImageName(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.class_getImageName, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String class_getImageName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nclass_getImageName, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nobjc_copyClassNamesForImage(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_copyClassNamesForImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer objc_copyClassNamesForImage(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer objc_copyClassNamesForImage(java.lang.CharSequence arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nsel_getName(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.sel_getName, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String sel_getName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.ObjCRuntime.nsel_getName, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nsel_getUid(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.sel_getUid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long sel_getUid(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nsel_getUid
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long sel_getUid(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nsel_getUid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nsel_registerName(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.sel_registerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long sel_registerName(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nsel_registerName
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long sel_registerName(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.macosx.ObjCRuntime.nsel_registerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean sel_isEqual(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.sel_isEqual, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void objc_enumerationMutation(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_enumerationMutation, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nobjc_setEnumerationMutationHandler(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_setEnumerationMutationHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void objc_setEnumerationMutationHandler(org.lwjgl.system.macosx.EnumerationMutationHandlerI arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.macosx.EnumerationMutationHandlerI.address, org.lwjgl.system.macosx.ObjCRuntime.nobjc_setEnumerationMutationHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long imp_implementationWithBlock(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.imp_implementationWithBlock, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long imp_getBlock(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.imp_getBlock, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean imp_removeBlock(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.imp_removeBlock, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nobjc_loadWeak(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_loadWeak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_loadWeak(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.macosx.ObjCRuntime.nobjc_loadWeak
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nobjc_storeWeak(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_storeWeak, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long objc_storeWeak(org.lwjgl.PointerBuffer arg0, long arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.ObjCRuntime.nobjc_storeWeak
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void objc_setAssociatedObject(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPPPV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_setAssociatedObject, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long objc_getAssociatedObject(long arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_getAssociatedObject, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void objc_removeAssociatedObjects(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime$Functions.objc_removeAssociatedObjects, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.lwjgl.system.SharedLibrary access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.macosx.ObjCRuntime.OBJC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
