package lombok.launch;

// Декомпилировано с демаппингом из: lombok/launch/PatchFixesHider$Val.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PatchFixesHider$Val {

    // ========== ПОЛЯ ==========
    private static final java.lang.String BLOCK_SCOPE_SIG = "org.eclipse.jdt.internal.compiler.lookup.BlockScope";
    private static final java.lang.String LOCAL_DECLARATION_SIG = "org.eclipse.jdt.internal.compiler.ast.LocalDeclaration";
    private static final java.lang.String FOREACH_STATEMENT_SIG = "org.eclipse.jdt.internal.compiler.ast.ForeachStatement";
    private static final java.lang.reflect.Method HANDLE_VAL_FOR_LOCAL_DECLARATION;
    private static final java.lang.reflect.Method HANDLE_VAL_FOR_FOR_EACH;

    // ========== МЕТОДЫ ==========

    public PatchFixesHider$Val() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean handleValForLocalDeclaration(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: lombok.launch.PatchFixesHider$Util.invokeMethod, java.lang.Boolean.booleanValue
        // Доступ к полям: lombok.launch.PatchFixesHider$Val.HANDLE_VAL_FOR_LOCAL_DECLARATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean handleValForForEach(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: lombok.launch.PatchFixesHider$Util.invokeMethod, java.lang.Boolean.booleanValue
        // Доступ к полям: lombok.launch.PatchFixesHider$Val.HANDLE_VAL_FOR_FOR_EACH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.eclipse.jdt.internal.compiler.lookup.TypeBinding skipResolveInitializerIfAlreadyCalled(org.eclipse.jdt.internal.compiler.ast.Expression arg0, org.eclipse.jdt.internal.compiler.lookup.BlockScope arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.eclipse.jdt.internal.compiler.ast.Expression.resolveType
        // Доступ к полям: org.eclipse.jdt.internal.compiler.ast.Expression.resolvedType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.eclipse.jdt.internal.compiler.lookup.TypeBinding skipResolveInitializerIfAlreadyCalled2(org.eclipse.jdt.internal.compiler.ast.Expression arg0, org.eclipse.jdt.internal.compiler.lookup.BlockScope arg1, org.eclipse.jdt.internal.compiler.ast.LocalDeclaration arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals, org.eclipse.jdt.internal.compiler.ast.Expression.resolveType
        // Доступ к полям: org.eclipse.jdt.internal.compiler.ast.Expression.resolvedType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
