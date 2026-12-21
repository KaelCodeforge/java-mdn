---
title: gc()
compat: java.lang.System#gc
---

# gc()

```java
public static void gc()
```

## 描述

`System` 的 **`gc()`** 运行垃圾回收器。调用 `gc` 只是**建议** Java 虚拟机投入精力回收不再使用的对象，以便它们占用的内存可以快速复用；方法返回时，虚拟机已经尽最大努力回收所有被丢弃的对象，但不保证一定回收了多少内存或何时真正回收。`System.gc()` 等价于 `Runtime.getRuntime().gc()`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#gc-basic -->
```java
byte[] garbage = new byte[64 * 1024];
garbage = null;
System.gc();
System.out.println("System.gc() 正常返回 -> true");
// => System.gc() 正常返回 -> true
System.out.println("调用后仍可分配新对象 -> " + (new byte[16] != null));
// => 调用后仍可分配新对象 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#gc}}

## 参见

- {{Jref java.lang.Runtime#gc}}：实际执行垃圾回收建议的方法
- {{Jref java.lang.System#runFinalization}}：尽力运行等待中的 finalizer
- [`System`](../index.md)：这个类型的全部成员
