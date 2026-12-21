---
title: freeMemory()
compat: java.lang.Runtime#freeMemory
---

# freeMemory()

```java
public long freeMemory()
```

## 描述

`Runtime` 的 **`freeMemory()`** 返回 Java 虚拟机当前空闲内存量的近似值，单位是字节。

返回的是「当前可供将来分配对象使用的内存」的估计值。调用 {{Jref java.lang.Runtime#gc}} 建议虚拟机回收垃圾后，`freeMemory()` 的返回值可能增大。已用内存可以粗略地用 {{Jref java.lang.Runtime#totalMemory}} 减去本方法的返回值来估算。

## 返回值

返回 `long`，表示当前可用内存量的近似值，单位字节。由于垃圾回收是异步的，这个数字随时会变，只适合做趋势或粗略判断。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#freeMemory-basic -->
```java
Runtime memRuntime = Runtime.getRuntime();
long freeBefore = memRuntime.freeMemory();
System.out.println("freeMemory() 非负 -> " + (freeBefore >= 0));
// => freeMemory() 非负 -> true
System.out.println("freeMemory() <= totalMemory() -> " + (freeBefore <= memRuntime.totalMemory()));
// => freeMemory() <= totalMemory() -> true
memRuntime.gc();
long freeAfter = memRuntime.freeMemory();
System.out.println("gc 后 freeMemory() 仍非负 -> " + (freeAfter >= 0));
// => gc 后 freeMemory() 仍非负 -> true
System.out.println("gc 后 freeMemory() <= totalMemory() -> " + (freeAfter <= memRuntime.totalMemory()));
// => gc 后 freeMemory() <= totalMemory() -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#freeMemory}}

## 参见

- {{Jref java.lang.Runtime#totalMemory}}：当前已申请的总内存
- {{Jref java.lang.Runtime#maxMemory}}：虚拟机最多可用的内存
- {{Jref java.lang.Runtime#gc}}：建议执行垃圾回收
