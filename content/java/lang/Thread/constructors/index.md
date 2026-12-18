---
title: Thread(...)
compat: java.lang.Thread#constructors
---

# Thread(...)

`Thread` 的构造器分配并初始化一个新的 `Thread` 对象。构造完成时线程**尚未启动**，必须调用 `start()` 才会开始执行 `run()` 里的代码。各个重载的区别只在于可选的线程组、`Runnable` 目标任务、名称以及栈大小。

```java
public Thread()
public Thread(Runnable target)
public Thread(Runnable target, String name)
public Thread(String name)
public Thread(ThreadGroup group, Runnable target)
public Thread(ThreadGroup group, Runnable target, String name)
public Thread(ThreadGroup group, Runnable target, String name, long stackSize)
public Thread(ThreadGroup group, String name)
```

## 参数

<dl class="api-list">
<dt><code>group</code></dt>
<dd>新线程所属的线程组。为 <code>null</code> 时：如果安装了安全管理器，线程组由 <code>SecurityManager.getThreadGroup()</code> 决定；如果没有安全管理器，或它返回 <code>null</code>，则使用当前线程所在的线程组。</dd>
<dt><code>target</code></dt>
<dd>线程启动时调用其 <code>run()</code> 方法的对象。为 <code>null</code> 时，新线程运行自己的 <code>run()</code> 方法；对不覆写 <code>run()</code> 的 <code>Thread</code> 子类来说，默认的 <code>run()</code> 什么也不做。</dd>
<dt><code>name</code></dt>
<dd>新线程的名称。未指定时自动生成，形式为 <code>"Thread-" + n</code>，其中 <code>n</code> 是整数；<code>name</code> 为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>stackSize</code></dt>
<dd>新线程期望的栈大小（约为虚拟机为该线程栈分配的地址空间字节数）；传 <code>0</code> 表示忽略该参数，行为与 <code>Thread(ThreadGroup, Runnable, String)</code> 完全相同。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `name` 参数为 `null` | `NullPointerException` |
| 当前线程不能在指定的线程组中创建线程 | `SecurityException` |
| 通过覆写了 `getContextClassLoader` / `setContextClassLoader` 的子类构造器间接调用，且当前线程无权覆盖上下文类加载器 | `SecurityException` |

## 说明

各重载的等价关系：

| 重载 | 等价于 |
|---|---|
| `Thread()` | `Thread(null, null, gname)`，自动命名 |
| `Thread(Runnable target)` | `Thread(null, target, gname)`，自动命名 |
| `Thread(Runnable target, String name)` | `Thread(null, target, name)` |
| `Thread(String name)` | `Thread(null, null, name)` |
| `Thread(ThreadGroup group, Runnable target)` | `Thread(group, target, gname)`，自动命名 |
| `Thread(ThreadGroup group, String name)` | `Thread(group, null, name)` |
| `Thread(ThreadGroup group, Runnable target, String name)` | 完整版本，见下 |
| `Thread(ThreadGroup group, Runnable target, String name, long stackSize)` | 同上，额外指定栈大小 |

完整的 `Thread(ThreadGroup, Runnable, String)` 构造器还有这些约定：

- 新线程的优先级初始化为**创建它的线程**（即当前正在运行的线程）的优先级，之后可以用 `setPriority` 修改。
- 新线程初始是否为守护线程，取决于创建它的线程当前是否为守护线程；之后可以用 `setDaemon` 修改。
- 若安装了安全管理器，会以该线程组为参数调用其 `checkAccess(ThreadGroup)`。

带 `stackSize` 的重载对栈大小的控制高度依赖平台：虚拟机只把它当作建议，可能采用平台特定的最小值或最大值、向上或向下取整，甚至完全忽略；有的平台上调大它可以让线程在抛出 `StackOverflowError` 之前达到更大的递归深度，调小它可以让更多线程同时存在而不抛出 `OutOfMemoryError`。由于不同 JRE 实现需要的线程栈大小不同，使用这个构造器需要谨慎调参。

## 示例

**各个构造器重载与继承规则**

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#constructors-basic -->
```java
java.util.List<String> ranIn = new java.util.ArrayList<>();
Runnable task = () -> ranIn.add(Thread.currentThread().getName());
ThreadGroup group = Thread.currentThread().getThreadGroup();
Thread t0 = new Thread();
System.out.println("new Thread() 自动命名以 Thread- 开头 -> " + t0.getName().startsWith("Thread-"));
// => new Thread() 自动命名以 Thread- 开头 -> true
Thread t1 = new Thread(task, "worker-1");
System.out.println("new Thread(Runnable, String) -> " + t1.getName());
// => new Thread(Runnable, String) -> worker-1
Thread t2 = new Thread(task);
System.out.println("new Thread(Runnable) 自动命名以 Thread- 开头 -> " + t2.getName().startsWith("Thread-"));
// => new Thread(Runnable) 自动命名以 Thread- 开头 -> true
Thread t3 = new Thread("named");
System.out.println("new Thread(String) -> " + t3.getName());
// => new Thread(String) -> named
Thread t4 = new Thread(group, task);
System.out.println("new Thread(ThreadGroup, Runnable) 自动命名以 Thread- 开头 -> " + t4.getName().startsWith("Thread-"));
// => new Thread(ThreadGroup, Runnable) 自动命名以 Thread- 开头 -> true
Thread t5 = new Thread(group, task, "group-worker");
System.out.println("new Thread(ThreadGroup, Runnable, String) -> " + t5.getName() + "，属于传入的组 -> " + (t5.getThreadGroup() == group));
// => new Thread(ThreadGroup, Runnable, String) -> group-worker，属于传入的组 -> true
Thread t6 = new Thread(group, task, "sized-worker", 0L);
System.out.println("new Thread(ThreadGroup, Runnable, String, long) stackSize=0 -> " + t6.getName());
// => new Thread(ThreadGroup, Runnable, String, long) stackSize=0 -> sized-worker
Thread t7 = new Thread(group, "group-named");
System.out.println("new Thread(ThreadGroup, String) -> " + t7.getName());
// => new Thread(ThreadGroup, String) -> group-named
t1.start();
t1.join();
t5.start();
t5.join();
System.out.println("带 target 的线程实际运行在 -> " + ranIn);
// => 带 target 的线程实际运行在 -> [worker-1, group-worker]
System.out.println("t1 运行结束后 isAlive() -> " + t1.isAlive());
// => t1 运行结束后 isAlive() -> false
```
<!-- /doctest -->

**名称为 null 抛 NullPointerException**

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#constructors-null-name -->
```java
try {
    new Thread((String) null);
} catch (NullPointerException ex) {
    System.out.println("new Thread((String) null) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => new Thread((String) null) -> java.lang.NullPointerException: name cannot be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#Thread, java.lang.Thread#Thread-Runnable, java.lang.Thread#Thread-Runnable-String, java.lang.Thread#Thread-String, java.lang.Thread#Thread-ThreadGroup-Runnable, java.lang.Thread#Thread-ThreadGroup-Runnable-String, java.lang.Thread#Thread-ThreadGroup-Runnable-String-long, java.lang.Thread#Thread-ThreadGroup-String}}

## 参见

- {{Jref java.lang.Thread#start}} —— 构造好的线程要调用 `start()` 才会运行
- {{Jref java.lang.Thread#run}} —— 线程执行的任务入口
- {{Jref java.lang.Thread#getName}} —— 读取构造时设置的线程名称
- {{Jref java.lang.Thread#getPriority}} —— 查看继承自创建者的优先级
- [`Thread`](../index.md) —— 这个类型的全部成员
