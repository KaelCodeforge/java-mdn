---
title: totalMemory()
compat: java.lang.Runtime#totalMemory
---

# totalMemory()

```java
public long totalMemory()
```

## 描述

`Runtime` 的 **`totalMemory()`** 返回 Java 虚拟机中内存的总量，单位是字节。

返回的是当前可供当前对象和将来对象使用的内存总量（即虚拟机已经申请到的内存）。该值会随时间变化，取决于宿主环境；而持有某个给定类型对象所需的内存量可能与具体实现相关。它通常不小于 {{Jref java.lang.Runtime#freeMemory}}，也不大于 {{Jref java.lang.Runtime#maxMemory}}。

## 返回值

返回 `long`，表示当前可用于当前对象和将来对象的内存总量，单位字节。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#totalMemory-basic -->
```java
Runtime totalRuntime = Runtime.getRuntime();
long total = totalRuntime.totalMemory();
System.out.println("totalMemory() > 0 -> " + (total > 0));
// => totalMemory() > 0 -> true
System.out.println("totalMemory() <= maxMemory() -> " + (total <= totalRuntime.maxMemory()));
// => totalMemory() <= maxMemory() -> true
System.out.println("已用内存（total - free）非负 -> " + (total - totalRuntime.freeMemory() >= 0));
// => 已用内存（total - free）非负 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#totalMemory}}

## 参见

- {{Jref java.lang.Runtime#freeMemory}}：当前空闲内存
- {{Jref java.lang.Runtime#maxMemory}}：虚拟机最多可用的内存
- [`Runtime`](../index.md)：这个类型的全部成员
