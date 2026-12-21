---
title: Process(...)
compat: java.lang.Process#Process
---

# Process(...)

```java
public Process()
```

## 描述

`Process` 是抽象类，`public Process()` 是它唯一的构造器（无参默认构造器），只能在子类构造时隐式调用 `super()`，不能直接 `new Process()` 实例化。

实际的 `Process` 实例由 `ProcessBuilder.start()` 或 `Runtime.exec` 创建，它们返回 `java.lang.UNIXProcess`、`ProcessImpl` 这类平台相关的子类。自己实现子类需要重写 `getOutputStream`、`getInputStream`、`getErrorStream`、`waitFor`、`exitValue`、`destroy` 等抽象方法，一般不需要这么做。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#constructors -->
```java
System.out.println("Process 是抽象类: " + Modifier.isAbstract(Process.class.getModifiers()));
// => Process 是抽象类: true
Process constructed = new ProcessBuilder("/bin/echo", "hi").start();
System.out.println("实例由 ProcessBuilder.start() 创建: " + (constructed != null));
// => 实例由 ProcessBuilder.start() 创建: true
constructed.waitFor();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#Process}}

## 参见

- [`Process`](../index.md)：这个类型的全部成员
- {{Jref java.lang.Process#destroy}}：子类必须实现的终止方法之一
- {{Jref java.lang.Process#exitValue}}：子类必须实现的退出值查询
- [`ProcessBuilder`](../../ProcessBuilder/)：创建进程并返回 `Process` 实例的推荐入口
