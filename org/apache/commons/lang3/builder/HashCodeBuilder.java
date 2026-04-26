package org.apache.commons.lang3.builder;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/builder/HashCodeBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HashCodeBuilder implements org.apache.commons.lang3.builder.Builder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_INITIAL_VALUE = 17;
    private static final int DEFAULT_MULTIPLIER_VALUE = 37;
    private static final java.lang.ThreadLocal REGISTRY;
    private final int iConstant;
    private int iTotal;

    // ========== МЕТОДЫ ==========

    static java.util.Set getRegistry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.REGISTRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isRegistered(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.getRegistry, org.apache.commons.lang3.builder.IDKey.<init>, java.util.Set.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void reflectionAppend(java.lang.Object arg0, java.lang.Class arg1, org.apache.commons.lang3.builder.HashCodeBuilder arg2, boolean arg3, java.lang.String[] arg4) {
        // Байткод инструкций: 87
        // Строковые константы: "$", "Unexpected IllegalAccessExcept..."
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.isRegistered, org.apache.commons.lang3.builder.HashCodeBuilder.register, java.lang.Class.getDeclaredFields, java.lang.reflect.AccessibleObject.setAccessible, java.lang.reflect.Field.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int reflectionHashCode(int arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.reflectionHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int reflectionHashCode(int arg0, int arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.reflectionHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int reflectionHashCode(int arg0, int arg1, java.lang.Object arg2, boolean arg3, java.lang.Class arg4, java.lang.String[] arg5) {
        // Байткод инструкций: 44
        // Строковые константы: "The object to build a hash cod..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.builder.HashCodeBuilder.<init>, java.lang.Object.getClass, org.apache.commons.lang3.builder.HashCodeBuilder.reflectionAppend, java.lang.Class.getSuperclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int reflectionHashCode(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.reflectionHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int reflectionHashCode(java.lang.Object arg0, java.util.Collection arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toNoNullStringArray, org.apache.commons.lang3.builder.HashCodeBuilder.reflectionHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int reflectionHashCode(java.lang.Object arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.reflectionHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void register(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.getRegistry, java.util.HashSet.<init>, java.lang.ThreadLocal.set, org.apache.commons.lang3.builder.IDKey.<init>, java.util.Set.add
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.REGISTRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregister(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.getRegistry, org.apache.commons.lang3.builder.IDKey.<init>, java.util.Set.remove, java.util.Set.isEmpty, java.lang.ThreadLocal.remove
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.REGISTRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashCodeBuilder() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashCodeBuilder(int arg0, int arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "HashCodeBuilder requires an od...", "HashCodeBuilder requires an od..."
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.Validate.isTrue
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(boolean arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(boolean[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(byte arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(byte[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(char arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(char[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleToLongBits, org.apache.commons.lang3.builder.HashCodeBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(double[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(float[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(int[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(long arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(long[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isArray, org.apache.commons.lang3.builder.HashCodeBuilder.appendArray, java.lang.Object.hashCode
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendArray(java.lang.Object arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(java.lang.Object[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(short arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder append(short[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.HashCodeBuilder appendSuper(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal, org.apache.commons.lang3.builder.HashCodeBuilder.iConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int toHashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.HashCodeBuilder.iTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer build() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.toHashCode, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.toHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.builder.HashCodeBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
