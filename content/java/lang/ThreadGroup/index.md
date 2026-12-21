---
title: ThreadGroup
compat: java.lang.ThreadGroup
---

# ThreadGroup

**`ThreadGroup`** 表示一组线程，同时也可以包含其他线程组；所有线程组组成一棵树，除最顶层的系统线程组外，每个线程组都有一个父组。

## 描述

`ThreadGroup` 里的「成员」有两类：直接属于本组的线程，以及挂在下面的子线程组。新组通过构造器挂到父组下：`new ThreadGroup(name)` 挂到当前运行线程所在的组，`new ThreadGroup(parent, name)` 挂到指定的父组。组内可以继续建组，于是形成任意深度的树：{{Jref java.lang.ThreadGroup#getParent}} 取直接父组，{{Jref java.lang.ThreadGroup#parentOf}} 判断祖先与后代关系。新组会继承父组的最大优先级与守护状态。

```java
public class ThreadGroup implements Thread.UncaughtExceptionHandler
```

一个线程可以访问自己所在线程组的信息，但不能访问其父线程组或其他任何线程组的信息。这个访问控制由安全管理器的 `checkAccess` 承担：启用安全管理器时，{{Jref java.lang.ThreadGroup#checkAccess}} 以及会调用它的方法（如构造子组、`getParent`、`setDaemon`、`destroy`、`interrupt`、`enumerate`）都可能抛 `SecurityException`；未安装安全管理器时这些检查直接放行。

### 线程组的作用

线程组主要围绕「整组操作」和「调试监控」来使用：

- **成员与状态**：{{Jref java.lang.ThreadGroup#getName}}、{{Jref java.lang.ThreadGroup#getParent}}、{{Jref java.lang.ThreadGroup#getMaxPriority}}、{{Jref java.lang.ThreadGroup#isDaemon}}、{{Jref java.lang.ThreadGroup#isDestroyed}} 读取组的状态；{{Jref java.lang.ThreadGroup#setMaxPriority}} 调整最大优先级（不能超过父组上限，并递归作用到子组），{{Jref java.lang.ThreadGroup#setDaemon}} 修改守护状态。
- **枚举与统计**：{{Jref java.lang.ThreadGroup#activeCount}}、{{Jref java.lang.ThreadGroup#activeGroupCount}} 给出活动线程或子组的估计数量，{{Jref java.lang.ThreadGroup#enumerate}} 把它们复制到数组，{{Jref java.lang.ThreadGroup#list}} 把整棵树打印到标准输出。这些方法都有固有竞态，只适合调试与监控。
- **批量中断**：{{Jref java.lang.ThreadGroup#interrupt}} 递归中断组内所有线程，是停止整组工作线程的协作式入口。
- **未捕获异常**：本类实现了 `Thread.UncaughtExceptionHandler`，线程因未捕获异常终止时会调用组的 {{Jref java.lang.ThreadGroup#uncaughtException}}。默认行为是沿父组向上转发，最终使用全局默认处理器或打印堆栈；继承 `ThreadGroup` 重写这个方法即可统一接管整组的未捕获异常。
- **生命周期**：{{Jref java.lang.ThreadGroup#destroy}} 销毁空组及其所有子组；守护线程组在最后一个线程停止、最后一个子组销毁后会自动销毁。

### 使用注意

`stop()`、`suspend()`、`resume()` 和 `allowThreadSuspension()` 已废弃，不应在新代码中使用：`stop` 会异步抛出 `ThreadDeath`，可能把对象留在不一致的状态；`suspend` 容易导致死锁。要停止或暂停一组线程，用 `interrupt()` 配合线程自己的退出逻辑，或改用 `wait`/`notify`、`LockSupport` 等协作式机制。

如果只是管理一批任务，通常优先考虑线程池或 `ExecutorService`；如果只想给单个线程配置未捕获异常处理，在线程对象上设置 `UncaughtExceptionHandler` 更精确。线程组适合把若干线程组织成树、按组批量中断或统一捕获异常的场景。

## 示例

创建一个三层线程组树，查看名称、父组和祖先关系：

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#class-tree -->
```java
ThreadGroup root = new ThreadGroup("demo-root");
ThreadGroup child = new ThreadGroup(root, "demo-child");
ThreadGroup grandchild = new ThreadGroup(child, "demo-grandchild");
System.out.println("root.getName() -> " + root.getName());
// => root.getName() -> demo-root
System.out.println("child.getParent() == root -> " + (child.getParent() == root));
// => child.getParent() == root -> true
System.out.println("root.parentOf(grandchild) -> " + root.parentOf(grandchild));
// => root.parentOf(grandchild) -> true
System.out.println("grandchild.parentOf(root) -> " + grandchild.parentOf(root));
// => grandchild.parentOf(root) -> false
```
<!-- /doctest -->

{{Members java.lang.ThreadGroup}}

## 版本兼容性

{{Compat java.lang.ThreadGroup}}

{{MemberCompat java.lang.ThreadGroup}}

## 参见

- {{Jref java.lang.ThreadGroup#interrupt}}：批量中断组内所有线程
- {{Jref java.lang.ThreadGroup#enumerate}}：枚举组内的线程与子组
- {{Jref java.lang.ThreadGroup#uncaughtException}}：线程组级别的未捕获异常处理
- [`Thread`](../Thread/index.md)：线程的创建、优先级与中断
- [`java.lang`](../index.md)：本包全部类型
