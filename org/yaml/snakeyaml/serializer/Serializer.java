package org.yaml.snakeyaml.serializer;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/serializer/Serializer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Serializer {

    // ========== ПОЛЯ ==========
    private final org.yaml.snakeyaml.emitter.Emitable emitter;
    private final org.yaml.snakeyaml.resolver.Resolver resolver;
    private boolean explicitStart;
    private boolean explicitEnd;
    private org.yaml.snakeyaml.DumperOptions$Version useVersion;
    private java.util.Map useTags;
    private java.util.Set serializedNodes;
    private java.util.Map anchors;
    private org.yaml.snakeyaml.serializer.AnchorGenerator anchorGenerator;
    private java.lang.Boolean closed;
    private org.yaml.snakeyaml.nodes.Tag explicitRoot;

    // ========== МЕТОДЫ ==========

    public Serializer(org.yaml.snakeyaml.emitter.Emitable arg0, org.yaml.snakeyaml.resolver.Resolver arg1, org.yaml.snakeyaml.DumperOptions arg2, org.yaml.snakeyaml.nodes.Tag arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.<init>, org.yaml.snakeyaml.DumperOptions.isExplicitStart, org.yaml.snakeyaml.DumperOptions.isExplicitEnd, org.yaml.snakeyaml.DumperOptions.getVersion, org.yaml.snakeyaml.DumperOptions.getTags
        // Доступ к полям: org.yaml.snakeyaml.serializer.Serializer.emitter, org.yaml.snakeyaml.serializer.Serializer.resolver, org.yaml.snakeyaml.serializer.Serializer.explicitStart, org.yaml.snakeyaml.serializer.Serializer.explicitEnd, org.yaml.snakeyaml.serializer.Serializer.useVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void open() throws java.io.IOException {
        // Байткод инструкций: 34
        // Строковые константы: "serializer is closed", "serializer is already opened"
        // Вызовы методов: org.yaml.snakeyaml.events.StreamStartEvent.<init>, org.yaml.snakeyaml.emitter.Emitable.emit, java.lang.Boolean.equals, org.yaml.snakeyaml.serializer.SerializerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.serializer.Serializer.closed, org.yaml.snakeyaml.serializer.Serializer.emitter, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "serializer is not opened"
        // Вызовы методов: org.yaml.snakeyaml.serializer.SerializerException.<init>, java.lang.Boolean.equals, org.yaml.snakeyaml.events.StreamEndEvent.<init>, org.yaml.snakeyaml.emitter.Emitable.emit, java.util.Set.clear
        // Доступ к полям: org.yaml.snakeyaml.serializer.Serializer.closed, java.lang.Boolean.TRUE, org.yaml.snakeyaml.serializer.Serializer.emitter, org.yaml.snakeyaml.serializer.Serializer.serializedNodes, org.yaml.snakeyaml.serializer.Serializer.anchors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void serialize(org.yaml.snakeyaml.nodes.Node arg0) throws java.io.IOException {
        // Байткод инструкций: 65
        // Строковые константы: "serializer is not opened", "serializer is closed"
        // Вызовы методов: org.yaml.snakeyaml.serializer.SerializerException.<init>, java.lang.Boolean.booleanValue, org.yaml.snakeyaml.events.DocumentStartEvent.<init>, org.yaml.snakeyaml.emitter.Emitable.emit, org.yaml.snakeyaml.serializer.Serializer.anchorNode и другие...
        // Доступ к полям: org.yaml.snakeyaml.serializer.Serializer.closed, org.yaml.snakeyaml.serializer.Serializer.emitter, org.yaml.snakeyaml.serializer.Serializer.explicitStart, org.yaml.snakeyaml.serializer.Serializer.useVersion, org.yaml.snakeyaml.serializer.Serializer.useTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void anchorNode(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 116
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getNodeId, org.yaml.snakeyaml.nodes.AnchorNode.getRealNode, java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.serializer.AnchorGenerator.nextAnchor и другие...
        // Доступ к полям: org.yaml.snakeyaml.nodes.NodeId.anchor, org.yaml.snakeyaml.serializer.Serializer.anchors, org.yaml.snakeyaml.serializer.Serializer.anchorGenerator, org.yaml.snakeyaml.serializer.Serializer$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void serializeNode(org.yaml.snakeyaml.nodes.Node arg0, org.yaml.snakeyaml.nodes.Node arg1) throws java.io.IOException {
        // Байткод инструкций: 263
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getNodeId, org.yaml.snakeyaml.nodes.AnchorNode.getRealNode, java.util.Map.get, java.util.Set.contains, org.yaml.snakeyaml.events.AliasEvent.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.nodes.NodeId.anchor, org.yaml.snakeyaml.serializer.Serializer.anchors, org.yaml.snakeyaml.serializer.Serializer.serializedNodes, org.yaml.snakeyaml.serializer.Serializer.emitter, org.yaml.snakeyaml.serializer.Serializer$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void serializeComments(java.util.List arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.comments.CommentLine.getCommentType, org.yaml.snakeyaml.comments.CommentLine.getValue
        // Доступ к полям: org.yaml.snakeyaml.serializer.Serializer.emitter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
