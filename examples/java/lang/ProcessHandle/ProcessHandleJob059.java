// @require-jdk 17
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/** ProcessHandle 的 17 个成员：查询本机进程、遍历子进程、读取信息与终止请求 */
public class ProcessHandleJob059 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("pid");
        ProcessHandle selfPid = ProcessHandle.current();
        System.out.println("pid() 为正数 -> " + (selfPid.pid() > 0));
        System.out.println("两次取到的当前 pid 相同 -> " + (ProcessHandle.current().pid() == selfPid.pid()));

        section("of");
        long currentPid = ProcessHandle.current().pid();
        Optional<ProcessHandle> foundByPid = ProcessHandle.of(currentPid);
        System.out.println("of(当前 pid) 非空 -> " + foundByPid.isPresent());
        System.out.println("of 返回的句柄 pid 一致 -> " + (foundByPid.get().pid() == currentPid));
        System.out.println("of(Long.MAX_VALUE) 为空 -> " + !ProcessHandle.of(Long.MAX_VALUE).isPresent());

        section("current");
        ProcessHandle currentHandle = ProcessHandle.current();
        System.out.println("current() 返回非 null -> " + (currentHandle != null));
        System.out.println("current().pid() 等于当前 pid -> " + (currentHandle.pid() == ProcessHandle.current().pid()));
        try {
            currentHandle.destroy();
        } catch (IllegalStateException ex) {
            System.out.println("current() 句柄不能 destroy 自己 -> " + ex.getClass().getSimpleName());
        }

        section("parent");
        ProcessHandle selfParent = ProcessHandle.current();
        Optional<ProcessHandle> parentOfSelf = selfParent.parent();
        System.out.println("parent() 返回 Optional -> " + (parentOfSelf instanceof Optional));
        System.out.println("父进程存在时 pid 与当前进程不同 -> " + (!parentOfSelf.isPresent() || parentOfSelf.get().pid() != selfParent.pid()));

        section("children");
        ProcessHandle selfChildren = ProcessHandle.current();
        Process childProcess = new ProcessBuilder("/bin/sleep", "30").start();
        ProcessHandle childHandle = childProcess.toHandle();
        boolean listedAsChild = false;
        for (int i = 0; i < 40 && !listedAsChild; i++) {
            listedAsChild = selfChildren.children().anyMatch(h -> h.pid() == childHandle.pid());
            if (!listedAsChild) {
                Thread.sleep(50);
            }
        }
        System.out.println("children() 包含直接子进程 -> " + listedAsChild);
        System.out.println("children() 返回串行 Stream -> " + !selfChildren.children().isParallel());
        childProcess.destroyForcibly();
        childProcess.waitFor();

        section("descendants");
        ProcessHandle selfDesc = ProcessHandle.current();
        Process descendantProcess = new ProcessBuilder("/bin/sh", "-c", "sleep 30").start();
        ProcessHandle descendantHandle = descendantProcess.toHandle();
        boolean listedAsDescendant = false;
        for (int i = 0; i < 40 && !listedAsDescendant; i++) {
            listedAsDescendant = selfDesc.descendants().anyMatch(h -> h.pid() == descendantHandle.pid());
            if (!listedAsDescendant) {
                Thread.sleep(50);
            }
        }
        System.out.println("descendants() 包含子进程 -> " + listedAsDescendant);
        System.out.println("descendants() 返回串行 Stream -> " + !selfDesc.descendants().isParallel());
        descendantProcess.destroyForcibly();
        descendantProcess.waitFor();

        section("allProcesses");
        long selfAllPid = ProcessHandle.current().pid();
        System.out.println("allProcesses() 包含当前进程 -> " + ProcessHandle.allProcesses().anyMatch(h -> h.pid() == selfAllPid));
        System.out.println("allProcesses() 返回串行 Stream -> " + !ProcessHandle.allProcesses().isParallel());
        System.out.println("至少能看到一个存活进程 -> " + (ProcessHandle.allProcesses().filter(ProcessHandle::isAlive).count() > 0));

        section("info");
        ProcessHandle selfInfo = ProcessHandle.current();
        ProcessHandle.Info infoSnapshot = selfInfo.info();
        System.out.println("info() 返回非 null -> " + (infoSnapshot != null));
        System.out.println("command 是 Optional -> " + (infoSnapshot.command() instanceof Optional));

        section("Info");
        ProcessHandle.Info infoOfCurrent = ProcessHandle.current().info();
        System.out.println("句柄是 ProcessHandle.Info -> " + (infoOfCurrent instanceof ProcessHandle.Info));
        System.out.println("command 在当前平台可读取 -> " + infoOfCurrent.command().isPresent());
        System.out.println("startInstant 在当前平台可读取 -> " + infoOfCurrent.startInstant().isPresent());

        section("onExit");
        Process shortProcess = new ProcessBuilder("/bin/sleep", "1").start();
        ProcessHandle exitHandle = shortProcess.toHandle();
        CompletableFuture<ProcessHandle> exitFuture = exitHandle.onExit();
        System.out.println("进程退出前 isDone -> " + exitFuture.isDone());
        ProcessHandle exitedHandle = exitFuture.get();
        System.out.println("onExit 完成后返回同一句柄 -> " + exitedHandle.equals(exitHandle));
        System.out.println("进程退出后 isDone -> " + exitFuture.isDone());
        try {
            ProcessHandle.current().onExit();
        } catch (IllegalStateException ex) {
            System.out.println("对当前进程 onExit -> " + ex.getClass().getSimpleName());
        }

        section("supportsNormalTermination");
        ProcessHandle selfNormal = ProcessHandle.current();
        System.out.println("当前进程 supportsNormalTermination -> " + selfNormal.supportsNormalTermination());
        Process normalProcess = new ProcessBuilder("/bin/sleep", "30").start();
        try {
            System.out.println("子进程 supportsNormalTermination -> " + normalProcess.toHandle().supportsNormalTermination());
        } finally {
            normalProcess.destroyForcibly();
            normalProcess.waitFor();
        }

        section("destroy");
        Process destroyProcess = new ProcessBuilder("/bin/sleep", "30").start();
        ProcessHandle destroyHandle = destroyProcess.toHandle();
        System.out.println("destroy() 返回 -> " + destroyHandle.destroy());
        System.out.println("子进程在超时内退出 -> " + destroyProcess.waitFor(5, TimeUnit.SECONDS));
        System.out.println("退出后 isAlive() -> " + destroyHandle.isAlive());
        try {
            ProcessHandle.current().destroy();
        } catch (IllegalStateException ex) {
            System.out.println("对当前进程 destroy -> " + ex.getClass().getSimpleName());
        }

        section("destroyForcibly");
        Process forciblyProcess = new ProcessBuilder("/bin/sleep", "30").start();
        ProcessHandle forciblyHandle = forciblyProcess.toHandle();
        System.out.println("destroyForcibly() 返回 -> " + forciblyHandle.destroyForcibly());
        System.out.println("子进程在超时内退出 -> " + forciblyProcess.waitFor(5, TimeUnit.SECONDS));
        System.out.println("退出后 isAlive() -> " + forciblyHandle.isAlive());
        try {
            ProcessHandle.current().destroyForcibly();
        } catch (IllegalStateException ex) {
            System.out.println("对当前进程 destroyForcibly -> " + ex.getClass().getSimpleName());
        }

        section("isAlive");
        ProcessHandle selfAlive = ProcessHandle.current();
        System.out.println("当前进程 isAlive() -> " + selfAlive.isAlive());
        Process finishedProcess = new ProcessBuilder("/bin/echo", "done").start();
        finishedProcess.waitFor();
        System.out.println("已结束进程 isAlive() -> " + finishedProcess.toHandle().isAlive());

        section("equals");
        ProcessHandle selfEquals = ProcessHandle.current();
        ProcessHandle sameAsSelf = ProcessHandle.of(selfEquals.pid()).get();
        System.out.println("equals(自己) -> " + selfEquals.equals(selfEquals));
        System.out.println("equals(同 pid 句柄) -> " + selfEquals.equals(sameAsSelf));
        System.out.println("equals(null) -> " + selfEquals.equals(null));
        System.out.println("equals(非 ProcessHandle) -> " + selfEquals.equals("not a handle"));

        section("hashCode");
        ProcessHandle selfHash = ProcessHandle.current();
        ProcessHandle sameHash = ProcessHandle.of(selfHash.pid()).get();
        System.out.println("equals 相同的句柄 hashCode 相同 -> " + (selfHash.equals(sameHash) && selfHash.hashCode() == sameHash.hashCode()));
        System.out.println("同一对象两次 hashCode 相同 -> " + (selfHash.hashCode() == selfHash.hashCode()));

        section("compareTo");
        ProcessHandle selfCompare = ProcessHandle.current();
        ProcessHandle sameCompare = ProcessHandle.of(selfCompare.pid()).get();
        System.out.println("compareTo(自己) -> " + selfCompare.compareTo(selfCompare));
        System.out.println("compareTo(同 pid 句柄) -> " + selfCompare.compareTo(sameCompare));
        try {
            selfCompare.compareTo(null);
        } catch (NullPointerException ex) {
            System.out.println("compareTo(null) -> " + ex.getClass().getSimpleName());
        }
    }
}
