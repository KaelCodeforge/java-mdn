---
title: destroy()
compat: java.lang.Thread#destroy
---

# destroy()

```java
public void destroy()
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Thread` 的实例方法 **`destroy()`** 总是抛出 `NoSuchMethodError`。它最初被设计为不附带任何清理地销毁线程，但从未实现，现已标记为弃用。

原设计直接销毁目标线程而不做清理，如果目标线程持有某个临界系统资源的锁，被销毁后其他线程将永远无法访问该资源，再次尝试加锁就会死锁，典型表现是进程「卡死」，与 `suspend()` 的问题如出一辙，因此该方法从未真正实现。终止线程的推荐做法是让 `run()` 正常返回，或通过 `interrupt()` 协作式中断正在等待的线程。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 总是抛出 | `NoSuchMethodError` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#destroy-basic -->
```java
Thread thread = new Thread(() -> {}, "to-destroy");
try {
    thread.destroy();
} catch (NoSuchMethodError err) {
    System.out.println("destroy() -> " + err.getClass().getName() + ": " + err.getMessage());
// => destroy() -> java.lang.NoSuchMethodError: null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#destroy}}

## 参见

- {{Jref java.lang.Thread#interrupt}} —— 协作式地请求线程停止
- {{Jref java.lang.Thread#stop}} —— 同样已弃用且不安全的强制停止方法
- {{Jref java.lang.Thread#suspend}} —— 同样会引发死锁的挂起方法
- [`Thread`](../index.md) —— 这个类型的全部成员
