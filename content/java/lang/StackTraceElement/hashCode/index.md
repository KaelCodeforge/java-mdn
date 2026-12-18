---
title: hashCode()
compat: java.lang.StackTraceElement#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回该栈帧元素的哈希码。

## 返回值

返回 `int` 类型的哈希码，由类名、方法名、文件名和行号计算得出，与 {{Jref java.lang.StackTraceElement#equals}} 的判定字段保持一致：只要两个元素按 `equals` 比较相等，它们的哈希码就相同。文件名可以为 `null`，计算哈希码时会按 `0` 处理，不会抛出异常。

## 示例

**相等元素的哈希码一致**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#hashCode -->
```java
StackTraceElement h1 = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
StackTraceElement h2 = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("equals 为 true 则 hashCode 相等 -> " + (h1.equals(h2) && h1.hashCode() == h2.hashCode()));
// => equals 为 true 则 hashCode 相等 -> true
System.out.println("对同一对象重复调用结果稳定 -> " + (h1.hashCode() == h1.hashCode()));
// => 对同一对象重复调用结果稳定 -> true
StackTraceElement nullable = new StackTraceElement("com.example.Demo", "run", null, -1);
System.out.println("fileName 为 null 时也可计算 -> " + (nullable.hashCode() == nullable.hashCode()));
// => fileName 为 null 时也可计算 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#hashCode}}

## 参见

- {{Jref java.lang.StackTraceElement#equals}} —— 逐字段判等的约定
- {{Jref java.lang.StackTraceElement#toString}} —— 栈帧的字符串表示
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
