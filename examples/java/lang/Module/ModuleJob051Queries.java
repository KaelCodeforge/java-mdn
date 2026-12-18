// @require-jdk 17
import java.lang.module.ModuleDescriptor;
import java.lang.reflect.AnnotatedElement;
import java.nio.file.spi.FileSystemProvider;

public class ModuleJob051Queries {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        Module unnamed = ModuleJob051Queries.class.getModule();
        Module base = Object.class.getModule();
        System.out.println("当前类所在的模块 isNamed: " + unnamed.isNamed());
        System.out.println("Object 所在的模块名: " + base.getName());
        System.out.println("Module 实现了 AnnotatedElement: " + (base instanceof AnnotatedElement));
        System.out.println("java.lang 在 java.base 里: " + base.getPackages().contains("java.lang"));

        section("isNamed");
        Module unnamed2 = ModuleJob051Queries.class.getModule();
        Module base2 = Object.class.getModule();
        System.out.println("应用类的模块 isNamed: " + unnamed2.isNamed());
        System.out.println("java.base 的 isNamed: " + base2.isNamed());

        section("getName");
        Module unnamed3 = ModuleJob051Queries.class.getModule();
        Module base3 = Object.class.getModule();
        System.out.println("未命名模块 getName: " + unnamed3.getName());
        System.out.println("java.base getName: " + base3.getName());

        section("toString");
        Module unnamed4 = ModuleJob051Queries.class.getModule();
        Module base4 = Object.class.getModule();
        System.out.println("java.base: " + base4);
        System.out.println("未命名模块以固定前缀开头: " + unnamed4.toString().startsWith("unnamed module @"));
        System.out.println("toString 与 getName 的关系: " + base4.toString().equals("module " + base4.getName()));

        section("getDescriptor");
        Module unnamed5 = ModuleJob051Queries.class.getModule();
        Module base5 = Object.class.getModule();
        ModuleDescriptor descriptor = base5.getDescriptor();
        System.out.println("未命名模块 getDescriptor: " + unnamed5.getDescriptor());
        System.out.println("java.base 描述符名: " + descriptor.name());
        System.out.println("java.base 是开放模块: " + descriptor.isOpen());
        System.out.println("java.base 是自动模块: " + descriptor.isAutomatic());

        section("getLayer");
        Module unnamed6 = ModuleJob051Queries.class.getModule();
        Module base6 = Object.class.getModule();
        System.out.println("未命名模块 getLayer: " + unnamed6.getLayer());
        System.out.println("java.base 在引导层: " + (base6.getLayer() == ModuleLayer.boot()));

        section("getPackages");
        Module unnamed7 = ModuleJob051Queries.class.getModule();
        Module base7 = Object.class.getModule();
        System.out.println("java.base 含 java.lang: " + base7.getPackages().contains("java.lang"));
        System.out.println("java.base 含 java.util: " + base7.getPackages().contains("java.util"));
        System.out.println("java.base 含 no.such: " + base7.getPackages().contains("no.such"));
        System.out.println("未命名模块含默认包（空字符串）: " + unnamed7.getPackages().contains(""));

        section("getClassLoader");
        Module unnamed8 = ModuleJob051Queries.class.getModule();
        Module base8 = Object.class.getModule();
        System.out.println("java.base 的类加载器（引导加载器用 null 表示）: " + base8.getClassLoader());
        System.out.println("未命名模块的类加载器就是定义该类的加载器: "
                + (unnamed8.getClassLoader() == ModuleJob051Queries.class.getClassLoader()));

        section("getAnnotation");
        Module unnamed9 = ModuleJob051Queries.class.getModule();
        Module base9 = Object.class.getModule();
        System.out.println("未命名模块 getAnnotation: " + unnamed9.getAnnotation(Deprecated.class));
        System.out.println("java.base getAnnotation: " + base9.getAnnotation(Deprecated.class));
        try {
            base9.getAnnotation(null);
        } catch (NullPointerException e) {
            System.out.println("getAnnotation(null): " + e.getClass().getSimpleName());
        }

        section("getAnnotations");
        Module unnamed10 = ModuleJob051Queries.class.getModule();
        Module base10 = Object.class.getModule();
        System.out.println("未命名模块 getAnnotations 长度: " + unnamed10.getAnnotations().length);
        System.out.println("java.base getAnnotations 长度: " + base10.getAnnotations().length);

        section("getDeclaredAnnotations");
        Module unnamed11 = ModuleJob051Queries.class.getModule();
        Module base11 = Object.class.getModule();
        System.out.println("未命名模块 getDeclaredAnnotations 长度: " + unnamed11.getDeclaredAnnotations().length);
        System.out.println("java.base getDeclaredAnnotations 长度: " + base11.getDeclaredAnnotations().length);

        section("canRead");
        Module unnamed12 = ModuleJob051Queries.class.getModule();
        Module base12 = Object.class.getModule();
        System.out.println("未命名模块读取所有模块: " + unnamed12.canRead(base12));
        System.out.println("模块读取自己: " + base12.canRead(base12));
        System.out.println("java.base 读取未命名模块: " + base12.canRead(unnamed12));
        try {
            base12.canRead(null);
        } catch (NullPointerException e) {
            System.out.println("canRead(null): " + e.getClass().getSimpleName());
        }

        section("canUse");
        Module unnamed13 = ModuleJob051Queries.class.getModule();
        Module base13 = Object.class.getModule();
        System.out.println("未命名模块 canUse 恒为 true: " + unnamed13.canUse(String.class));
        System.out.println("java.base 使用 FileSystemProvider: " + base13.canUse(FileSystemProvider.class));
        System.out.println("java.base 使用 CharSequence: " + base13.canUse(CharSequence.class));
        try {
            base13.canUse(null);
        } catch (NullPointerException e) {
            System.out.println("canUse(null): " + e.getClass().getSimpleName());
        }

        section("isExported");
        Module unnamed14 = ModuleJob051Queries.class.getModule();
        Module base14 = Object.class.getModule();
        System.out.println("java.base 无条件导出 java.lang: " + base14.isExported("java.lang"));
        System.out.println("java.base 无条件导出 sun.misc: " + base14.isExported("sun.misc"));
        System.out.println("java.base 把 java.lang 导出给未命名模块: " + base14.isExported("java.lang", unnamed14));
        System.out.println("java.base 把 java.lang 导出给自己: " + base14.isExported("java.lang", base14));
        System.out.println("java.base 导出不存在的包: " + base14.isExported("no.such"));
        System.out.println("未命名模块的 isExported 恒为 true: " + unnamed14.isExported("no.such"));
        try {
            base14.isExported(null);
        } catch (NullPointerException e) {
            System.out.println("isExported(null): " + e.getClass().getSimpleName());
        }

        section("isOpen");
        Module unnamed15 = ModuleJob051Queries.class.getModule();
        Module base15 = Object.class.getModule();
        System.out.println("java.base 无条件开放 java.lang: " + base15.isOpen("java.lang"));
        System.out.println("java.base 对未命名模块开放 java.lang: " + base15.isOpen("java.lang", unnamed15));
        System.out.println("java.base 对自己开放 java.lang: " + base15.isOpen("java.lang", base15));
        System.out.println("java.base 开放不存在的包: " + base15.isOpen("no.such"));
        System.out.println("未命名模块的 isOpen 恒为 true: " + unnamed15.isOpen("no.such"));
        try {
            base15.isOpen(null);
        } catch (NullPointerException e) {
            System.out.println("isOpen(null): " + e.getClass().getSimpleName());
        }
    }
}
