---
title: allowThreadSuspension()
compat: java.lang.ThreadGroup#allowThreadSuspension
---

# allowThreadSuspension()

```java
public boolean allowThreadSuspension(boolean value)
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`allowThreadSuspension(boolean)` 供虚拟机在内存不足时控制是否允许隐式挂起线程。该方法**已废弃**：它的行为依赖同样已废弃的 {{Jref java.lang.ThreadGroup#suspend}}，而且从未被精确规范过，新代码不应使用。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>布尔开关：<code>true</code> 表示允许虚拟机挂起线程，<code>false</code> 表示不允许。</dd>
</dl>

## 返回值

`boolean`：规范约定成功时返回 `true`。实现会把开关值记录到本线程组，并在传入 `false` 时通知虚拟机恢复部分被挂起的线程，然后总是返回 `true`；不会返回 `false`。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#allowThreadSuspension-basic -->
```java
ThreadGroup suspension = new ThreadGroup("suspension-flag");
System.out.println("allowThreadSuspension(true) -> " + suspension.allowThreadSuspension(true));
// => allowThreadSuspension(true) -> true
System.out.println("allowThreadSuspension(false) -> " + suspension.allowThreadSuspension(false));
// => allowThreadSuspension(false) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#allowThreadSuspension}}

## 参见

- {{Jref java.lang.ThreadGroup#suspend}}：已废弃的挂起操作，本方法的语义依赖它
- {{Jref java.lang.ThreadGroup#resume}}：已废弃的恢复操作
- [`ThreadGroup`](../index.md)：这个类型的全部成员
