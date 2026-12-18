---
title: MIN_PRIORITY
compat: java.lang.Thread#MIN_PRIORITY
---

# MIN_PRIORITY

```java
public static final int MIN_PRIORITY
```

## 描述

`Thread` 的 **`MIN_PRIORITY`** 常量表示线程能够拥有的最低优先级，值为 `1`。

## 字段值

类型 `int`，`static final`，值恒为 `1`。线程优先级的合法范围是 `MIN_PRIORITY`（`1`）到 `MAX_PRIORITY`（`10`），`setPriority` 收到比它更小的值会抛出 `IllegalArgumentException`。

优先级只是给调度器的建议：把线程设成最低优先级并不会让它「停住」，只是通常让别的更高优先级线程先运行，具体行为依赖平台。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Basics.java#MIN_PRIORITY-basic -->
```java
System.out.println("Thread.MIN_PRIORITY -> " + Thread.MIN_PRIORITY);
// => Thread.MIN_PRIORITY -> 1
Thread low = new Thread(() -> {}, "low-priority");
low.setPriority(Thread.MIN_PRIORITY);
System.out.println("setPriority(MIN_PRIORITY) 后 getPriority() -> " + low.getPriority());
// => setPriority(MIN_PRIORITY) 后 getPriority() -> 1
System.out.println("MIN_PRIORITY 是合法范围下限 -> " + (Thread.MIN_PRIORITY == 1));
// => MIN_PRIORITY 是合法范围下限 -> true
try {
    low.setPriority(Thread.MIN_PRIORITY - 1);
} catch (IllegalArgumentException ex) {
    System.out.println("setPriority(0) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => setPriority(0) -> java.lang.IllegalArgumentException: null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#MIN_PRIORITY}}

## 参见

- {{Jref java.lang.Thread#MAX_PRIORITY}} —— 最高优先级 `10`
- {{Jref java.lang.Thread#NORM_PRIORITY}} —— 默认优先级 `5`
- {{Jref java.lang.Thread#setPriority}} —— 设置优先级，超出范围会被拒绝
- {{Jref java.lang.Thread#getPriority}} —— 读取线程当前的优先级
- [`Thread`](../index.md) —— 这个类型的全部成员
