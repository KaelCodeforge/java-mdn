import java.lang.reflect.Modifier;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * 列出某个包里所有 public 顶层类型（用 rt.jar 里的类名 + 反射的 public 判定）。
 * gen_pkg.py 用它拿「这个包到底有哪些类型」的权威名单，不靠人肉抄包页。
 *
 * 用法：java ListTypes &lt;rt.jar 路径&gt; &lt;包名,逗号分隔&gt;
 */
public class ListTypes {
    public static void main(String[] args) throws Exception {
        Set<String> prefixes = new HashSet<String>(Arrays.asList(args[1].split(",")));
        ZipFile zip = new ZipFile(args[0]);
        TreeSet<String> names = new TreeSet<String>();
        for (Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements(); ) {
            String n = e.nextElement().getName();
            if (!n.endsWith(".class") || n.indexOf('$') >= 0) continue;
            String cn = n.substring(0, n.length() - 6).replace('/', '.');
            String pkg = cn.substring(0, cn.lastIndexOf('.'));
            if (!prefixes.contains(pkg)) continue;
            try {
                Class<?> c = Class.forName(cn, false, ListTypes.class.getClassLoader());
                if (Modifier.isPublic(c.getModifiers())) names.add(cn);
            } catch (Throwable t) { }
        }
        for (String s : names) System.out.println(s);
        System.err.println("共 " + names.size() + " 个公开顶层类型");
    }
}
