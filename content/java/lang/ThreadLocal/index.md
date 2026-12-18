---
title: ThreadLocal
compat: java.lang.ThreadLocal
---

# ThreadLocal

**`ThreadLocal<T>`** 提供线程局部变量：每个访问它的线程都拥有自己独立的一份变量副本，互不干扰。它通常以 `private static` 字段的形式出现在类里，用来把某个状态（例如用户 ID、事务 ID）与当前线程关联起来。

## 描述

普通变量是所有线程共享的，而 `ThreadLocal` 变量与它们不同：每个线程通过 `get` 或 `set` 访问时，读写的都是属于自己的、独立初始化的那份副本。

一个典型例子是给每个线程生成唯一编号的 `ThreadId` 类：

```java
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadId {
    // 原子递增的计数器，保存下一个要分配的线程编号
    private static final AtomicInteger nextId = new AtomicInteger(0);

    // 保存每个线程编号的线程局部变量
    private static final ThreadLocal<Integer> threadId =
        new ThreadLocal<Integer>() {
            @Override protected Integer initialValue() {
                return nextId.getAndIncrement();
            }
        };

    // 返回当前线程的唯一编号，必要时才分配
    public static int get() {
        return threadId.get();
    }
}
```

线程第一次调用 `ThreadId.get()` 时才分配编号，之后的调用返回同一个值，因为 `initialValue` 在每个线程里最多被调用一次。

```java
public class ThreadLocal<T>
```

关于生命周期：只要线程还活着、并且 `ThreadLocal` 实例本身仍然可达，每个线程就会隐式持有对其副本的引用；线程结束后，它的所有线程局部副本都可以被垃圾回收（除非还有别的引用指向这些副本）。在线程池这类会长期复用线程的场景里，用完变量后主动调用 {{Jref java.lang.ThreadLocal#remove}} 是避免残留值和内存占用的好习惯。

常用成员：

| 想做的事 | 成员 |
|---|---|
| 创建线程局部变量 | [`ThreadLocal(...)`](ThreadLocal/index.md)、{{Jref java.lang.ThreadLocal#withInitial}} |
| 读取当前线程的值（必要时初始化） | {{Jref java.lang.ThreadLocal#get}} |
| 写入当前线程的值 | {{Jref java.lang.ThreadLocal#set}} |
| 移除当前线程的值 | {{Jref java.lang.ThreadLocal#remove}} |
| 自定义初始值 | {{Jref java.lang.ThreadLocal#initialValue}} |

## 示例

<!-- doctest java/lang/ThreadLocal/ThreadLocalBasics.java#class-basics -->
```java
ThreadLocal<String> user = ThreadLocal.withInitial(() -> "匿名");
user.set("主线程用户");
System.out.println("主线程读取: " + user.get());
// => 主线程读取: 主线程用户
runThread("worker", () -> System.out.println("子线程读取: " + user.get()));
// => 子线程读取: 匿名
System.out.println("主线程再读: " + user.get());
// => 主线程再读: 主线程用户
```
<!-- /doctest -->

主线程把变量设成 `主线程用户`；子线程没有设置过，`get` 时走 `withInitial` 的初始值得到 `匿名`；子线程结束后主线程再读，仍是自己的 `主线程用户`，两边互不影响。

{{Members java.lang.ThreadLocal}}

## 版本兼容性

{{Compat java.lang.ThreadLocal}}

{{MemberCompat java.lang.ThreadLocal}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`InheritableThreadLocal`](../InheritableThreadLocal/index.md) —— 子线程可以继承父线程值的 `ThreadLocal` 变体
- [`Thread`](../Thread/index.md) —— 线程局部变量依附于每个线程对象

