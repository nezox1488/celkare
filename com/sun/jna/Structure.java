package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/Structure.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class Structure {

    // ========== ПОЛЯ ==========
    public static final int ALIGN_DEFAULT = 0;
    public static final int ALIGN_NONE = 1;
    public static final int ALIGN_GNUC = 2;
    public static final int ALIGN_MSVC = 3;
    protected static final int CALCULATE_SIZE = -1;
    static final java.util.Map layoutInfo;
    static final java.util.Map fieldOrder;
    private com.sun.jna.Pointer memory;
    private int size;
    private int alignType;
    private java.lang.String encoding;
    private int actualAlignType;
    private int structAlignment;
    private java.util.Map structFields;
    private final java.util.Map nativeStrings;
    private com.sun.jna.TypeMapper typeMapper;
    private long typeInfo;
    private boolean autoRead;
    private boolean autoWrite;
    private com.sun.jna.Structure[] array;
    private boolean readCalled;
    private static final java.lang.ThreadLocal reads;
    private static final java.lang.ThreadLocal busy;
    private static final com.sun.jna.Pointer PLACEHOLDER_MEMORY;

    // ========== МЕТОДЫ ==========

    protected Structure() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Structure(com.sun.jna.TypeMapper arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Structure(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Structure(int arg0, com.sun.jna.TypeMapper arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Structure(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Structure(com.sun.jna.Pointer arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Structure(com.sun.jna.Pointer arg0, int arg1, com.sun.jna.TypeMapper arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.sun.jna.Structure.setAlignType, java.lang.Object.getClass, com.sun.jna.Native.getStringEncoding
        // Доступ к полям: com.sun.jna.Structure.size, com.sun.jna.Structure.nativeStrings, com.sun.jna.Structure.autoRead, com.sun.jna.Structure.autoWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Map fields() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.Structure.structFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.jna.TypeMapper getTypeMapper() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.Structure.typeMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initializeTypeMapper(com.sun.jna.TypeMapper arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.getClass, com.sun.jna.Native.getTypeMapper, com.sun.jna.Structure.layoutChanged
        // Доступ к полям: com.sun.jna.Structure.typeMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void layoutChanged() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated
        // Доступ к полям: com.sun.jna.Structure.size, com.sun.jna.Structure.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setStringEncoding(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.jna.Structure.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getStringEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.Structure.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setAlignType(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, com.sun.jna.Native.getStructureAlignment, com.sun.jna.Platform.isWindows, com.sun.jna.Structure.layoutChanged
        // Доступ к полям: com.sun.jna.Structure.alignType, com.sun.jna.Structure.actualAlignType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.jna.Memory autoAllocate(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure$AutoAllocated.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void useMemory(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.useMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void useMemory(com.sun.jna.Pointer arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.useMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void useMemory(com.sun.jna.Pointer arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 78
        // Строковые константы: "Structure exceeds provided mem..."
        // Вызовы методов: java.util.Map.clear, com.sun.jna.Structure.size, com.sun.jna.Pointer.read, com.sun.jna.Pointer.write, com.sun.jna.Pointer.share и другие...
        // Доступ к полям: com.sun.jna.Structure.nativeStrings, com.sun.jna.Structure.memory, com.sun.jna.Structure.size, com.sun.jna.Structure.array, com.sun.jna.Structure.readCalled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureAllocated() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureAllocated(boolean arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Structure exceeds provided mem..."
        // Вызовы методов: com.sun.jna.Structure.allocateMemory, com.sun.jna.Structure.calculateSize, com.sun.jna.Pointer.share, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.jna.Structure.memory, com.sun.jna.Structure.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void allocateMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Structure.allocateMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void allocateMemory(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Structure.calculateSize, com.sun.jna.Structure.allocateMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void allocateMemory(int arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "Structure size must be greater..."
        // Вызовы методов: com.sun.jna.Structure.calculateSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.jna.Structure.memory, com.sun.jna.Structure.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated
        // Доступ к полям: com.sun.jna.Structure.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.size, com.sun.jna.Pointer.clear
        // Доступ к полям: com.sun.jna.Structure.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.Pointer getPointer() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated
        // Доступ к полям: com.sun.jna.Structure.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set busy() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: com.sun.jna.Structure.busy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map reading() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: com.sun.jna.Structure.reads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void conditionalAutoRead() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Structure.autoRead
        // Доступ к полям: com.sun.jna.Structure.readCalled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read() {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.busy, java.util.Set.contains, java.util.Set.add, com.sun.jna.Structure.reading и другие...
        // Доступ к полям: com.sun.jna.Structure.memory, com.sun.jna.Structure.PLACEHOLDER_MEMORY, com.sun.jna.Structure.readCalled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int fieldOffset(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "No such field: "
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.fields, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.sun.jna.Structure$StructField.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object readField(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "No such field: "
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.fields, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getFieldValue(java.lang.reflect.Field arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Exception reading field '", "' in "
        // Вызовы методов: java.lang.reflect.Field.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.reflect.Field.getName, java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setFieldValue(java.lang.reflect.Field arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.setFieldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setFieldValue(java.lang.reflect.Field arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 80
        // Строковые константы: "This VM does not support Struc...", "' within ", ")" и еще 4
        // Вызовы методов: java.lang.reflect.Field.set, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isFinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.jna.Structure updateStructureByReference(java.lang.Class arg0, com.sun.jna.Structure arg1, com.sun.jna.Pointer arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.jna.Structure.getPointer, com.sun.jna.Pointer.equals, com.sun.jna.Structure.reading, java.util.Map.get, java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object readField(com.sun.jna.Structure$StructField arg0) {
        // Байткод инструкций: 150
        // Строковые константы: ".ptr", ".val"
        // Вызовы методов: com.sun.jna.FromNativeConverter.nativeType, java.lang.Class.isAssignableFrom, java.lang.Class.isArray, com.sun.jna.Structure.getFieldValue, com.sun.jna.Pointer.getPointer и другие...
        // Доступ к полям: com.sun.jna.Structure$StructField.offset, com.sun.jna.Structure$StructField.type, com.sun.jna.Structure$StructField.readConverter, com.sun.jna.Platform.HAS_BUFFERS, com.sun.jna.Structure$StructField.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write() {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.getTypeInfo, com.sun.jna.Structure.busy, java.util.Set.contains, java.util.Set.add и другие...
        // Доступ к полям: com.sun.jna.Structure.memory, com.sun.jna.Structure.PLACEHOLDER_MEMORY, com.sun.jna.Structure$StructField.isVolatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeField(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "No such field: "
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.fields, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeField(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "No such field: "
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.fields, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.sun.jna.Structure$StructField.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeField(com.sun.jna.Structure$StructField arg0) {
        // Байткод инструкций: 203
        // Строковые константы: ".ptr", ".val", ".ptr" и еще 7
        // Вызовы методов: com.sun.jna.Structure.getFieldValue, com.sun.jna.StructureWriteContext.<init>, com.sun.jna.ToNativeConverter.toNative, com.sun.jna.ToNativeConverter.nativeType, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.sun.jna.Structure$StructField.isReadOnly, com.sun.jna.Structure$StructField.offset, com.sun.jna.Structure$StructField.field, com.sun.jna.Structure$StructField.type, com.sun.jna.Structure$StructField.writeConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.List getFieldOrder();

    protected final void setFieldOrder(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "This method is obsolete, use g..."
        // Вызовы методов: java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void sortFields(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.reflect.Field.getName, java.lang.String.equals, java.util.Collections.swap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.List getFieldList() {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Object.getClass, java.lang.Object.equals, java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getModifiers и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List fieldOrder() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.getClass, java.util.Map.get, com.sun.jna.Structure.getFieldOrder, java.util.Map.put
        // Доступ к полям: com.sun.jna.Structure.fieldOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List createFieldsOrder(java.util.List arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, com.sun.jna.Structure.createFieldsOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List createFieldsOrder(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.addAll, java.util.Collections.unmodifiableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List createFieldsOrder(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.singletonList, java.util.Collections.unmodifiableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List createFieldsOrder(java.lang.String[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List sort(java.util.Collection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Collections.sort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List getFields(boolean arg0) {
        // Байткод инструкций: 119
        // Строковые константы: "Structure.getFieldOrder() on ", " does not provide enough names...", "] (" и еще 7
        // Вызовы методов: com.sun.jna.Structure.getFieldList, java.util.HashSet.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int calculateSize(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.calculateSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int size(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Structure.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int size(java.lang.Class arg0, com.sun.jna.Structure arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Map.get, com.sun.jna.Structure$LayoutInfo.access$000, com.sun.jna.Structure$LayoutInfo.access$100, com.sun.jna.Structure.newInstance, com.sun.jna.Structure.size
        // Доступ к полям: com.sun.jna.Structure.layoutInfo, com.sun.jna.Structure.PLACEHOLDER_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int calculateSize(boolean arg0, boolean arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: java.lang.Object.getClass, java.util.Map.get, com.sun.jna.Structure$LayoutInfo.access$200, com.sun.jna.Structure$LayoutInfo.access$300, com.sun.jna.Structure.deriveLayout и другие...
        // Доступ к полям: com.sun.jna.Structure.layoutInfo, com.sun.jna.Structure.alignType, com.sun.jna.Structure.typeMapper, com.sun.jna.Structure.structAlignment, com.sun.jna.Structure.structFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void validateField(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Invalid Structure field in ", ", field name '", "' (" и еще 1
        // Вызовы методов: com.sun.jna.TypeMapper.getToNativeConverter, com.sun.jna.ToNativeConverter.nativeType, com.sun.jna.Structure.validateField, java.lang.Class.isArray, java.lang.Class.getComponentType и другие...
        // Доступ к полям: com.sun.jna.Structure.typeMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void validateFields() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.jna.Structure.getFieldList, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.reflect.Field.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.jna.Structure$LayoutInfo deriveLayout(boolean arg0, boolean arg1) {
        // Байткод инструкций: 475
        // Строковые константы: "This VM does not support read-...", "' within ", ")" и еще 13
        // Вызовы методов: com.sun.jna.Structure.getFields, com.sun.jna.Structure$LayoutInfo.<init>, com.sun.jna.Structure$LayoutInfo.access$202, com.sun.jna.Structure$LayoutInfo.access$302, java.util.List.iterator и другие...
        // Доступ к полям: com.sun.jna.Structure.alignType, com.sun.jna.Structure.typeMapper, com.sun.jna.Structure$StructField.isVolatile, com.sun.jna.Structure$StructField.isReadOnly, com.sun.jna.Platform.RO_FIELDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initializeFields() {
        // Байткод инструкций: 54
        // Строковые константы: "Exception reading field '", "' in "
        // Вызовы методов: com.sun.jna.Structure.getFieldList, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.reflect.Field.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object initializeField(java.lang.reflect.Field arg0, java.lang.Class arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "Can't determine size of nested..."
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.sun.jna.Structure.newInstance, com.sun.jna.Structure.setFieldValue, java.lang.IllegalArgumentException.<init>, com.sun.jna.NativeMappedConverter.getInstance
        // Доступ к полям: com.sun.jna.Structure.PLACEHOLDER_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int addPadding(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.addPadding
        // Доступ к полям: com.sun.jna.Structure.structAlignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addPadding(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Доступ к полям: com.sun.jna.Structure.actualAlignType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getStructAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.jna.Structure.calculateSize
        // Доступ к полям: com.sun.jna.Structure.size, com.sun.jna.Structure.structAlignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getNativeAlignment(java.lang.Class arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 189
        // Строковые константы: "Type ", " has unknown native alignment"
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.sun.jna.NativeMappedConverter.getInstance, com.sun.jna.NativeMappedConverter.nativeType, com.sun.jna.ToNativeContext.<init>, com.sun.jna.NativeMappedConverter.toNative и другие...
        // Доступ к полям: com.sun.jna.Platform.HAS_BUFFERS, com.sun.jna.Pointer.SIZE, com.sun.jna.Structure.PLACEHOLDER_MEMORY, com.sun.jna.Structure.actualAlignType, com.sun.jna.Native.MAX_ALIGNMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Строковые константы: "jna.dump_memory"
        // Вызовы методов: java.lang.Boolean.getBoolean, com.sun.jna.Structure.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "."
        // Вызовы методов: java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String toString(int arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 414
        // Строковые константы: "line.separator", "(", ")" и еще 19
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, java.lang.System.getProperty, java.lang.StringBuilder.<init>, java.lang.Object.getClass, com.sun.jna.Structure.format и другие...
        // Доступ к полям: com.sun.jna.Structure$StructField.field, com.sun.jna.Structure$StructField.type, com.sun.jna.Structure$StructField.name, com.sun.jna.Structure$StructField.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Structure[] toArray(com.sun.jna.Structure[] arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated, com.sun.jna.Structure.size, com.sun.jna.Memory.size, com.sun.jna.Structure.autoAllocate, com.sun.jna.Structure.useMemory и другие...
        // Доступ к полям: com.sun.jna.Structure.memory, com.sun.jna.Structure.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Structure[] toArray(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.getClass, java.lang.reflect.Array.newInstance, com.sun.jna.Structure.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Class baseClass() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSuperclass, java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean dataEquals(com.sun.jna.Structure arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.dataEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean dataEquals(com.sun.jna.Structure arg0, boolean arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.jna.Structure.getPointer, com.sun.jna.Structure.size, com.sun.jna.Pointer.clear, com.sun.jna.Structure.write, com.sun.jna.Pointer.getByteArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.getClass, com.sun.jna.Structure.getPointer, com.sun.jna.Pointer.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.jna.Structure.getPointer, com.sun.jna.Pointer.hashCode, java.lang.Object.getClass, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void cacheTypeInfo(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.jna.Pointer.peer, com.sun.jna.Structure.typeInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.jna.Pointer getFieldTypeInfo(com.sun.jna.Structure$StructField arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.jna.Structure.getFieldValue, com.sun.jna.TypeMapper.getToNativeConverter, com.sun.jna.ToNativeConverter.nativeType, com.sun.jna.ToNativeContext.<init>, com.sun.jna.ToNativeConverter.toNative
        // Доступ к полям: com.sun.jna.Structure$StructField.type, com.sun.jna.Structure$StructField.field, com.sun.jna.Structure.typeMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.jna.Pointer getTypeInfo() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Structure.getTypeInfo, com.sun.jna.Structure.cacheTypeInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAutoSynch(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Structure.setAutoRead, com.sun.jna.Structure.setAutoWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.jna.Structure.autoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAutoRead() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.Structure.autoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAutoWrite(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.jna.Structure.autoWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAutoWrite() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.Structure.autoWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.sun.jna.Pointer getTypeInfo(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure$FFIType.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.jna.Structure newInstance(java.lang.Class arg0, long arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "JNA: Error creating structure:..."
        // Вызовы методов: com.sun.jna.Pointer.<init>, com.sun.jna.Structure.newInstance, com.sun.jna.Structure.conditionalAutoRead, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.sun.jna.Structure.PLACEHOLDER_MEMORY, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Structure newInstance(java.lang.Class arg0, com.sun.jna.Pointer arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 95
        // Строковые константы: "Can't instantiate ", "Instantiation of ", " (Pointer) not allowed, is it ..." и еще 1
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.sun.jna.Structure.PLACEHOLDER_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.Structure newInstance(java.lang.Class arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 50
        // Строковые константы: "Can't instantiate ", "Instantiation of ", " not allowed, is it public?"
        // Вызовы методов: java.lang.Class.newInstance, com.sun.jna.Structure.allocateMemory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.jna.Structure$StructField typeInfoField() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.getClass, java.util.Map.get, com.sun.jna.Structure$LayoutInfo.access$700
        // Доступ к полям: com.sun.jna.Structure.layoutInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void structureArrayCheck(com.sun.jna.Structure[] arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "Structure array elements must ...", ")"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isAssignableFrom, com.sun.jna.Structure.getPointer, com.sun.jna.Structure.size, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.sun.jna.Pointer.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void autoRead(com.sun.jna.Structure[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.jna.Structure.structureArrayCheck, com.sun.jna.Structure.autoRead
        // Доступ к полям: com.sun.jna.Structure.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void autoRead() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.jna.Structure.getAutoRead, com.sun.jna.Structure.read, com.sun.jna.Structure.autoRead
        // Доступ к полям: com.sun.jna.Structure.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void autoWrite(com.sun.jna.Structure[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.jna.Structure.structureArrayCheck, com.sun.jna.Structure.autoWrite
        // Доступ к полям: com.sun.jna.Structure.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void autoWrite() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.jna.Structure.getAutoWrite, com.sun.jna.Structure.write, com.sun.jna.Structure.autoWrite
        // Доступ к полям: com.sun.jna.Structure.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getNativeSize(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.getNativeSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getNativeSize(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.getNativeSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void validate(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Structure.newInstance
        // Доступ к полям: com.sun.jna.Structure.PLACEHOLDER_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1900(com.sun.jna.Structure arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Structure.ensureAllocated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.jna.Pointer access$2000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.jna.Structure.PLACEHOLDER_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
