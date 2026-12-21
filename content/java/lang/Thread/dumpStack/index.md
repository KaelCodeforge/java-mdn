---
title: dumpStack()
compat: java.lang.Thread#dumpStack
---

# dumpStack()

```java
public static void dumpStack()
```

## 描述

`Thread` 的静态方法 **`dumpStack()`** 把当前线程的调用栈打印到标准错误输出流，仅用于调试。

它的实现就是构造一个消息为 `"Stack trace"` 的 `Exception` 并打印其堆栈，所以输出以 `java.lang.Exception: Stack trace` 开头，后面是调用链。它固定写到标准错误（`System.err`），不会写进 `System.out`；若只是想拿到调用栈数据而不是打印出来，用 `getStackTrace()` 或 `Throwable.printStackTrace()`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#dumpStack-basic -->
```java
java.io.ByteArrayOutputStream captured = new java.io.ByteArrayOutputStream();
java.io.PrintStream originalErr = System.err;
System.setErr(new java.io.PrintStream(captured, true));
try {
    Thread.dumpStack();
} finally {
    System.setErr(originalErr);
}
String dumped = captured.toString();
System.out.println("dumpStack() 写到标准错误的第一行 -> " + dumped.split("\\r?\\n")[0]);
// => dumpStack() 写到标准错误的第一行 -> java.lang.Exception: Stack trace
System.out.println("堆栈中包含当前类 -> " + dumped.contains("ThreadJob021Runtime"));
// => 堆栈中包含当前类 -> true
System.out.println("堆栈中包含 main 方法 -> " + dumped.contains(".main("));
// => 堆栈中包含 main 方法 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#dumpStack}}

## 参见

- {{Jref java.lang.Thread#getStackTrace}} —— 以数组形式取得当前线程的调用栈
- {{Jref java.lang.Throwable#printStackTrace}} —— 打印异常的完整堆栈
- [`Thread`](../index.md) —— 这个类型的全部成员
