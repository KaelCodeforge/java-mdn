import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

public class ThreadGroupThreads {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {

        section("activeCount-running");
        ThreadGroup group = new ThreadGroup("count-group");
        CountDownLatch started = new CountDownLatch(1);
        Thread worker = new Thread(group, () -> {
            started.countDown();
            try {
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                // 被主线程 interrupt 后退出
            }
        }, "worker");
        System.out.println("启动前 activeCount() -> " + group.activeCount());
        worker.start();
        started.await();
        System.out.println("运行中 activeCount() -> " + group.activeCount());
        worker.interrupt();
        worker.join();
        System.out.println("结束后 activeCount() -> " + group.activeCount());

        section("activeCount-subgroups");
        ThreadGroup root = new ThreadGroup("count-root");
        ThreadGroup child = new ThreadGroup(root, "count-child");
        CountDownLatch gate = new CountDownLatch(1);
        Thread rootWorker = new Thread(root, () -> {
            try {
                gate.await();
            } catch (InterruptedException e) {
                // 结束
            }
        }, "root-worker");
        Thread childWorker = new Thread(child, () -> {
            try {
                gate.await();
            } catch (InterruptedException e) {
                // 结束
            }
        }, "child-worker");
        rootWorker.start();
        childWorker.start();
        System.out.println("root.activeCount()（含子组）-> " + root.activeCount());
        System.out.println("child.activeCount() -> " + child.activeCount());
        gate.countDown();
        rootWorker.join();
        childWorker.join();
        System.out.println("线程结束后 root.activeCount() -> " + root.activeCount());

        section("activeGroupCount-basic");
        ThreadGroup gRoot = new ThreadGroup("group-root");
        System.out.println("没有子组时 -> " + gRoot.activeGroupCount());
        ThreadGroup childA = new ThreadGroup(gRoot, "childA");
        ThreadGroup childB = new ThreadGroup(gRoot, "childB");
        new ThreadGroup(childA, "grandchild");
        System.out.println("root.activeGroupCount() -> " + gRoot.activeGroupCount());
        System.out.println("childA.activeGroupCount() -> " + childA.activeGroupCount());
        childB.destroy();
        System.out.println("销毁 childB 后 root.activeGroupCount() -> " + gRoot.activeGroupCount());

        section("enumerate-threads");
        ThreadGroup enumRoot = new ThreadGroup("enum-root");
        ThreadGroup enumChild = new ThreadGroup(enumRoot, "enum-child");
        CountDownLatch enumGate = new CountDownLatch(1);
        Thread rootThread = new Thread(enumRoot, () -> {
            try {
                enumGate.await();
            } catch (InterruptedException e) {
                // 结束
            }
        }, "root-thread");
        Thread childThread = new Thread(enumChild, () -> {
            try {
                enumGate.await();
            } catch (InterruptedException e) {
                // 结束
            }
        }, "child-thread");
        rootThread.start();
        childThread.start();
        Thread[] allThreads = new Thread[4];
        int allCount = enumRoot.enumerate(allThreads);
        List<String> allNames = new ArrayList<>();
        for (int i = 0; i < allCount; i++) {
            allNames.add(allThreads[i].getName());
        }
        Collections.sort(allNames);
        System.out.println("enumerate(Thread[]) 返回 -> " + allCount + "，包含 " + allNames);
        System.out.println("超出返回值的槽位仍为 null -> " + (allThreads[allCount] == null));
        Thread[] directThreads = new Thread[4];
        int directCount = enumRoot.enumerate(directThreads, false);
        List<String> directNames = new ArrayList<>();
        for (int i = 0; i < directCount; i++) {
            directNames.add(directThreads[i].getName());
        }
        System.out.println("enumerate(Thread[], false) 返回 -> " + directCount + "，只含本组 " + directNames);
        Thread[] shortThreads = new Thread[1];
        System.out.println("数组长度 1 时返回 -> " + enumRoot.enumerate(shortThreads, true)
                + "，多出的线程被静默忽略");
        enumGate.countDown();
        rootThread.join();
        childThread.join();

        section("enumerate-groups");
        ThreadGroup groupsRoot = new ThreadGroup("enum-groups");
        ThreadGroup groupsChild = new ThreadGroup(groupsRoot, "child");
        new ThreadGroup(groupsChild, "grandchild");
        ThreadGroup[] allGroups = new ThreadGroup[4];
        int groupsCount = groupsRoot.enumerate(allGroups);
        List<String> groupNames = new ArrayList<>();
        for (int i = 0; i < groupsCount; i++) {
            groupNames.add(allGroups[i].getName());
        }
        Collections.sort(groupNames);
        System.out.println("enumerate(ThreadGroup[]) 返回 -> " + groupsCount + "，包含 " + groupNames);
        ThreadGroup[] directGroups = new ThreadGroup[4];
        int directGroupsCount = groupsRoot.enumerate(directGroups, false);
        System.out.println("enumerate(ThreadGroup[], false) 返回 -> " + directGroupsCount
                + "，只含直接子组 " + directGroups[0].getName());
        ThreadGroup[] shortGroups = new ThreadGroup[1];
        System.out.println("数组长度 1 时返回 -> " + groupsRoot.enumerate(shortGroups, true)
                + "，多出的子组被静默忽略");

        section("interrupt-basic");
        ThreadGroup intRoot = new ThreadGroup("interrupt-root");
        ThreadGroup intChild = new ThreadGroup(intRoot, "interrupt-child");
        CountDownLatch intStarted = new CountDownLatch(2);
        final boolean[] interrupted = new boolean[2];
        Thread intRootThread = new Thread(intRoot, () -> {
            intStarted.countDown();
            try {
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                interrupted[0] = true;
            }
        }, "root-worker");
        Thread intChildThread = new Thread(intChild, () -> {
            intStarted.countDown();
            try {
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                interrupted[1] = true;
            }
        }, "child-worker");
        intRootThread.start();
        intChildThread.start();
        intStarted.await();
        intRoot.interrupt();
        intRootThread.join();
        intChildThread.join();
        System.out.println("本组线程被中断 -> " + interrupted[0]);
        System.out.println("子组线程也被递归中断 -> " + interrupted[1]);

        section("list-basic");
        ThreadGroup listRoot = new ThreadGroup("list-root");
        ThreadGroup listChild = new ThreadGroup(listRoot, "list-child");
        listRoot.setMaxPriority(Thread.MIN_PRIORITY);
        listRoot.list();
        System.out.println("上面就是 list() 打印到标准输出的组信息");

        section("uncaughtException-custom");
        ThreadGroup handlerGroup = new ThreadGroup("handler-group") {
            @Override
            public void uncaughtException(Thread t, Throwable e) {
                System.out.println("捕获到未捕获异常：线程=" + t.getName()
                        + "，异常=" + e.getClass().getSimpleName() + "：" + e.getMessage());
            }
        };
        Thread failing = new Thread(handlerGroup, () -> {
            throw new IllegalStateException("boom");
        }, "failing-thread");
        failing.start();
        failing.join();

        section("uncaughtException-forward");
        AtomicReference<String> captured = new AtomicReference<>();
        ThreadGroup parentHandler = new ThreadGroup("parent-handler") {
            @Override
            public void uncaughtException(Thread t, Throwable e) {
                captured.set(t.getName() + " -> " + e);
            }
        };
        ThreadGroup plainChild = new ThreadGroup(parentHandler, "plain-child");
        Thread plainThread = new Thread(plainChild, "manual-thread");
        plainChild.uncaughtException(plainThread, new IllegalArgumentException("bad-argument"));
        System.out.println("子组转发给父组处理 -> " + captured.get());
    }
}
