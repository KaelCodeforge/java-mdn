// @require-jdk 17
import java.util.Optional;

/** ProcessHandle.info()：获取进程信息快照 */
public class ProcessHandleExtra {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("info-basic");
        ProcessHandle self = ProcessHandle.current();
        ProcessHandle.Info info = self.info();
        System.out.println("info() 返回非 null -> " + (info != null));
        System.out.println("command() 返回 Optional -> " + (info.command() instanceof Optional));
        System.out.println("arguments() 返回 Optional -> " + (info.arguments() instanceof Optional));
        System.out.println("commandLine() 返回 Optional -> " + (info.commandLine() instanceof Optional));
        System.out.println("startInstant() 返回 Optional -> " + (info.startInstant() instanceof Optional));
        System.out.println("user() 返回 Optional -> " + (info.user() instanceof Optional));
        System.out.println("totalCpuDuration() 返回 Optional -> " + (info.totalCpuDuration() instanceof Optional));

        section("info-child");
        Process child = new ProcessBuilder("/bin/sleep", "30").start();
        try {
            ProcessHandle.Info childInfo = child.toHandle().info();
            System.out.println("子进程 command() 存在 -> " + childInfo.command().isPresent());
            System.out.println("子进程 command() 以 sleep 结尾 -> " + childInfo.command().get().endsWith("sleep"));
            System.out.println("子进程 arguments() 含 30 -> " + childInfo.arguments().get()[0].equals("30"));
        } finally {
            child.destroyForcibly();
            child.waitFor();
        }
    }
}
