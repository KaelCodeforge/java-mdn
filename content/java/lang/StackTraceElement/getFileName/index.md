---
title: getFileName()
compat: java.lang.StackTraceElement#getFileName
---

# getFileName()

```java
public String getFileName()
```

## 描述

返回包含该栈帧元素所表示执行点的源文件名。通常对应相关类文件的 `SourceFile` 属性（见《Java Virtual Machine Specification》4.7.7 节）；在某些系统中，这个名称可能指代文件以外的源代码单元，例如源代码仓库中的条目。

## 返回值

包含该执行点的源文件名，类型为 `String`；信息不可用时返回 `null`。返回的只是文件名本身，不带路径。

## 示例

**手工构造与真实栈帧的文件名**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#getFileName -->
```java
StackTraceElement fileEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("getFileName() -> " + fileEl.getFileName());
// => getFileName() -> Demo.java
StackTraceElement noFile = new StackTraceElement("com.example.Demo", "run", null, -1);
System.out.println("文件名不可用时 -> " + noFile.getFileName());
// => 文件名不可用时 -> null
StackTraceElement realFileEl = new RuntimeException("x").getStackTrace()[0];
System.out.println("真实栈帧的文件名 -> " + realFileEl.getFileName());
// => 真实栈帧的文件名 -> StackTraceElementJob073.java
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#getFileName}}

## 参见

- {{Jref java.lang.StackTraceElement#getLineNumber}} —— 源行号
- {{Jref java.lang.StackTraceElement#getClassName}} —— 类名
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
