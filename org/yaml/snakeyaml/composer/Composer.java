package org.yaml.snakeyaml.composer;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/composer/Composer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Composer {

    // ========== ПОЛЯ ==========
    protected final org.yaml.snakeyaml.parser.Parser parser;
    private final org.yaml.snakeyaml.resolver.Resolver resolver;
    private final java.util.Map anchors;
    private final java.util.Set recursiveNodes;
    private int nonScalarAliasesCount;
    private final org.yaml.snakeyaml.LoaderOptions loadingConfig;
    private final org.yaml.snakeyaml.comments.CommentEventsCollector blockCommentsCollector;
    private final org.yaml.snakeyaml.comments.CommentEventsCollector inlineCommentsCollector;

    // ========== МЕТОДЫ ==========

    public Composer(org.yaml.snakeyaml.parser.Parser arg0, org.yaml.snakeyaml.resolver.Resolver arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.composer.Composer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Composer(org.yaml.snakeyaml.parser.Parser arg0, org.yaml.snakeyaml.resolver.Resolver arg1, org.yaml.snakeyaml.LoaderOptions arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.HashSet.<init>, org.yaml.snakeyaml.comments.CommentEventsCollector.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.nonScalarAliasesCount, org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.composer.Composer.resolver, org.yaml.snakeyaml.composer.Composer.anchors, org.yaml.snakeyaml.composer.Composer.recursiveNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean checkNode() {
        // Байткод инструкций: 21
        // Вызовы методов: org.yaml.snakeyaml.parser.Parser.checkEvent, org.yaml.snakeyaml.parser.Parser.getEvent
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.events.Event$ID.StreamStart, org.yaml.snakeyaml.events.Event$ID.StreamEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.nodes.Node getNode() {
        // Байткод инструкций: 71
        // Вызовы методов: org.yaml.snakeyaml.comments.CommentEventsCollector.collectEvents, org.yaml.snakeyaml.parser.Parser.checkEvent, org.yaml.snakeyaml.comments.CommentEventsCollector.consume, java.util.List.get, org.yaml.snakeyaml.comments.CommentLine.getStartMark и другие...
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.blockCommentsCollector, org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.events.Event$ID.StreamEnd, org.yaml.snakeyaml.nodes.Tag.COMMENT, org.yaml.snakeyaml.DumperOptions$FlowStyle.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.nodes.Node getSingleNode() {
        // Байткод инструкций: 49
        // Строковые константы: "expected a single document in ...", "but found another document"
        // Вызовы методов: org.yaml.snakeyaml.parser.Parser.getEvent, org.yaml.snakeyaml.parser.Parser.checkEvent, org.yaml.snakeyaml.composer.Composer.getNode, org.yaml.snakeyaml.nodes.Node.getStartMark, org.yaml.snakeyaml.events.Event.getStartMark
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.events.Event$ID.StreamEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.nodes.Node composeNode(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 144
        // Строковые константы: "found undefined alias ", "Number of aliases for non-scal..."
        // Вызовы методов: org.yaml.snakeyaml.comments.CommentEventsCollector.collectEvents, java.util.Set.add, org.yaml.snakeyaml.parser.Parser.checkEvent, org.yaml.snakeyaml.parser.Parser.getEvent, org.yaml.snakeyaml.events.AliasEvent.getAnchor и другие...
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.blockCommentsCollector, org.yaml.snakeyaml.composer.Composer.recursiveNodes, org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.events.Event$ID.Alias, org.yaml.snakeyaml.composer.Composer.anchors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node composeScalarNode(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 74
        // Строковые константы: "!"
        // Вызовы методов: org.yaml.snakeyaml.parser.Parser.getEvent, org.yaml.snakeyaml.events.ScalarEvent.getTag, java.lang.String.equals, org.yaml.snakeyaml.events.ScalarEvent.getValue, org.yaml.snakeyaml.events.ScalarEvent.getImplicit и другие...
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.composer.Composer.resolver, org.yaml.snakeyaml.nodes.NodeId.scalar, org.yaml.snakeyaml.composer.Composer.anchors, org.yaml.snakeyaml.composer.Composer.inlineCommentsCollector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node composeSequenceNode(java.lang.String arg0) {
        // Байткод инструкций: 130
        // Строковые константы: "!"
        // Вызовы методов: org.yaml.snakeyaml.parser.Parser.getEvent, org.yaml.snakeyaml.events.SequenceStartEvent.getTag, java.lang.String.equals, org.yaml.snakeyaml.events.SequenceStartEvent.getImplicit, org.yaml.snakeyaml.resolver.Resolver.resolve и другие...
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.composer.Composer.resolver, org.yaml.snakeyaml.nodes.NodeId.sequence, org.yaml.snakeyaml.composer.Composer.blockCommentsCollector, org.yaml.snakeyaml.composer.Composer.anchors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node composeMappingNode(java.lang.String arg0) {
        // Байткод инструкций: 128
        // Строковые константы: "!"
        // Вызовы методов: org.yaml.snakeyaml.parser.Parser.getEvent, org.yaml.snakeyaml.events.MappingStartEvent.getTag, java.lang.String.equals, org.yaml.snakeyaml.events.MappingStartEvent.getImplicit, org.yaml.snakeyaml.resolver.Resolver.resolve и другие...
        // Доступ к полям: org.yaml.snakeyaml.composer.Composer.parser, org.yaml.snakeyaml.composer.Composer.resolver, org.yaml.snakeyaml.nodes.NodeId.mapping, org.yaml.snakeyaml.composer.Composer.blockCommentsCollector, org.yaml.snakeyaml.composer.Composer.anchors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void composeMappingChildren(java.util.List arg0, org.yaml.snakeyaml.nodes.MappingNode arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.composeKeyNode, org.yaml.snakeyaml.nodes.Node.getTag, org.yaml.snakeyaml.nodes.Tag.equals, org.yaml.snakeyaml.nodes.MappingNode.setMerged, org.yaml.snakeyaml.composer.Composer.composeValueNode
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.MERGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.yaml.snakeyaml.nodes.Node composeKeyNode(org.yaml.snakeyaml.nodes.MappingNode arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.composeNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node composeValueNode(org.yaml.snakeyaml.nodes.MappingNode arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.composeNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
