package org.yaml.snakeyaml.constructor;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/constructor/BaseConstructor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class BaseConstructor {

    // ========== ПОЛЯ ==========
    protected final java.util.Map yamlClassConstructors;
    protected final java.util.Map yamlConstructors;
    protected final java.util.Map yamlMultiConstructors;
    protected org.yaml.snakeyaml.composer.Composer composer;
    final java.util.Map constructedObjects;
    private final java.util.Set recursiveObjects;
    private final java.util.ArrayList maps2fill;
    private final java.util.ArrayList sets2fill;
    protected org.yaml.snakeyaml.nodes.Tag rootTag;
    private org.yaml.snakeyaml.introspector.PropertyUtils propertyUtils;
    private boolean explicitPropertyUtils;
    private boolean allowDuplicateKeys;
    private boolean wrappedToRootException;
    private boolean enumCaseSensitive;
    protected final java.util.Map typeDefinitions;
    protected final java.util.Map typeTags;
    protected org.yaml.snakeyaml.LoaderOptions loadingConfig;

    // ========== МЕТОДЫ ==========

    public BaseConstructor() {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.constructor.BaseConstructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BaseConstructor(org.yaml.snakeyaml.LoaderOptions arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>, java.util.HashMap.<init>, java.util.HashSet.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.yamlClassConstructors, org.yaml.snakeyaml.constructor.BaseConstructor.yamlConstructors, org.yaml.snakeyaml.constructor.BaseConstructor.yamlMultiConstructors, org.yaml.snakeyaml.constructor.BaseConstructor.allowDuplicateKeys, org.yaml.snakeyaml.constructor.BaseConstructor.wrappedToRootException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setComposer(org.yaml.snakeyaml.composer.Composer arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.composer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean checkData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.checkNode
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.composer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getData() throws java.util.NoSuchElementException {
        // Байткод инструкций: 26
        // Строковые константы: "No document is available."
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.checkNode, java.util.NoSuchElementException.<init>, org.yaml.snakeyaml.composer.Composer.getNode, org.yaml.snakeyaml.nodes.Node.setTag, org.yaml.snakeyaml.constructor.BaseConstructor.constructDocument
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.composer, org.yaml.snakeyaml.constructor.BaseConstructor.rootTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getSingleData(java.lang.Class arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.getSingleNode, org.yaml.snakeyaml.nodes.Node.getTag, org.yaml.snakeyaml.nodes.Tag.equals, org.yaml.snakeyaml.nodes.Tag.<init>, org.yaml.snakeyaml.nodes.Node.setTag
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.composer, org.yaml.snakeyaml.nodes.Tag.NULL, org.yaml.snakeyaml.constructor.BaseConstructor.rootTag, org.yaml.snakeyaml.constructor.BaseConstructor.yamlConstructors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.Object constructDocument(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.constructObject, org.yaml.snakeyaml.constructor.BaseConstructor.fillRecursive, java.util.Map.clear, java.util.Set.clear, org.yaml.snakeyaml.error.YAMLException.<init>
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.constructedObjects, org.yaml.snakeyaml.constructor.BaseConstructor.recursiveObjects, org.yaml.snakeyaml.constructor.BaseConstructor.wrappedToRootException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fillRecursive() {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.ArrayList.isEmpty, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.constructor.BaseConstructor$RecursiveTuple._2 и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.maps2fill, org.yaml.snakeyaml.constructor.BaseConstructor.sets2fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object constructObject(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.constructor.BaseConstructor.constructObjectNoCheck
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.constructedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object constructObjectNoCheck(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "found unconstructable recursiv..."
        // Вызовы методов: java.util.Set.contains, org.yaml.snakeyaml.nodes.Node.getStartMark, org.yaml.snakeyaml.constructor.ConstructorException.<init>, java.util.Set.add, org.yaml.snakeyaml.constructor.BaseConstructor.getConstructor и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.recursiveObjects, org.yaml.snakeyaml.constructor.BaseConstructor.constructedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.constructor.Construct getConstructor(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.useClassConstructor, org.yaml.snakeyaml.nodes.Node.getNodeId, java.util.Map.get, org.yaml.snakeyaml.nodes.Node.getTag, java.util.Map.keySet и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.yamlClassConstructors, org.yaml.snakeyaml.constructor.BaseConstructor.yamlConstructors, org.yaml.snakeyaml.constructor.BaseConstructor.yamlMultiConstructors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String constructScalar(org.yaml.snakeyaml.nodes.ScalarNode arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.nodes.ScalarNode.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List createDefaultList(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set createDefaultSet(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map createDefaultMap(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object createArray(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Class.getComponentType, java.lang.reflect.Array.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object finalizeConstruction(org.yaml.snakeyaml.nodes.Node arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getType, java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.TypeDescription.finalizeConstruction
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.typeDefinitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object newInstance(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newInstance, org.yaml.snakeyaml.error.YAMLException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.Object newInstance(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Node arg1) throws java.lang.InstantiationException {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object newInstance(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Node arg1, boolean arg2) throws java.lang.InstantiationException {
        // Байткод инструкций: 75
        // Строковые константы: "NoSuchMethodException:"
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getType, java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.TypeDescription.newInstance, java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.typeDefinitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set newSet(org.yaml.snakeyaml.nodes.CollectionNode arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newInstance, org.yaml.snakeyaml.nodes.CollectionNode.getValue, java.util.List.size, org.yaml.snakeyaml.constructor.BaseConstructor.createDefaultSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List newList(org.yaml.snakeyaml.nodes.SequenceNode arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newInstance, org.yaml.snakeyaml.nodes.SequenceNode.getValue, java.util.List.size, org.yaml.snakeyaml.constructor.BaseConstructor.createDefaultList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map newMap(org.yaml.snakeyaml.nodes.MappingNode arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newInstance, org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.size, org.yaml.snakeyaml.constructor.BaseConstructor.createDefaultMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List constructSequence(org.yaml.snakeyaml.nodes.SequenceNode arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newList, org.yaml.snakeyaml.constructor.BaseConstructor.constructSequenceStep2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set constructSet(org.yaml.snakeyaml.nodes.SequenceNode arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newSet, org.yaml.snakeyaml.constructor.BaseConstructor.constructSequenceStep2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object constructArray(org.yaml.snakeyaml.nodes.SequenceNode arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.nodes.SequenceNode.getType, org.yaml.snakeyaml.nodes.SequenceNode.getValue, java.util.List.size, org.yaml.snakeyaml.constructor.BaseConstructor.createArray, org.yaml.snakeyaml.constructor.BaseConstructor.constructArrayStep2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void constructSequenceStep2(org.yaml.snakeyaml.nodes.SequenceNode arg0, java.util.Collection arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.yaml.snakeyaml.nodes.SequenceNode.getValue, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.constructor.BaseConstructor.constructObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object constructArrayStep2(org.yaml.snakeyaml.nodes.SequenceNode arg0, java.lang.Object arg1) {
        // Байткод инструкций: 160
        // Строковые константы: "Unable to construct element va...", "unexpected primitive type"
        // Вызовы методов: org.yaml.snakeyaml.nodes.SequenceNode.getType, java.lang.Class.getComponentType, org.yaml.snakeyaml.nodes.SequenceNode.getValue, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Integer.TYPE, java.lang.Long.TYPE, java.lang.Float.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set constructSet(org.yaml.snakeyaml.nodes.MappingNode arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newSet, org.yaml.snakeyaml.constructor.BaseConstructor.constructSet2ndStep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map constructMapping(org.yaml.snakeyaml.nodes.MappingNode arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.newMap, org.yaml.snakeyaml.constructor.BaseConstructor.constructMapping2ndStep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void constructMapping2ndStep(org.yaml.snakeyaml.nodes.MappingNode arg0, java.util.Map arg1) {
        // Байткод инструкций: 87
        // Строковые константы: "while constructing a mapping", "found unacceptable key ", "Recursive key for mapping is d..."
        // Вызовы методов: org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.nodes.NodeTuple.getKeyNode и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.loadingConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void postponeMapFilling(java.util.Map arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor$RecursiveTuple.<init>, java.util.ArrayList.add
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.maps2fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void constructSet2ndStep(org.yaml.snakeyaml.nodes.MappingNode arg0, java.util.Set arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "while constructing a Set", "found unacceptable key "
        // Вызовы методов: org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.nodes.NodeTuple.getKeyNode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void postponeSetFilling(java.util.Set arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor$RecursiveTuple.<init>, java.util.ArrayList.add
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.sets2fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPropertyUtils(org.yaml.snakeyaml.introspector.PropertyUtils arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.TypeDescription.setPropertyUtils
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.propertyUtils, org.yaml.snakeyaml.constructor.BaseConstructor.explicitPropertyUtils, org.yaml.snakeyaml.constructor.BaseConstructor.typeDefinitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.yaml.snakeyaml.introspector.PropertyUtils getPropertyUtils() {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertyUtils.<init>
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.propertyUtils
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.TypeDescription addTypeDescription(org.yaml.snakeyaml.TypeDescription arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "TypeDescription is required."
        // Вызовы методов: java.lang.NullPointerException.<init>, org.yaml.snakeyaml.TypeDescription.getTag, org.yaml.snakeyaml.TypeDescription.getType, java.util.Map.put, org.yaml.snakeyaml.constructor.BaseConstructor.getPropertyUtils
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.typeTags, org.yaml.snakeyaml.constructor.BaseConstructor.typeDefinitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isExplicitPropertyUtils() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.explicitPropertyUtils
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAllowDuplicateKeys() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.allowDuplicateKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAllowDuplicateKeys(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.allowDuplicateKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWrappedToRootException() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.wrappedToRootException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setWrappedToRootException(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.wrappedToRootException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnumCaseSensitive() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.enumCaseSensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnumCaseSensitive(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.constructor.BaseConstructor.enumCaseSensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
