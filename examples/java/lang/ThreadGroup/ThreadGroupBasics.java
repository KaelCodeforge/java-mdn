public class ThreadGroupBasics {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {

        section("class-tree");
        ThreadGroup root = new ThreadGroup("demo-root");
        ThreadGroup child = new ThreadGroup(root, "demo-child");
        ThreadGroup grandchild = new ThreadGroup(child, "demo-grandchild");
        System.out.println("root.getName() -> " + root.getName());
        System.out.println("child.getParent() == root -> " + (child.getParent() == root));
        System.out.println("root.parentOf(grandchild) -> " + root.parentOf(grandchild));
        System.out.println("grandchild.parentOf(root) -> " + grandchild.parentOf(root));

        section("constructors-basic");
        ThreadGroup current = Thread.currentThread().getThreadGroup();
        ThreadGroup group = new ThreadGroup("my-group");
        System.out.println("name -> " + group.getName());
        System.out.println("父组是当前线程所在组 -> " + (group.getParent() == current));

        section("constructors-parent");
        ThreadGroup parent = new ThreadGroup("parent");
        ThreadGroup childGroup = new ThreadGroup(parent, "child");
        System.out.println("child.getName() -> " + childGroup.getName());
        System.out.println("child.getParent() == parent -> " + (childGroup.getParent() == parent));
        try {
            new ThreadGroup(null, "orphan");
        } catch (NullPointerException e) {
            System.out.println("parent 为 null 抛 -> " + e.getClass().getName());
        }

        section("getName-basic");
        ThreadGroup named = new ThreadGroup("worker-group");
        System.out.println("getName() -> " + named.getName());
        ThreadGroup other = new ThreadGroup("另一组");
        System.out.println("不同组返回各自名字 -> " + other.getName());

        section("getParent-basic");
        ThreadGroup mine = new ThreadGroup("mine");
        ThreadGroup cur = Thread.currentThread().getThreadGroup();
        System.out.println("新组的父组是当前线程组 -> " + (mine.getParent() == cur));
        ThreadGroup top = cur;
        while (top.getParent() != null) {
            top = top.getParent();
        }
        System.out.println("顶层组名字 -> " + top.getName());
        System.out.println("顶层组的 getParent() -> " + top.getParent());

        section("getMaxPriority-basic");
        ThreadGroup priority = new ThreadGroup("priority-group");
        System.out.println("默认继承父组的最大优先级 -> "
                + (priority.getMaxPriority() == priority.getParent().getMaxPriority()));
        priority.setMaxPriority(3);
        System.out.println("setMaxPriority(3) 后 -> " + priority.getMaxPriority());

        section("setMaxPriority-basic");
        ThreadGroup priParent = new ThreadGroup("pri-parent");
        priParent.setMaxPriority(7);
        ThreadGroup priChild = new ThreadGroup(priParent, "pri-child");
        System.out.println("子组初始继承父组上限 -> " + priChild.getMaxPriority());
        priChild.setMaxPriority(9);
        System.out.println("子组设 9（不能超过父组上限 7）-> " + priChild.getMaxPriority());
        priChild.setMaxPriority(2);
        System.out.println("子组设 2 -> " + priChild.getMaxPriority());

        section("setMaxPriority-invalid");
        ThreadGroup invalid = new ThreadGroup("invalid-priority");
        invalid.setMaxPriority(4);
        System.out.println("先设为 4 -> " + invalid.getMaxPriority());
        invalid.setMaxPriority(Thread.MIN_PRIORITY - 1);
        System.out.println("小于 MIN_PRIORITY 时不变 -> " + invalid.getMaxPriority());
        invalid.setMaxPriority(Thread.MAX_PRIORITY + 1);
        System.out.println("大于 MAX_PRIORITY 时不变 -> " + invalid.getMaxPriority());

        section("setMaxPriority-subgroups");
        ThreadGroup parentGroup = new ThreadGroup("max-parent");
        parentGroup.setMaxPriority(8);
        ThreadGroup maxChild = new ThreadGroup(parentGroup, "max-child");
        ThreadGroup grandGroup = new ThreadGroup(maxChild, "max-grandchild");
        System.out.println("三组初始 -> " + parentGroup.getMaxPriority()
                + " / " + maxChild.getMaxPriority() + " / " + grandGroup.getMaxPriority());
        parentGroup.setMaxPriority(4);
        System.out.println("父组改 4 后递归生效 -> " + parentGroup.getMaxPriority()
                + " / " + maxChild.getMaxPriority() + " / " + grandGroup.getMaxPriority());

        section("isDaemon-basic");
        ThreadGroup daemonGroup = new ThreadGroup("daemon-check");
        System.out.println("默认 -> " + daemonGroup.isDaemon());
        daemonGroup.setDaemon(true);
        System.out.println("setDaemon(true) 后 -> " + daemonGroup.isDaemon());

        section("setDaemon-basic");
        ThreadGroup daemonSet = new ThreadGroup("daemon-set");
        System.out.println("默认 -> " + daemonSet.isDaemon());
        daemonSet.setDaemon(true);
        System.out.println("setDaemon(true) -> " + daemonSet.isDaemon());
        ThreadGroup daemonChild = new ThreadGroup(daemonSet, "daemon-child");
        System.out.println("之后创建的子组继承 -> " + daemonChild.isDaemon());
        daemonSet.setDaemon(false);
        System.out.println("setDaemon(false) -> " + daemonSet.isDaemon());

        section("parentOf-basic");
        ThreadGroup pRoot = new ThreadGroup("p-root");
        ThreadGroup pChild = new ThreadGroup(pRoot, "p-child");
        ThreadGroup pGrand = new ThreadGroup(pChild, "p-grandchild");
        System.out.println("root.parentOf(root) -> " + pRoot.parentOf(pRoot));
        System.out.println("root.parentOf(grandchild) -> " + pRoot.parentOf(pGrand));
        System.out.println("child.parentOf(grandchild) -> " + pChild.parentOf(pGrand));
        System.out.println("child.parentOf(root) -> " + pChild.parentOf(pRoot));
        System.out.println("root.parentOf(null) -> " + pRoot.parentOf(null));

        section("toString-basic");
        ThreadGroup toStr = new ThreadGroup("demo");
        toStr.setMaxPriority(Thread.MIN_PRIORITY);
        System.out.println(toStr.toString());
        System.out.println("包含名字 -> " + toStr.toString().contains("name=demo"));

        section("checkAccess-basic");
        ThreadGroup access = new ThreadGroup("access-check");
        access.checkAccess();
        System.out.println("没有安全管理器时 checkAccess() 直接返回");
        System.out.println("SecurityManager -> " + System.getSecurityManager());

        section("isDestroyed-basic");
        ThreadGroup destroyedCheck = new ThreadGroup("destroy-check");
        System.out.println("销毁前 -> " + destroyedCheck.isDestroyed());
        destroyedCheck.destroy();
        System.out.println("destroy() 后 -> " + destroyedCheck.isDestroyed());

        section("destroy-basic");
        ThreadGroup destroyParent = new ThreadGroup("destroy-parent");
        ThreadGroup destroyChild = new ThreadGroup(destroyParent, "destroy-child");
        destroyParent.destroy();
        System.out.println("parent.isDestroyed() -> " + destroyParent.isDestroyed());
        System.out.println("child.isDestroyed() -> " + destroyChild.isDestroyed());

        section("destroy-nonempty");
        ThreadGroup busy = new ThreadGroup("busy");
        Thread busyThread = new Thread(busy, () -> {
            try {
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                // 被主线程 interrupt 后退出
            }
        }, "busy-thread");
        busyThread.start();
        try {
            busy.destroy();
        } catch (IllegalThreadStateException e) {
            System.out.println("组内还有线程时 destroy() 抛 -> " + e.getClass().getName());
        }
        busyThread.interrupt();
        busyThread.join();
        busy.destroy();
        System.out.println("线程结束后再 destroy() -> " + busy.isDestroyed());

        section("destroy-twice");
        ThreadGroup twice = new ThreadGroup("destroy-twice");
        twice.destroy();
        try {
            twice.destroy();
        } catch (IllegalThreadStateException e) {
            System.out.println("重复 destroy() 抛 -> " + e.getClass().getName());
        }

        section("allowThreadSuspension-basic");
        ThreadGroup suspension = new ThreadGroup("suspension-flag");
        System.out.println("allowThreadSuspension(true) -> " + suspension.allowThreadSuspension(true));
        System.out.println("allowThreadSuspension(false) -> " + suspension.allowThreadSuspension(false));
    }
}
