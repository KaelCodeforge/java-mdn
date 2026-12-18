---
title: checkAccess()
compat: java.lang.SecurityManager#checkAccess
---

# checkAccess()

```java
public void checkAccess(Thread thread)
public void checkAccess(ThreadGroup group)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkAccess`** 检查调用线程能否修改指定的线程或线程组；不允许时抛出 `SecurityException`。两个重载分别对应 `Thread` 和 `ThreadGroup`：

- `checkAccess(Thread thread)`：由 `Thread` 的 `stop`、`suspend`、`resume`、`setPriority`、`setName`、`setDaemon` 调用。
- `checkAccess(ThreadGroup group)`：在创建子线程/子线程组时，以及由 `ThreadGroup` 的 `setDaemon`、`setMaxPriority`、`stop`、`suspend`、`resume`、`destroy` 调用。

## 参数

<dl class="api-list">
<dt><code>thread</code></dt>
<dd>要检查的线程；不能为 <code>null</code>。</dd>
<dt><code>group</code></dt>
<dd>要检查的线程组；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有修改目标线程或线程组的权限 | `SecurityException` |
| 线程或线程组参数为 `null` | `NullPointerException` |

默认实现只保护**系统线程**和**系统线程组**：目标线程属于父组为 `null` 的根线程组时，线程重载调用 `checkPermission` 传入 `RuntimePermission("modifyThread")`；目标线程组本身就是系统线程组时，线程组重载调用 `checkPermission` 传入 `RuntimePermission("modifyThreadGroup")`；其他普通线程或线程组直接静默返回。想要更严格的策略需要覆写，而且**不能跳过** `super.checkAccess`（或等价检查）：否则连持有 `modifyThread` / `modifyThreadGroup` 权限的受信任代码（如平台自身）也会被拦。建议在覆写方法的第一条语句调用 `super.checkAccess`。

## 示例

普通线程静默放行，系统线程组里的线程要求 `modifyThread`：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkAccess-thread -->
```java
SecurityManager threadSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => 普通线程（非系统线程组）检查通过，未请求权限
    }
};
threadSm.checkAccess(Thread.currentThread());
System.out.println("普通线程（非系统线程组）检查通过，未请求权限");
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "modifyThread")
ThreadGroup threadRoot = Thread.currentThread().getThreadGroup();
while (threadRoot.getParent() != null) {
    threadRoot = threadRoot.getParent();
}
Thread systemThread = new Thread(threadRoot, "probe");
threadSm.checkAccess(systemThread);
try {
    threadSm.checkAccess((Thread) null);
} catch (NullPointerException ex) {
    System.out.println("thread 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => thread 为 null -> java.lang.NullPointerException - thread can't be null
}
```
<!-- /doctest -->

普通线程组静默放行，系统线程组要求 `modifyThreadGroup`：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkAccess-threadgroup -->
```java
SecurityManager groupSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => 普通线程组（非系统线程组）检查通过，未请求权限
    }
};
ThreadGroup childGroup = new ThreadGroup("child");
groupSm.checkAccess(childGroup);
System.out.println("普通线程组（非系统线程组）检查通过，未请求权限");
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "modifyThreadGroup")
ThreadGroup rootGroup = Thread.currentThread().getThreadGroup();
while (rootGroup.getParent() != null) {
    rootGroup = rootGroup.getParent();
}
groupSm.checkAccess(rootGroup);
try {
    groupSm.checkAccess((ThreadGroup) null);
} catch (NullPointerException ex) {
    System.out.println("group 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => group 为 null -> java.lang.NullPointerException - thread group can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkAccess-Thread, java.lang.SecurityManager#checkAccess-ThreadGroup}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#getThreadGroup}}：获取新线程默认归属的线程组
- {{Jref java.lang.Thread#setName}}：会触发 `checkAccess(Thread)` 的线程方法之一
- {{Jref java.lang.ThreadGroup#setMaxPriority}}：会触发 `checkAccess(ThreadGroup)` 的方法之一
- [`SecurityManager`](../index.md)：这个类型的全部成员
