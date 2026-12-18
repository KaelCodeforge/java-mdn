// @require-jdk 22
public class ModuleJob051NativeAccess {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("isNativeAccessEnabled");
        Module base = Object.class.getModule();
        Module unnamed = ModuleJob051NativeAccess.class.getModule();
        Module logging = ModuleLayer.boot().findModule("java.logging").orElseThrow();
        System.out.println("java.base 可以访问受限方法: " + base.isNativeAccessEnabled());
        System.out.println("未命名模块（未开启 native access）: " + unnamed.isNativeAccessEnabled());
        System.out.println("java.logging（未开启 native access）: " + logging.isNativeAccessEnabled());
    }
}
