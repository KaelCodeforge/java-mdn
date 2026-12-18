---
title: MAX_PRIORITY
compat: java.lang.Thread#MAX_PRIORITY
---

# MAX_PRIORITY

```java
public static final int MAX_PRIORITY
```

## 描述

`Thread` 的 **`MAX_PRIORITY`** 常量表示线程能够拥有的最高优先级，值为 `10`。

## 字段值

类型 `int`，`static final`，值恒为 `10`。线程优先级的合法范围是 `MIN_PRIORITY`（`1`）到 `MAX_PRIORITY`（`10`），`setPriority` 收到超出这个范围的值会抛出 `IllegalArgumentException`。

优先级是给线程调度器的提示：优先级高的线程通常比优先级低的线程优先获得执行机会，但具体调度行为依赖平台，不能用来保证执行顺序或互斥。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#MAX_PRIORITY-basic -->
```java
System.out.println("Thread.MAX_PRIORITY -> " + Thread.MAX_PRIORITY);
// => Thread.MAX_PRIORITY -> 10
Thread high = new Thread(() -> {}, "high-priority");
high.setPriority(Thread.MAX_PRIORITY);
System.out.println("setPriority(MAX_PRIORITY) 后 getPriority() -> " + high.getPriority());
// => setPriority(MAX_PRIORITY) 后 getPriority() -> 10
System.out.println("MAX_PRIORITY 是合法范围上限 -> " + (Thread.MAX_PRIORITY == 10));
// => MAX_PRIORITY 是合法范围上限 -> true
try {
    high.setPriority(Thread.MAX_PRIORITY + 1);
} catch (IllegalArgumentException ex) {
    System.out.println("setPriority(11) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => setPriority(11) -> java.lang.IllegalArgumentException: null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#MAX_PRIORITY}}

## 参见

- {{Jref java.lang.Thread#MIN_PRIORITY}} —— 最低优先级 `1`
- {{Jref java.lang.Thread#NORM_PRIORITY}} —— 默认优先级 `5`
- {{Jref java.lang.Thread#setPriority}} —— 设置优先级，超出范围会被拒绝
- {{Jref java.lang.Thread#getPriority}} —— 读取线程当前的优先级
- [`Thread`](../index.md) —— 这个类型的全部成员
