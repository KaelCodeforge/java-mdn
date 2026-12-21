---
title: maxMemory()
compat: java.lang.Runtime#maxMemory
---

# maxMemory()

```java
public long maxMemory()
```

## 描述

`Runtime` 的 **`maxMemory()`** 返回 Java 虚拟机将尝试使用的最大内存量，单位是字节。

如果没有固有限制，则返回 `Long.MAX_VALUE`。这个上限通常由启动参数（如最大堆大小）决定，用来判断还能给堆分配多少余量：当前已申请的总量见 {{Jref java.lang.Runtime#totalMemory}}，当前空闲量见 {{Jref java.lang.Runtime#freeMemory}}。

## 返回值

返回 `long`，表示虚拟机将尝试使用的最大内存量，单位字节；没有限制时返回 `Long.MAX_VALUE`。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#maxMemory-basic -->
```java
Runtime maxRuntime = Runtime.getRuntime();
long max = maxRuntime.maxMemory();
System.out.println("maxMemory() > 0 -> " + (max > 0));
// => maxMemory() > 0 -> true
System.out.println("maxMemory() >= totalMemory() -> " + (max >= maxRuntime.totalMemory()));
// => maxMemory() >= totalMemory() -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#maxMemory}}

## 参见

- {{Jref java.lang.Runtime#totalMemory}}：当前已申请的总内存
- {{Jref java.lang.Runtime#freeMemory}}：当前空闲内存
- [`Runtime`](../index.md)：这个类型的全部成员
