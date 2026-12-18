---
title: getLineNumber()
compat: java.lang.StackTraceElement#getLineNumber
---

# getLineNumber()

```java
public int getLineNumber()
```

## 描述

返回包含该栈帧元素所表示执行点的源代码行号。通常派生自相关类文件的 `LineNumberTable` 属性（见《Java Virtual Machine Specification》4.7.8 节）。

## 返回值

包含该执行点的源代码行号，类型为 `int`；信息不可用时返回负数。其中 `-2` 是一个特殊值，表示该方法是 native 方法，此时 {{Jref java.lang.StackTraceElement#isNativeMethod}} 返回 `true`。

## 示例

**手工构造与真实栈帧的行号**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#getLineNumber -->
```java
StackTraceElement lineEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("getLineNumber() -> " + lineEl.getLineNumber());
// => getLineNumber() -> 42
System.out.println("不可用传负数 -> " + new StackTraceElement("com.example.Demo", "run", "Demo.java", -1).getLineNumber());
// => 不可用传负数 -> -1
StackTraceElement realLineEl = new RuntimeException("x").getStackTrace()[0];
System.out.println("真实栈帧行号为正 -> " + (realLineEl.getLineNumber() > 0));
// => 真实栈帧行号为正 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#getLineNumber}}

## 参见

- {{Jref java.lang.StackTraceElement#isNativeMethod}} —— 判断 `-2` 所表示的 native 方法
- {{Jref java.lang.StackTraceElement#getFileName}} —— 源文件名
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
