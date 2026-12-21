---
title: getThreadGroup()
compat: java.lang.Thread#getThreadGroup
---

# getThreadGroup()

```java
public final ThreadGroup getThreadGroup()
```

## 描述

返回该线程所属的线程组。线程尚未启动时也能读到它创建时归属的线程组。`new Thread(...)` 创建出来的线程默认归属于创建者所在的线程组，因此通常与 `Thread.currentThread().getThreadGroup()` 是同一个对象。线程已经结束（死亡）后返回 `null`；此时不要再对返回值调用 `getName()` 等方法，否则会抛 `NullPointerException`。

## 返回值

该线程所属的 `ThreadGroup` 对象；线程已经结束（死亡）后返回 `null`。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#getThreadGroup-basic -->
```java
Thread groupDemo = new Thread(() -> {}, "group-demo");
ThreadGroup current = Thread.currentThread().getThreadGroup();
System.out.println("新建线程属于当前线程的线程组 -> " + (groupDemo.getThreadGroup() == current));
// => 新建线程属于当前线程的线程组 -> true
System.out.println("线程组名 -> " + groupDemo.getThreadGroup().getName());
// => 线程组名 -> main
groupDemo.start();
groupDemo.join();
System.out.println("线程结束后 getThreadGroup() -> " + groupDemo.getThreadGroup());
// => 线程结束后 getThreadGroup() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getThreadGroup}}

## 参见

- {{Jref java.lang.Thread#isAlive}}：判断线程是否还在运行
- {{Jref java.lang.Thread#getName}}：读取线程名称
- {{Jref java.lang.Thread#getUncaughtExceptionHandler}}：未显式设置处理器时同样以线程组兜底
- [`Thread`](../index.md)：这个类型的全部成员
