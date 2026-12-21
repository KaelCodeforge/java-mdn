---
title: console()
compat: java.lang.System#console
---

# console()

```java
public static Console console()
```

## 描述

`System` 的 **`console()`** 返回与当前 Java 虚拟机关联的唯一 `Console` 对象；如果当前运行环境没有可用的控制台（例如标准输入输出被重定向到管道或文件），返回 `null`。

## 返回值

返回系统控制台对象 `java.io.Console`；不存在时返回 `null`。同一个虚拟机中多次调用返回同一个结果（有控制台时是同一个对象，没有时都是 `null`）。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#console-basic -->
```java
java.io.Console console = System.console();
System.out.println("当前运行环境是否连接控制台 -> " + (console != null));
// => 当前运行环境是否连接控制台 -> false
System.out.println("多次调用返回同一结果 -> " + (System.console() == System.console()));
// => 多次调用返回同一结果 -> true
```
<!-- /doctest -->

在自动化测试或输出被重定向的进程里，标准输入输出不是终端，通常得到 `null`；只有连接到真实终端时才可能拿到非 `null` 的控制台对象。

## 版本兼容性

{{Compat java.lang.System#console}}

## 参见

- {{Jref java.lang.System#in}}：标准输入流
- {{Jref java.lang.System#out}}：标准输出流
- {{Jref java.lang.System#inheritedChannel}}：从创建虚拟机的实体继承的通道
- [`System`](../index.md)：这个类型的全部成员
