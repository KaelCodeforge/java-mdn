---
title: err
compat: java.lang.System#err
---

# err

```java
public static final PrintStream err
```

## 描述

`System` 的 **`err`** 字段是“标准”错误输出流。这个流已经打开，可以直接接收输出数据。它通常对应显示输出，或宿主环境、用户指定的其他输出目标。按照约定，即使主输出流 `out` 已被重定向到文件或其他通常不会被持续监控的目标，错误消息以及需要用户立即关注的信息也应写入 `err`。

## 字段值

类型为 `PrintStream`。它被声明为 `static final`，引用本身不能再被赋值；但可以通过 `System.setErr` 重新指定底层使用的错误输出流。

## 示例

下面的示例把 `err` 临时重定向到内存缓冲区，捕获写入的内容后再恢复原来的流：

<!-- doctest java/lang/System/SystemJob038Examples.java#err-basic -->
```java
ByteArrayOutputStream errBuffer = new ByteArrayOutputStream();
PrintStream savedErr = System.err;
try {
    System.setErr(new PrintStream(errBuffer, true));
    System.err.println("job038-error-line");
} finally {
    System.setErr(savedErr);
}
System.out.println("重定向期间捕获到的 err 内容 -> " + errBuffer.toString().trim());
// => 重定向期间捕获到的 err 内容 -> job038-error-line
System.out.println("err 是 PrintStream -> " + (System.err instanceof PrintStream));
// => err 是 PrintStream -> true
System.out.println("err 与 out 是两个不同的流 -> " + (System.err != System.out));
// => err 与 out 是两个不同的流 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#err}}

## 参见

- {{Jref java.lang.System#out}}：标准输出流
- {{Jref java.lang.System#in}}：标准输入流
- {{Jref java.lang.System#setErr}}：重新指定标准错误输出流
- [`System`](../index.md)：这个类型的全部成员
