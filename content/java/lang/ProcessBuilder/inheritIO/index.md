---
title: inheritIO()
compat: java.lang.ProcessBuilder#inheritIO
---

# inheritIO()

```java
public ProcessBuilder inheritIO()
```

## 描述

把子进程的标准输入、标准输出、标准错误全部设为与**当前 Java 进程**相同的来源和目的地。

这是一个便利方法。调用 `pb.inheritIO()` 与依次调用下面三行完全等价：

```java
pb.redirectInput(Redirect.INHERIT)
  .redirectOutput(Redirect.INHERIT)
  .redirectError(Redirect.INHERIT)
```

这样得到的行为与大多数操作系统命令解释器（shell）一致，也等价于标准 C 库的 `system()` 函数：子进程直接复用当前进程的三路标准 I/O，而不再走管道。它会把之前设置过的三路重定向全部覆盖为 `Redirect.INHERIT`。

## 返回值

返回 `ProcessBuilder`，即当前这个 builder 对象本身（`this`），便于链式调用。

## 示例

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#inheritIO-basic -->
```java
ProcessBuilder inheritBuilder = new ProcessBuilder("/bin/echo", "hello");
System.out.println("初始 redirectInput() == PIPE -> " + (inheritBuilder.redirectInput() == ProcessBuilder.Redirect.PIPE));
// => 初始 redirectInput() == PIPE -> true
inheritBuilder.redirectOutput(ProcessBuilder.Redirect.to(new File("job068-inherit-out.txt")));
ProcessBuilder inheritReturned = inheritBuilder.inheritIO();
System.out.println("inheritIO() 返回 builder 本身 -> " + (inheritReturned == inheritBuilder));
// => inheritIO() 返回 builder 本身 -> true
System.out.println("redirectInput() == INHERIT -> " + (inheritBuilder.redirectInput() == ProcessBuilder.Redirect.INHERIT));
// => redirectInput() == INHERIT -> true
System.out.println("redirectOutput() == INHERIT -> " + (inheritBuilder.redirectOutput() == ProcessBuilder.Redirect.INHERIT));
// => redirectOutput() == INHERIT -> true
System.out.println("redirectError() == INHERIT -> " + (inheritBuilder.redirectError() == ProcessBuilder.Redirect.INHERIT));
// => redirectError() == INHERIT -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#inheritIO}}

## 参见

- {{Jref java.lang.ProcessBuilder#redirectInput}} —— 单独设置标准输入来源
- {{Jref java.lang.ProcessBuilder#redirectOutput}} —— 单独设置标准输出目的地
- {{Jref java.lang.ProcessBuilder#redirectError}} —— 单独设置标准错误目的地
- [`Redirect`](../Redirect/) —— 重定向目标类型与常量
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
