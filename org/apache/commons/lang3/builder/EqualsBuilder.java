package org.apache.commons.lang3.builder;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/builder/EqualsBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EqualsBuilder implements org.apache.commons.lang3.builder.Builder {

    // ========== ПОЛЯ ==========
    private static final java.lang.ThreadLocal REGISTRY;
    private boolean isEquals;

    // ========== МЕТОДЫ ==========

    static java.util.Set getRegistry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.REGISTRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.commons.lang3.tuple.Pair getRegisterPair(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.builder.IDKey.<init>, org.apache.commons.lang3.tuple.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isRegistered(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.getRegistry, org.apache.commons.lang3.builder.EqualsBuilder.getRegisterPair, org.apache.commons.lang3.tuple.Pair.getLeft, org.apache.commons.lang3.tuple.Pair.getRight, org.apache.commons.lang3.tuple.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void register(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.getRegistry, java.util.HashSet.<init>, java.lang.ThreadLocal.set, org.apache.commons.lang3.builder.EqualsBuilder.getRegisterPair, java.util.Set.add
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.REGISTRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregister(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.getRegistry, org.apache.commons.lang3.builder.EqualsBuilder.getRegisterPair, java.util.Set.remove, java.util.Set.isEmpty, java.lang.ThreadLocal.remove
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.REGISTRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EqualsBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean reflectionEquals(java.lang.Object arg0, java.lang.Object arg1, java.util.Collection arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.builder.ReflectionToStringBuilder.toNoNullStringArray, org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean reflectionEquals(java.lang.Object arg0, java.lang.Object arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean reflectionEquals(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean reflectionEquals(java.lang.Object arg0, java.lang.Object arg1, boolean arg2, java.lang.Class arg3, java.lang.String[] arg4) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isInstance, org.apache.commons.lang3.builder.EqualsBuilder.<init>, java.lang.Class.isArray, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void reflectionAppend(java.lang.Object arg0, java.lang.Object arg1, java.lang.Class arg2, org.apache.commons.lang3.builder.EqualsBuilder arg3, boolean arg4, java.lang.String[] arg5) {
        // Байткод инструкций: 91
        // Строковые константы: "$", "Unexpected IllegalAccessExcept..."
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.isRegistered, org.apache.commons.lang3.builder.EqualsBuilder.register, java.lang.Class.getDeclaredFields, java.lang.reflect.AccessibleObject.setAccessible, java.lang.reflect.Field.getName и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.builder.EqualsBuilder appendSuper(boolean arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, java.lang.Object.getClass, java.lang.Class.isArray, java.lang.Object.equals, org.apache.commons.lang3.builder.EqualsBuilder.appendArray
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendArray(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 133
        // Вызовы методов: java.lang.Object.getClass, org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(long arg0, long arg1) {
        // Байткод инструкций: 19
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(short arg0, short arg1) {
        // Байткод инструкций: 18
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(char arg0, char arg1) {
        // Байткод инструкций: 18
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(byte arg0, byte arg1) {
        // Байткод инструкций: 18
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(double arg0, double arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.doubleToLongBits, org.apache.commons.lang3.builder.EqualsBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(float arg0, float arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Float.floatToIntBits, org.apache.commons.lang3.builder.EqualsBuilder.append
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(boolean arg0, boolean arg1) {
        // Байткод инструкций: 18
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(long[] arg0, long[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(int[] arg0, int[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(short[] arg0, short[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(char[] arg0, char[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(double[] arg0, double[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(float[] arg0, float[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.builder.EqualsBuilder append(boolean[] arg0, boolean[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.setEquals, org.apache.commons.lang3.builder.EqualsBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEquals() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean build() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.isEquals, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setEquals(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.builder.EqualsBuilder.isEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.builder.EqualsBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
