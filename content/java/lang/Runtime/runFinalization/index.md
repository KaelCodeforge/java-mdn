---
title: runFinalization()
compat: java.lang.Runtime#runFinalization
---

# runFinalization()

```java
public void runFinalization()
```

## 描述

`Runtime` 的 **`runFinalization()`** 运行任何等待终结的对象的终结方法（`finalize`）。

调用本方法**建议** Java 虚拟机投入精力去运行那些已经被判定为可丢弃、但 `finalize` 方法尚未运行的对象。当方法返回时，虚拟机已经尽力完成所有未决的终结。即使不显式调用，虚拟机也会在需要时由单独的线程自动执行终结过程。

`System.runFinalization()` 是调用本方法的常规便捷方式。`finalize` 机制已被废弃，新代码不应依赖它来释放资源，应使用 `try-with-resources` 或显式关闭。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#runFinalization-basic -->
```java
Runtime finRuntime = Runtime.getRuntime();
finRuntime.runFinalization();
System.out.println("runFinalization() 调用完成");
// => runFinalization() 调用完成
System.out.println("调用后 freeMemory() 非负 -> " + (finRuntime.freeMemory() >= 0));
// => 调用后 freeMemory() 非负 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#runFinalization}}

## 参见

- {{Jref java.lang.Runtime#gc}}：建议运行垃圾回收器
- {{Jref java.lang.Runtime#runFinalizersOnExit}}：已废弃，调用总是抛出 `UnsupportedOperationException`
- [`Runtime`](../index.md)：这个类型的全部成员
