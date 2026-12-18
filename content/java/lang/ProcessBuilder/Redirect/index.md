---
title: Redirect
compat: java.lang.ProcessBuilder#Redirect
---

# Redirect

`ProcessBuilder.Redirect` 表示子进程输入的一个来源或子进程输出的一个目的地，是 `redirectInput`、`redirectOutput`、`redirectError` 三个重定向方法的参数和返回值类型。

## 语法

```java
public static abstract class Redirect
```

## 描述

每个 `Redirect` 实例都属于以下类别之一：

- 特殊值 `Redirect.PIPE`：子进程 I/O 通过管道连接到当前 Java 进程，这是子进程标准 I/O 的默认处理方式；
- 特殊值 `Redirect.INHERIT`：子进程对应的输入或输出与当前进程相同，这是大多数操作系统命令解释器（shell）的常规行为；
- 从文件读取的重定向，由 `Redirect.from(File)` 创建；
- 写入文件的重定向，由 `Redirect.to(File)` 创建；若文件在子进程启动时已存在，原有内容会被丢弃；
- 追加到文件的重定向，由 `Redirect.appendTo(File)` 创建；每次写操作先把位置移到文件末尾再写入数据，这两步是否原子完成取决于系统。

每个类别都有一个唯一的 `Redirect.Type`（`PIPE`、`INHERIT`、`READ`、`WRITE`、`APPEND`），可以通过 `type()` 查询。`file()` 返回与这个重定向关联的文件，没有关联文件时返回 `null`：`PIPE` 与 `INHERIT` 的 `file()` 恒为 `null`，由 `from(File)`、`to(File)`、`appendTo(File)` 创建的重定向则返回传入的那个 `File` 对象，其 `type()` 分别为 `READ`、`WRITE`、`APPEND`。

`Redirect` 没有公开构造器，客户端只能使用预定义的静态实例或工厂方法。工厂方法传入 `null` 文件会抛 `NullPointerException`。`equals` 判定两个 `Redirect` 相等的条件是：它们是同一个对象，或两者都是同一种类型、并且关联了非 `null` 且相等的文件。`hashCode` 在有关联文件时使用文件的哈希码，没有文件时使用对象身份哈希。

重定向类型不能随意混用：标准输入只能接受可读取的数据来源，不能是 `WRITE` 或 `APPEND` 类型的重定向；标准输出和标准错误只能接受可写入的目的地，不能是 `READ` 类型的重定向，否则对应方法会抛 `IllegalArgumentException`。

## 示例

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#Redirect-basic -->
```java
ProcessBuilder.Redirect pipe = ProcessBuilder.Redirect.PIPE;
System.out.println("PIPE.type() -> " + pipe.type());
// => PIPE.type() -> PIPE
System.out.println("PIPE.file() 为 null -> " + (pipe.file() == null));
// => PIPE.file() 为 null -> true
System.out.println("INHERIT.type() -> " + ProcessBuilder.Redirect.INHERIT.type());
// => INHERIT.type() -> INHERIT
File redirectFile = new File("job068-redirect-demo.txt");
ProcessBuilder.Redirect fromFile = ProcessBuilder.Redirect.from(redirectFile);
ProcessBuilder.Redirect toFile = ProcessBuilder.Redirect.to(redirectFile);
ProcessBuilder.Redirect appendFile = ProcessBuilder.Redirect.appendTo(redirectFile);
System.out.println("from(file).type() -> " + fromFile.type() + "，file() 是同一个 File -> " + (fromFile.file() == redirectFile));
// => from(file).type() -> READ，file() 是同一个 File -> true
System.out.println("to(file).type() -> " + toFile.type());
// => to(file).type() -> WRITE
System.out.println("appendTo(file).type() -> " + appendFile.type());
// => appendTo(file).type() -> APPEND
System.out.println("同类型同文件的 Redirect 相等 -> " + toFile.equals(ProcessBuilder.Redirect.to(new File("job068-redirect-demo.txt"))));
// => 同类型同文件的 Redirect 相等 -> true
ProcessBuilder redirectBuilder = new ProcessBuilder("/bin/echo", "hi");
System.out.println("builder 默认输出重定向是 PIPE -> " + (redirectBuilder.redirectOutput() == ProcessBuilder.Redirect.PIPE));
// => builder 默认输出重定向是 PIPE -> true
redirectBuilder.redirectOutput(toFile);
System.out.println("redirectOutput(Redirect) 保存该 Redirect -> " + (redirectBuilder.redirectOutput() == toFile));
// => redirectOutput(Redirect) 保存该 Redirect -> true
try {
    ProcessBuilder.Redirect.from(null);
} catch (NullPointerException e) {
    System.out.println("from(null) -> " + e.getClass().getSimpleName());
// => from(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#Redirect}}

## 参见

- {{Jref java.lang.ProcessBuilder#redirectInput}} —— 设置标准输入来源
- {{Jref java.lang.ProcessBuilder#redirectOutput}} —— 设置标准输出目的地
- {{Jref java.lang.ProcessBuilder#redirectError}} —— 设置标准错误目的地
- {{Jref java.lang.ProcessBuilder#inheritIO}} —— 一次性把三路标准 I/O 都设为 `INHERIT`
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
