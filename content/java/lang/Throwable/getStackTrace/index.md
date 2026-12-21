---
title: getStackTrace()
compat: java.lang.Throwable#getStackTrace
---

# getStackTrace()

```java
public StackTraceElement[] getStackTrace()
```

## 描述

`Throwable` 的 **`getStackTrace`** 方法以编程方式提供 {{Jref java.lang.Throwable#printStackTrace}} 打印的栈回溯信息：返回一个栈帧元素数组，每个元素代表一个栈帧。

数组的第 0 个元素（假设数组非空）是栈顶，即调用序列里最后一个方法调用，通常是创建并抛出这个异常的位置；最后一个元素是栈底，即调用序列里最早的方法调用。某些虚拟机在特定情况下可能省略一个或多个栈帧；极端情况下，完全拿不到栈信息的虚拟机可以返回长度为 0 的数组。一般来说，这个方法返回的数组包含 `printStackTrace` 会打印的每个栈帧。

## 返回值

返回 `StackTraceElement[]`，表示属于这个异常的栈回溯。修改返回的数组不会影响之后的调用（每次返回新建的副本）。在构造时被设为栈不可写的异常（受保护构造器的 `writableStackTrace = false`）上，返回长度为 0 的数组。

## 示例

**读取栈顶帧**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getStackTrace-basic -->
```java
Throwable traced = new Throwable("栈");
StackTraceElement[] trace = traced.getStackTrace();
System.out.println("有栈帧: " + (trace.length > 0));
// => 有栈帧: true
System.out.println("第 0 个是调用点: " + trace[0].getClassName() + "." + trace[0].getMethodName());
// => 第 0 个是调用点: ThrowableBasics.main
```
<!-- /doctest -->

**返回的数组是副本，改动不影响下次调用**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getStackTrace-defensive-copy -->
```java
Throwable copied = new Throwable("栈");
StackTraceElement original = copied.getStackTrace()[0];
StackTraceElement[] copy = copied.getStackTrace();
copy[0] = new StackTraceElement("Fake", "call", "Fake.java", 1);
System.out.println("改返回数组不影响下一次: " + copied.getStackTrace()[0].equals(original));
// => 改返回数组不影响下一次: true
System.out.println("原栈顶仍是: " + copied.getStackTrace()[0].getMethodName());
// => 原栈顶仍是: main
```
<!-- /doctest -->

**栈不可写时返回空数组**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getStackTrace-not-writable -->
```java
class QuietTrace extends Exception {
    QuietTrace() {
        super("不可写栈", null, true, false);
    }
}
QuietTrace unwritable = new QuietTrace();
System.out.println("不可写时长度: " + unwritable.getStackTrace().length);
// => 不可写时长度: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#getStackTrace}}

## 参见

- {{Jref java.lang.Throwable#printStackTrace}} —— 以文本形式打印同一份栈信息
- {{Jref java.lang.Throwable#setStackTrace}} —— 替换栈回溯
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 重新记录栈回溯
- [`Throwable`](../index.md) —— 这个类型的全部成员
