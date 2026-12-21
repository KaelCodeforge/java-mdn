---
title: runFinalization()
compat: java.lang.System#runFinalization
---

# runFinalization()

```java
public static void runFinalization()
```

## 描述

`System` 的 **`runFinalization()`** 运行那些等待终结（finalization）的对象的 `finalize` 方法。调用这个方法只是**建议** Java 虚拟机投入精力，运行那些已经被发现丢弃、但 `finalize` 方法尚未执行过的对象的终结方法；方法返回时，虚拟机已经尽最大努力完成所有未决的终结，但不保证具体执行了多少。

`System.runFinalization()` 等价于 `Runtime.getRuntime().runFinalization()`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#runFinalization-basic -->
```java
System.runFinalization();
System.out.println("System.runFinalization() 正常返回 -> true");
// => System.runFinalization() 正常返回 -> true
System.out.println("调用后虚拟机仍可继续运行 -> " + (Runtime.getRuntime().totalMemory() > 0));
// => 调用后虚拟机仍可继续运行 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#runFinalization}}

## 参见

- {{Jref java.lang.Runtime#runFinalization}}：转发的目标方法
- {{Jref java.lang.System#gc}}：建议虚拟机执行垃圾回收
- {{Jref java.lang.System#runFinalizersOnExit}}：已废弃，调用总是抛出 `UnsupportedOperationException`
- [`System`](../index.md)：这个类型的全部成员
