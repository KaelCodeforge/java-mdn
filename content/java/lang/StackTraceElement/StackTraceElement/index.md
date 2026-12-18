---
title: StackTraceElement(...)
compat: java.lang.StackTraceElement#StackTraceElement
---

# StackTraceElement(...)

```java
public StackTraceElement(String declaringClass, String methodName, String fileName, int lineNumber)
```

## 描述

`StackTraceElement` 的构造器根据给定的类名、方法名、文件名和行号创建一个表示指定执行点的栈帧元素，通常用于手工构造或替换栈追踪条目。

## 参数

<dl class="api-list">
<dt><code>declaringClass</code></dt>
<dd>包含该执行点的类的全限定名，不能为 <code>null</code>。</dd>
<dt><code>methodName</code></dt>
<dd>包含该执行点的方法名，不能为 <code>null</code>。</dd>
<dt><code>fileName</code></dt>
<dd>包含该执行点的源文件名；信息不可用时传 <code>null</code>。</dd>
<dt><code>lineNumber</code></dt>
<dd>该执行点在源文件中的行号；信息不可用时传负数，其中 <code>-2</code> 表示该方法是 native 方法。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `declaringClass` 或 `methodName` 为 `null` | `NullPointerException` |

构造器对 `fileName` 和 `lineNumber` 的值不做合法性检查，直接保存，二者如何影响 `toString()` 与 `isNativeMethod()` 见各自的方法页。

## 示例

**构造栈帧元素并查看字段与格式**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#StackTraceElement -->
```java
StackTraceElement el = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("构造后 toString -> " + el);
// => 构造后 toString -> com.example.Demo.run(Demo.java:42)
System.out.println("lineNumber = -2 视为 native -> " + new StackTraceElement("com.example.Demo", "fast", "Demo.java", -2).isNativeMethod());
// => lineNumber = -2 视为 native -> true
System.out.println("fileName = null, lineNumber = -1 -> " + new StackTraceElement("com.example.Demo", "run", null, -1));
// => fileName = null, lineNumber = -1 -> com.example.Demo.run(Unknown Source)
try {
    new StackTraceElement(null, "run", "Demo.java", 1);
} catch (NullPointerException ex) {
    System.out.println("declaringClass 为 null -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => declaringClass 为 null -> NullPointerException: Declaring class is null
}
try {
    new StackTraceElement("com.example.Demo", null, "Demo.java", 1);
} catch (NullPointerException ex) {
    System.out.println("methodName 为 null -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => methodName 为 null -> NullPointerException: Method name is null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#StackTraceElement}}

## 参见

- {{Jref java.lang.StackTraceElement#toString}} —— 构造出的字段如何拼成字符串
- {{Jref java.lang.StackTraceElement#isNativeMethod}} —— `lineNumber` 为 `-2` 的特殊含义
- {{Jref java.lang.Throwable#getStackTrace}} —— 真实栈帧通常从这里取得
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
