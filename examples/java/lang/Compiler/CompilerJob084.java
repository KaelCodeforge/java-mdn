public class CompilerJob084 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("compileClass-basic");
        boolean compiled = Compiler.compileClass(String.class);
        System.out.println("无编译器时 compileClass(String.class) -> " + compiled);

        section("compileClasses-basic");
        System.out.println("无编译器时 compileClasses(\"java.lang.String\") -> " + Compiler.compileClasses("java.lang.String"));

        section("command-basic");
        Object result = Compiler.command("some-command");
        System.out.println("无编译器时 command -> " + result);

        section("enable-basic");
        Compiler.enable();
        System.out.println("enable() 调用完成，无返回值");

        section("disable-basic");
        Compiler.disable();
        System.out.println("disable() 调用完成，无返回值");

        section("class-basic");
        System.out.println("compileClass -> " + Compiler.compileClass(CompilerJob084.class));
        System.out.println("compileClasses -> " + Compiler.compileClasses("CompilerJob084"));
        System.out.println("command -> " + Compiler.command(CompilerJob084.class));
        Compiler.enable();
        Compiler.disable();
        System.out.println("enable/disable 已调用");
    }
}
