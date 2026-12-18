---
title: ProcessHandle
compat: java.lang.ProcessHandle
---

# ProcessHandle

**`ProcessHandle`** 标识并提供对本机进程的控制：可以检查进程是否存活、列出它的子进程、读取进程信息，或者请求销毁它。

```java
public interface ProcessHandle extends java.lang.Comparable<java.lang.ProcessHandle>
```

## 描述

`ProcessHandle` 标识并控制本机进程。每个单独的进程都可以被监视是否存活、列出其子进程、获取关于它的信息，或者销毁它。与之相比，`Process` 实例由当前进程启动，并且额外提供对进程输入、输出和错误流的访问。

本机进程 ID 是操作系统分配给进程的标识号。进程 ID 取值范围取决于操作系统，例如嵌入式系统可能使用 16 位值。进程的状态信息从本机系统读取，可能异步变化：进程可能被创建，也可能自行终止。进程终止到该进程 ID 被新进程复用之间的时间不可预测。检查进程状态再对其采取行动之间可能存在竞态条件；使用 `ProcessHandle` 时应避免对底层进程的存活状态或身份做出假设。

每个 `ProcessHandle` 标识并允许控制本机系统中的一个进程。`ProcessHandle` 由工厂方法 {{Jref java.lang.ProcessHandle#current}}、{{Jref java.lang.ProcessHandle#of}}、{{Jref java.lang.ProcessHandle#children}}、{{Jref java.lang.ProcessHandle#descendants}}、{{Jref java.lang.ProcessHandle#parent}} 和 {{Jref java.lang.ProcessHandle#allProcesses}} 返回。由 `ProcessBuilder` 创建的 `Process` 也可以查询到一个描述该进程的 `ProcessHandle`。`ProcessHandle` 引用不应随意分发。

从 {{Jref java.lang.ProcessHandle#onExit}} 获得的 `CompletableFuture` 可用于等待进程终止，并在终止时触发依赖动作。

控制进程的能力可能受到本机系统限制；`ProcessHandle` 提供的对本机进程的访问或控制，不会超过本机应用被允许的范围。

实现规范：如果无法支持 `ProcessHandle`，那么各工厂方法必须一致地抛出 `UnsupportedOperationException`。如果操作系统不允许查询或杀死某个进程，相关方法会抛出 `UnsupportedOperationException`。

静态工厂方法返回的实例是值对象、不可变且线程安全的。程序员应把按 {{Jref java.lang.ProcessHandle#equals}} 判断相等的实例视为可互换，不要把它们用于同步，否则可能出现不可预测的行为。比较 `ProcessHandle` 请使用 {{Jref java.lang.ProcessHandle#equals}} 或 {{Jref java.lang.ProcessHandle#compareTo}}。

典型操作对应关系：

| 想做什么 | 成员 |
|---|---|
| 取当前进程 | {{Jref java.lang.ProcessHandle#current}} |
| 按 pid 找进程 | {{Jref java.lang.ProcessHandle#of}} |
| 枚举可见进程 | {{Jref java.lang.ProcessHandle#allProcesses}} |
| 列出子进程或后代 | {{Jref java.lang.ProcessHandle#children}} / {{Jref java.lang.ProcessHandle#descendants}} |
| 读取进程信息 | {{Jref java.lang.ProcessHandle#info}} / [`Info`](Info-nested/) |
| 请求终止进程 | {{Jref java.lang.ProcessHandle#destroy}} / {{Jref java.lang.ProcessHandle#destroyForcibly}} |
| 等待进程退出 | {{Jref java.lang.ProcessHandle#onExit}} |

## 示例

**当前进程、按 pid 查找与信息快照**

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#of -->
```java
long currentPid = ProcessHandle.current().pid();
Optional<ProcessHandle> foundByPid = ProcessHandle.of(currentPid);
System.out.println("of(当前 pid) 非空 -> " + foundByPid.isPresent());
// => of(当前 pid) 非空 -> true
System.out.println("of 返回的句柄 pid 一致 -> " + (foundByPid.get().pid() == currentPid));
// => of 返回的句柄 pid 一致 -> true
System.out.println("of(Long.MAX_VALUE) 为空 -> " + !ProcessHandle.of(Long.MAX_VALUE).isPresent());
// => of(Long.MAX_VALUE) 为空 -> true
```
<!-- /doctest -->

**请求终止子进程并等待退出**

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#destroy -->
```java
Process destroyProcess = new ProcessBuilder("/bin/sleep", "30").start();
ProcessHandle destroyHandle = destroyProcess.toHandle();
System.out.println("destroy() 返回 -> " + destroyHandle.destroy());
// => destroy() 返回 -> true
System.out.println("子进程在超时内退出 -> " + destroyProcess.waitFor(5, TimeUnit.SECONDS));
// => 子进程在超时内退出 -> true
System.out.println("退出后 isAlive() -> " + destroyHandle.isAlive());
// => 退出后 isAlive() -> false
try {
    ProcessHandle.current().destroy();
} catch (IllegalStateException ex) {
    System.out.println("对当前进程 destroy -> " + ex.getClass().getSimpleName());
// => 对当前进程 destroy -> IllegalStateException
}
```
<!-- /doctest -->

{{Members java.lang.ProcessHandle}}

## 版本兼容性

{{Compat java.lang.ProcessHandle}}

{{MemberCompat java.lang.ProcessHandle}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Process`](../Process/index.md) —— 由当前进程启动的进程对象，额外提供输入输出流
- [`ProcessHandle.Info`](Info-nested/) —— 进程信息快照
- [`Runtime`](../Runtime/index.md) —— 运行时的进程与环境信息
