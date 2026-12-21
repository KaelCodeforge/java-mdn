---
title: ThreadDeath
compat: java.lang.ThreadDeath
---

# ThreadDeath

**`ThreadDeath`** 在调用已废弃的 `Thread.stop()` 时，于被终止的那个线程中抛出。

```java
public class ThreadDeath extends Error
```

## 描述

javadoc 说明了它的来龙去脉和特殊地位：

**什么时候抛出。** 当调用（已废弃的）{{Jref java.lang.Thread#stop}} 方法时，`ThreadDeath` 的一个实例会在**被终止的线程**中抛出。调用 `stop` 的线程只是发起请求，异常实际出现在目标线程自己的执行流里。

**捕获的唯一合理目的。** 应用只有在必须对被**异步终止**的线程做清理时，才应该捕获 `ThreadDeath`。如果一个方法捕获了它，必须把它**重新抛出**，让线程真正终止。吞掉 `ThreadDeath` 会让本应结束的线程继续运行，破坏 `Thread.stop()` 的语义。

**未被捕获时由顶层处理器处理。** 如果 `ThreadDeath` 一直没有被捕获，顶层错误处理器（{{Jref java.lang.ThreadGroup#uncaughtException}}）不会打印任何消息，这与大多数 `Error` 不同。

**为什么继承 `Error` 而不是 `Exception`。** 官方 javadoc 专门解释：虽然 `ThreadDeath` 属于一种“正常现象”（normal occurrence），它仍被特意设计成 `Error` 的子类而不是 `Exception` 的子类，因为很多应用会用 `catch (Exception e)` 捕获所有 `Exception` 然后丢弃；如果 `ThreadDeath` 继承 `Exception`，就会被这些捕获逻辑悄悄吞掉，线程无法终止。

**不要在现代代码中主动使用。** `Thread.stop()` 早已废弃，因为它可能在对象状态不一致的时刻强行中断线程。停止线程应改为使用中断机制（协作式取消）。`ThreadDeath` 保留下来主要是为了兼容旧代码和让清理逻辑识别这种异步终止。

**构造对象。** `ThreadDeath` 没有显式声明构造器，由编译器生成公开的无参构造器，详见 [`ThreadDeath(...)`](ThreadDeath/)。

## 示例

**手工构造并按 `ThreadDeath` 捕获**

<!-- doctest java/lang/ThreadDeath/ThreadDeathBasics.java#manual-throw -->
```java
try {
    throw new ThreadDeath();
} catch (ThreadDeath e) {
    System.out.println("捕获类型 -> " + e.getClass().getName());
// => 捕获类型 -> java.lang.ThreadDeath
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
    System.out.println("是 Exception 子类 -> "
            + Exception.class.isAssignableFrom(ThreadDeath.class));
// => 是 Exception 子类 -> false
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
}
```
<!-- /doctest -->

**捕获后清理并重新抛出**

<!-- doctest java/lang/ThreadDeath/ThreadDeathBasics.java#cleanup-and-rethrow -->
```java
try {
    try {
        abort();
    } catch (ThreadDeath e) {
        System.out.println("内层捕获并清理资源");
// => 内层捕获并清理资源
        throw e;
    }
} catch (ThreadDeath e) {
    System.out.println("重新抛出后由外层接住 -> " + e.getClass().getSimpleName());
// => 重新抛出后由外层接住 -> ThreadDeath
}
```
<!-- /doctest -->

**继承关系：属于 `Error` 分支**

<!-- doctest java/lang/ThreadDeath/ThreadDeathBasics.java#hierarchy -->
```java
System.out.println("直接父类 -> " + ThreadDeath.class.getSuperclass().getName());
// => 直接父类 -> java.lang.Error
System.out.println("祖父类 -> " + ThreadDeath.class.getSuperclass().getSuperclass().getName());
// => 祖父类 -> java.lang.Throwable
System.out.println("不是 Exception 子类 -> "
        + !Exception.class.isAssignableFrom(ThreadDeath.class));
// => 不是 Exception 子类 -> true
```
<!-- /doctest -->

{{Members java.lang.ThreadDeath}}

## 版本兼容性

{{Compat java.lang.ThreadDeath}}

{{MemberCompat java.lang.ThreadDeath}}

## 参见

- [`ThreadDeath(...)`](ThreadDeath/) —— 唯一的无参构造器
- {{Jref java.lang.Thread#stop}} —— 触发该异常的已废弃方法
- {{Jref java.lang.ThreadGroup#uncaughtException}} —— 未捕获时的顶层错误处理器
- [`Error`](../Error/index.md) —— 直接父类
- [`java.lang`](../index.md) —— 本包全部类型
