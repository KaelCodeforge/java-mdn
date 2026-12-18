---
title: out
compat: java.lang.System#out
---

# out

```java
public static final PrintStream out
```

## 描述

`System` 的 **`out`** 字段是“标准”输出流。这个流已经打开，可以直接接收输出数据。它通常对应显示输出，或宿主环境、用户指定的其他输出目标。对于简单的独立 Java 应用，写一行输出数据的典型方式就是 `System.out.println(data)`；可用的打印方法见 `PrintStream` 的各个 `println` 重载。

## 字段值

类型为 `PrintStream`。它被声明为 `static final`，引用本身不能再被赋值；但可以通过 `System.setOut` 重新指定标准输出流。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#out-basic -->
```java
System.out.println("通过 System.out 输出这一行");
// => 通过 System.out 输出这一行
System.out.println("out 是非 null 的 PrintStream -> "
        + (System.out != null && System.out instanceof PrintStream));
// => out 是非 null 的 PrintStream -> true
System.out.println("out 与 err 不是同一个流 -> " + (System.out != System.err));
// => out 与 err 不是同一个流 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#out}}

## 参见

- {{Jref java.lang.System#err}}：标准错误输出流
- {{Jref java.lang.System#in}}：标准输入流
- {{Jref java.lang.System#setOut}}：重新指定标准输出流
- [`System`](../index.md)：这个类型的全部成员
