package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/OctTreeQuantizer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OctTreeQuantizer implements com.jhlabs.image.Quantizer {

    // ========== ПОЛЯ ==========
    static final int MAX_LEVEL = 5;
    private int nodes;
    private com.jhlabs.image.OctTreeQuantizer$OctTreeNode root;
    private int reduceColors;
    private int maximumColors;
    private int colors;
    private java.util.Vector[] colorList;

    // ========== МЕТОДЫ ==========

    public OctTreeQuantizer() {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.<init>, com.jhlabs.image.OctTreeQuantizer.setup, java.util.Vector.<init>, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.<init>
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.nodes, com.jhlabs.image.OctTreeQuantizer.colors, com.jhlabs.image.OctTreeQuantizer.colorList, com.jhlabs.image.OctTreeQuantizer.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setup(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.maximumColors, com.jhlabs.image.OctTreeQuantizer.reduceColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPixels(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.jhlabs.image.OctTreeQuantizer.insertColor, com.jhlabs.image.OctTreeQuantizer.reduceTree
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.colors, com.jhlabs.image.OctTreeQuantizer.reduceColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIndexForColor(int arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "getIndexForColor failed"
        // Вызовы методов: java.io.PrintStream.println и другие...
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.root, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.leaf, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.index, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.isLeaf, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insertColor(int arg0) {
        // Байткод инструкций: 162
        // Строковые константы: "insertColor failed"
        // Вызовы методов: com.jhlabs.image.OctTreeQuantizer$OctTreeNode.<init>, java.util.Vector.addElement, java.io.PrintStream.println и другие...
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.root, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.leaf, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.children, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.parent, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.isLeaf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reduceTree(int arg0) {
        // Байткод инструкций: 140
        // Строковые константы: "not a leaf!", "Unable to reduce the OctTree"
        // Вызовы методов: java.util.Vector.size, java.util.Vector.elementAt, java.io.PrintStream.println, java.util.Vector.removeElement и другие...
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.colorList, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.children, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.leaf, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.isLeaf, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] buildColorTable() {
        // Байткод инструкций: 13
        // Вызовы методов: com.jhlabs.image.OctTreeQuantizer.buildColorTable
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.colors, com.jhlabs.image.OctTreeQuantizer.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void buildColorTable(int[] arg0, int[] arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: com.jhlabs.image.OctTreeQuantizer.insertColor, com.jhlabs.image.OctTreeQuantizer.reduceTree, com.jhlabs.image.OctTreeQuantizer.buildColorTable
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.maximumColors, com.jhlabs.image.OctTreeQuantizer.colors, com.jhlabs.image.OctTreeQuantizer.reduceColors, com.jhlabs.image.OctTreeQuantizer.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int buildColorTable(com.jhlabs.image.OctTreeQuantizer$OctTreeNode arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 75
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.OctTreeQuantizer.reduceTree, com.jhlabs.image.OctTreeQuantizer.buildColorTable и другие...
        // Доступ к полям: com.jhlabs.image.OctTreeQuantizer.colors, com.jhlabs.image.OctTreeQuantizer.maximumColors, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.isLeaf, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.count, com.jhlabs.image.OctTreeQuantizer$OctTreeNode.totalRed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
