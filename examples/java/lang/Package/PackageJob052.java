import java.io.FileOutputStream;
import java.lang.annotation.Annotation;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.jar.Attributes;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.zip.ZipEntry;

/**
 * java.lang.Package 页面的示例。
 *
 * 两个辅助方法在临时目录里动态造包：
 * - annotatedPackage()：编译出带 package-info 注解的 demo.pkg（目录加载，没有清单）；
 * - manifestPackage(specVersion, sealed)：把 demo.pkg 打进带清单的 jar，用来演示
 *   规范/实现信息、密封和 isCompatibleWith。
 */
public class PackageJob052 {
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    private static URLClassLoader annotationLoader;
    private static Package annotationPkg;
    static URL demoJarUrl;

    static void write(Path path, String content) throws Exception {
        Files.write(path, content.getBytes(StandardCharsets.UTF_8));
    }

    static int compile(Path outDir, String... sources) throws Exception {
        javax.tools.JavaCompiler javac = javax.tools.ToolProvider.getSystemJavaCompiler();
        String[] args = new String[sources.length + 2];
        args[0] = "-d";
        args[1] = outDir.toString();
        System.arraycopy(sources, 0, args, 2, sources.length);
        return javac.run(null, null, null, args);
    }

    /** 编译一个没有清单、但 package-info 带注解的包 demo.pkg，并返回它的 Package 对象。 */
    static Package annotatedPackage() throws Exception {
        if (annotationPkg != null) {
            return annotationPkg;
        }
        Path dir = Files.createTempDirectory("pkgdemo");
        Path pkgDir = dir.resolve("demo/pkg");
        Files.createDirectories(pkgDir);
        write(pkgDir.resolve("Tag.java"),
                "package demo.pkg;\n"
                + "import java.lang.annotation.*;\n"
                + "@Retention(RetentionPolicy.RUNTIME)\n"
                + "public @interface Tag { String value(); }\n");
        write(pkgDir.resolve("Mark.java"),
                "package demo.pkg;\n"
                + "import java.lang.annotation.*;\n"
                + "@Retention(RetentionPolicy.RUNTIME)\n"
                + "@Repeatable(Marks.class)\n"
                + "public @interface Mark { String value(); }\n");
        write(pkgDir.resolve("Marks.java"),
                "package demo.pkg;\n"
                + "import java.lang.annotation.*;\n"
                + "@Retention(RetentionPolicy.RUNTIME)\n"
                + "public @interface Marks { Mark[] value(); }\n");
        write(pkgDir.resolve("Sample.java"), "package demo.pkg; public class Sample {}\n");
        write(pkgDir.resolve("package-info.java"),
                "@Tag(\"包级标签\")\n@Mark(\"a\")\n@Mark(\"b\")\npackage demo.pkg;\n");
        compile(dir,
                pkgDir.resolve("Tag.java").toString(),
                pkgDir.resolve("Mark.java").toString(),
                pkgDir.resolve("Marks.java").toString(),
                pkgDir.resolve("Sample.java").toString(),
                pkgDir.resolve("package-info.java").toString());
        annotationLoader = new URLClassLoader(new URL[] {dir.toUri().toURL()}, null);
        annotationPkg = Class.forName("demo.pkg.Sample", false, annotationLoader).getPackage();
        return annotationPkg;
    }

    @SuppressWarnings("unchecked")
    static <A extends Annotation> Class<A> demoAnnotation(String simpleName) throws Exception {
        annotatedPackage();
        return (Class<A>) Class.forName("demo.pkg." + simpleName, false, annotationLoader);
    }

    /** 把 demo.pkg 打成带清单的 jar 再加载，返回它的 Package 对象；jar 地址存到 demoJarUrl。 */
    static Package manifestPackage(String specVersion, boolean sealed) throws Exception {
        Path dir = Files.createTempDirectory("pkgjar");
        Path pkgDir = dir.resolve("demo/pkg");
        Files.createDirectories(pkgDir);
        write(pkgDir.resolve("Sample.java"), "package demo.pkg; public class Sample {}\n");
        compile(dir, pkgDir.resolve("Sample.java").toString());

        Manifest mf = new Manifest();
        Attributes attrs = mf.getMainAttributes();
        attrs.put(Attributes.Name.MANIFEST_VERSION, "1.0");
        attrs.put(Attributes.Name.SPECIFICATION_TITLE, "演示规范");
        attrs.put(Attributes.Name.SPECIFICATION_VERSION, specVersion);
        attrs.put(Attributes.Name.SPECIFICATION_VENDOR, "演示组织");
        attrs.put(Attributes.Name.IMPLEMENTATION_TITLE, "演示实现");
        attrs.put(Attributes.Name.IMPLEMENTATION_VERSION, "9.9.9");
        attrs.put(Attributes.Name.IMPLEMENTATION_VENDOR, "演示厂商");
        if (sealed) {
            attrs.put(Attributes.Name.SEALED, "true");
        }

        Path jar = dir.resolve("demo.jar");
        try (JarOutputStream jos = new JarOutputStream(new FileOutputStream(jar.toFile()), mf)) {
            jos.putNextEntry(new ZipEntry("demo/pkg/Sample.class"));
            jos.write(Files.readAllBytes(dir.resolve("demo/pkg/Sample.class")));
            jos.closeEntry();
        }
        demoJarUrl = jar.toUri().toURL();
        URLClassLoader loader = new URLClassLoader(new URL[] {demoJarUrl}, null);
        return Class.forName("demo.pkg.Sample", false, loader).getPackage();
    }

    public static void main(String[] args) throws Exception {
        section("getName-basic");
        Package lang = String.class.getPackage();
        System.out.println("java.lang 包的名称: " + lang.getName());
        System.out.println("目录加载的包名称: " + annotatedPackage().getName());
        System.out.println("默认包的类没有 Package: " + (PackageJob052.class.getPackage() == null));

        section("toString-basic");
        Package plain = annotatedPackage();
        System.out.println("没有规范信息时: " + plain.toString());
        System.out.println("以 \"package \" + 包名开头: " + lang.toString().startsWith("package " + lang.getName()));
        System.out.println("已知规范标题时附加标题: " + lang.toString().contains(lang.getSpecificationTitle()));
        System.out.println("已知规范版本时附加版本号: " + lang.toString().contains(lang.getSpecificationVersion()));

        section("hashCode-basic");
        System.out.println("等于包名的 hashCode: " + (lang.hashCode() == lang.getName().hashCode()));
        System.out.println("与字符串 \"java.lang\" 的哈希相等: " + (lang.hashCode() == "java.lang".hashCode()));
        Package plain2 = annotatedPackage();
        System.out.println("demo.pkg 的哈希等于包名字符串的哈希: " + (plain2.hashCode() == "demo.pkg".hashCode()));

        section("getPackage-basic");
        Package found = Package.getPackage("java.lang");
        System.out.println("找到 java.lang: " + (found != null && "java.lang".equals(found.getName())));
        System.out.println("不存在的包返回: " + Package.getPackage("no.such.package"));
        annotatedPackage();
        System.out.println("别的类加载器定义的 demo.pkg 查不到: " + Package.getPackage("demo.pkg"));
        try {
            Package.getPackage(null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("getPackages-basic");
        Package[] packages = Package.getPackages();
        boolean hasLang = false;
        boolean hasDemo = false;
        for (Package p : packages) {
            if ("java.lang".equals(p.getName())) {
                hasLang = true;
            }
            if ("demo.pkg".equals(p.getName())) {
                hasDemo = true;
            }
        }
        System.out.println("数组非空: " + (packages.length > 0));
        System.out.println("包含 java.lang: " + hasLang);
        System.out.println("包含别的类加载器的 demo.pkg: " + hasDemo);
        System.out.println("每次调用返回新数组: " + (Package.getPackages() != Package.getPackages()));

        section("isSealed-basic");
        Package runtime = String.class.getPackage();
        System.out.println("java.lang 未密封: " + runtime.isSealed());
        System.out.println("没有清单的 demo.pkg 未密封: " + annotatedPackage().isSealed());
        Package sealed = manifestPackage("2.3", true);
        System.out.println("清单里写了 Sealed: true 的包: " + sealed.isSealed());

        section("isSealed-url");
        Package sealed2 = manifestPackage("2.3", true);
        System.out.println("对定义它的 jar 地址密封: " + sealed2.isSealed(demoJarUrl));
        System.out.println("对另一个地址不密封: " + sealed2.isSealed(new URL("file:/tmp/other.jar")));
        Package open = manifestPackage("2.3", false);
        System.out.println("未密封的包对任何地址都是 false: " + open.isSealed(demoJarUrl));
        try {
            open.isSealed((URL) null);
        } catch (NullPointerException e) {
            System.out.println("url 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("isCompatibleWith-basic");
        Package spec23 = manifestPackage("2.3", false);
        System.out.println("规范 2.3 满足 2.1: " + spec23.isCompatibleWith("2.1"));
        System.out.println("规范 2.3 满足 2.3: " + spec23.isCompatibleWith("2.3"));
        System.out.println("规范 2.3 满足 2.3.0: " + spec23.isCompatibleWith("2.3.0"));
        System.out.println("规范 2.3 不满足 2.3.1: " + spec23.isCompatibleWith("2.3.1"));
        System.out.println("规范 2.3 不满足 2.4: " + spec23.isCompatibleWith("2.4"));
        System.out.println("规范 2.3 不满足 3: " + spec23.isCompatibleWith("3"));

        section("isCompatibleWith-exception");
        Package spec23b = manifestPackage("2.3", false);
        Package noSpec = annotatedPackage();
        try {
            noSpec.isCompatibleWith("1.0");
        } catch (NumberFormatException e) {
            System.out.println("包没有规范版本: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            spec23b.isCompatibleWith("");
        } catch (NumberFormatException e) {
            System.out.println("desired 为空串: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            spec23b.isCompatibleWith("2.x");
        } catch (NumberFormatException e) {
            System.out.println("desired 含非数字分量: " + e.getClass().getSimpleName());
        }
        try {
            spec23b.isCompatibleWith(null);
        } catch (NullPointerException e) {
            System.out.println("desired 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("getSpecificationTitle-basic");
        Package withSpec = manifestPackage("2.3", false);
        System.out.println("清单里的规范标题: " + withSpec.getSpecificationTitle());
        System.out.println("没有清单的包: " + annotatedPackage().getSpecificationTitle());

        section("getSpecificationVersion-basic");
        Package withSpec2 = manifestPackage("2.3", false);
        System.out.println("清单里的规范版本: " + withSpec2.getSpecificationVersion());
        System.out.println("没有清单的包: " + annotatedPackage().getSpecificationVersion());

        section("getSpecificationVendor-basic");
        Package withSpec3 = manifestPackage("2.3", false);
        System.out.println("清单里的规范供应商: " + withSpec3.getSpecificationVendor());
        System.out.println("没有清单的包: " + annotatedPackage().getSpecificationVendor());

        section("getImplementationTitle-basic");
        Package impl = manifestPackage("2.3", false);
        System.out.println("清单里的实现标题: " + impl.getImplementationTitle());
        System.out.println("没有清单的包: " + annotatedPackage().getImplementationTitle());

        section("getImplementationVersion-basic");
        Package impl2 = manifestPackage("2.3", false);
        System.out.println("清单里的实现版本: " + impl2.getImplementationVersion());
        System.out.println("没有清单的包: " + annotatedPackage().getImplementationVersion());

        section("getImplementationVendor-basic");
        Package impl3 = manifestPackage("2.3", false);
        System.out.println("清单里的实现供应商: " + impl3.getImplementationVendor());
        System.out.println("没有清单的包: " + annotatedPackage().getImplementationVendor());

        section("getAnnotation-basic");
        Package tagged = annotatedPackage();
        System.out.println("取到 package-info 上的 Tag: " + tagged.getAnnotation(demoAnnotation("Tag")));
        System.out.println("没有该注解时: " + String.class.getPackage().getAnnotation(demoAnnotation("Tag")));
        System.out.println("重复注解被容器包住时 getAnnotation 取不到: " + tagged.getAnnotation(demoAnnotation("Mark")));
        try {
            tagged.getAnnotation(null);
        } catch (NullPointerException e) {
            System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("isAnnotationPresent-basic");
        Package tagged2 = annotatedPackage();
        System.out.println("包上有 Tag 注解: " + tagged2.isAnnotationPresent(demoAnnotation("Tag")));
        System.out.println("java.lang 上没有 Tag 注解: " + String.class.getPackage().isAnnotationPresent(demoAnnotation("Tag")));
        try {
            tagged2.isAnnotationPresent(null);
        } catch (NullPointerException e) {
            System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("getAnnotations-basic");
        Package tagged3 = annotatedPackage();
        Annotation[] all = tagged3.getAnnotations();
        System.out.println("注解数组非 null: " + (all != null));
        System.out.println("得到的注解: " + java.util.Arrays.toString(all));
        System.out.println("java.lang 没有包注解: " + String.class.getPackage().getAnnotations().length);

        section("getAnnotationsByType-basic");
        Package tagged4 = annotatedPackage();
        java.lang.annotation.Annotation[] marks = tagged4.getAnnotationsByType(demoAnnotation("Mark"));
        System.out.println("可重复注解展开为两个: " + marks.length);
        System.out.println("逐个: " + java.util.Arrays.toString(marks));
        System.out.println("java.lang 上为空数组: " + String.class.getPackage().getAnnotationsByType(demoAnnotation("Mark")).length);
        try {
            tagged4.getAnnotationsByType(null);
        } catch (NullPointerException e) {
            System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("getDeclaredAnnotation-basic");
        Package tagged5 = annotatedPackage();
        System.out.println("直接出现在 package-info 上的 Tag: " + tagged5.getDeclaredAnnotation(demoAnnotation("Tag")));
        System.out.println("没有该注解时: " + String.class.getPackage().getDeclaredAnnotation(demoAnnotation("Tag")));
        System.out.println("只间接出现（在容器注解里）时取不到: " + tagged5.getDeclaredAnnotation(demoAnnotation("Mark")));
        try {
            tagged5.getDeclaredAnnotation(null);
        } catch (NullPointerException e) {
            System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("getDeclaredAnnotations-basic");
        Package tagged6 = annotatedPackage();
        Annotation[] declared = tagged6.getDeclaredAnnotations();
        System.out.println("注解数组非 null: " + (declared != null));
        System.out.println("直接标注的注解: " + java.util.Arrays.toString(declared));
        System.out.println("java.lang 为空数组: " + String.class.getPackage().getDeclaredAnnotations().length);

        section("getDeclaredAnnotationsByType-basic");
        Package tagged7 = annotatedPackage();
        Annotation[] declaredMarks = tagged7.getDeclaredAnnotationsByType(demoAnnotation("Mark"));
        System.out.println("展开后的可重复注解数量: " + declaredMarks.length);
        System.out.println("逐个: " + java.util.Arrays.toString(declaredMarks));
        System.out.println("java.lang 上为空数组: " + String.class.getPackage().getDeclaredAnnotationsByType(demoAnnotation("Mark")).length);
        try {
            tagged7.getDeclaredAnnotationsByType(null);
        } catch (NullPointerException e) {
            System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("class-overview");
        Package pkg = String.class.getPackage();
        System.out.println("同一类加载器同包共享对象: " + (pkg == Thread.class.getPackage()));
        System.out.println("包名: " + pkg.getName());
        System.out.println("toString 示例: " + annotatedPackage());
    }
}
