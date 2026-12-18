---
title: setPriority()
compat: java.lang.Thread#setPriority
---

# setPriority()

```java
public final void setPriority(int newPriority)
```

## 描述

更改该线程的优先级。方法会先无参调用 `checkAccess`，这可能抛出 `SecurityException`；否则把该线程的优先级设为传入的 `newPriority` 与该线程所属线程组允许的最大优先级两者中较小的那个。

## 参数

<dl class="api-list">
<dt><code>newPriority</code></dt>
<dd>要设置给该线程的优先级，合法范围是 <code>MIN_PRIORITY</code>（1）到 <code>MAX_PRIORITY</code>（10）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `newPriority` 不在 `MIN_PRIORITY` 到 `MAX_PRIORITY` 范围内 | `IllegalArgumentException` |
| 当前线程无权修改该线程 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#setPriority-basic -->
```java
Thread priorityDemo = new Thread(() -> {}, "priority-demo");
System.out.println("默认优先级 -> " + priorityDemo.getPriority());
// => 默认优先级 -> 5
priorityDemo.setPriority(Thread.MIN_PRIORITY);
System.out.println("MIN_PRIORITY -> " + priorityDemo.getPriority());
// => MIN_PRIORITY -> 1
priorityDemo.setPriority(Thread.MAX_PRIORITY);
System.out.println("MAX_PRIORITY -> " + priorityDemo.getPriority());
// => MAX_PRIORITY -> 10
try {
    priorityDemo.setPriority(11);
} catch (IllegalArgumentException ex) {
    System.out.println("setPriority(11) -> " + ex.getClass().getName());
// => setPriority(11) -> java.lang.IllegalArgumentException
}
try {
    priorityDemo.setPriority(0);
} catch (IllegalArgumentException ex) {
    System.out.println("setPriority(0) -> " + ex.getClass().getName());
// => setPriority(0) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#setPriority}}

## 参见

- {{Jref java.lang.Thread#getPriority}}：读取线程优先级
- {{Jref java.lang.Thread#MIN_PRIORITY}}：最低优先级常量
- {{Jref java.lang.Thread#MAX_PRIORITY}}：最高优先级常量
- [`Thread`](../index.md)：这个类型的全部成员
