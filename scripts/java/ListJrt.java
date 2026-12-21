import java.lang.reflect.Modifier;
import java.net.URI;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * 列出某个/某些包里所有 public 顶层类型的权威名单——JDK 9+ 版。
 *
 * ListTypes.java 读的是 JDK 8 的 rt.jar；JDK 9 之后类文件在 jimage（lib/modules）里，
 * 用 jrt 文件系统遍历所有模块，反射判定 public，结果按全限定名排序输出。
 *
 * 用法（JDK 11+ 可直接以源码方式运行）：
 *   java ListJrt.java java.lang,java.util
 */
public class ListJrt {
    public static void main(String[] args) throws Exception {
        Set<String> prefixes = new HashSet<>(Arrays.asList(args[0].split(",")));
        FileSystem fs = FileSystems.newFileSystem(URI.create("jrt:/"), Map.of());
        Path modules = fs.getPath("/modules");
        TreeSet<String> names = new TreeSet<>();
        try (DirectoryStream<Path> mods = Files.newDirectoryStream(modules)) {
            for (Path mod : mods) {
                for (String pkg : prefixes) {
                    Path dir = mod.resolve(pkg.replace('.', '/'));
                    if (!Files.isDirectory(dir)) continue;
                    try (DirectoryStream<Path> classes = Files.newDirectoryStream(dir, "*.class")) {
                        for (Path p : classes) {
                            String fn = p.getFileName().toString();
                            // 嵌套类型带 $，只保留顶层；package-info 之类不参与
                            if (fn.contains("$") || fn.equals("package-info.class")) continue;
                            String cn = pkg + "." + fn.substring(0, fn.length() - 6);
                            if (isPublic(cn)) names.add(cn);
                        }
                    }
                }
            }
        }
        for (String s : names) System.out.println(s);
        System.err.println("共 " + names.size() + " 个公开顶层类型");
    }

    private static boolean isPublic(String cn) {
        try {
            Class<?> c = Class.forName(cn, false, ListJrt.class.getClassLoader());
            return Modifier.isPublic(c.getModifiers()) && c.getDeclaringClass() == null;
        } catch (Throwable t) {
            // 模块未解析等罕见情况：宁可保留，由调用方人工核对，也别悄悄漏掉
            return true;
        }
    }
}
