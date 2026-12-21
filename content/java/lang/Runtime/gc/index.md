---
title: gc()
compat: java.lang.Runtime#gc
---

# gc()

```java
public void gc()
```

## 描述

`Runtime` 的 **`gc()`** 建议 Java 虚拟机投入精力运行垃圾回收器，回收不再使用的对象。

`gc` 是 "garbage collector"（垃圾回收器）的缩写。调用本方法**只是建议**：当方法返回时，虚拟机已经尽力回收了所有被丢弃的对象。即使不显式调用，虚拟机也会在需要时由单独的线程自动完成回收。

`System.gc()` 是调用本方法的常规便捷方式。是否真正立即执行回收取决于具体虚拟机实现，应用逻辑不应依赖调用 `gc()` 后内存一定被释放。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#gc-basic -->
```java
Runtime gcRuntime = Runtime.getRuntime();
byte[] garbage = new byte[1024 * 1024];
garbage = null;
gcRuntime.gc();
System.out.println("调用 gc() 后 freeMemory() 非负 -> " + (gcRuntime.freeMemory() >= 0));
// => 调用 gc() 后 freeMemory() 非负 -> true
System.out.println("gc() 没有返回值，调用后正常继续执行");
// => gc() 没有返回值，调用后正常继续执行
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#gc}}

## 参见

- {{Jref java.lang.Runtime#freeMemory}}：查看当前空闲内存
- {{Jref java.lang.Runtime#runFinalization}}：建议运行待执行的 finalizer
- [`Runtime`](../index.md)：这个类型的全部成员
