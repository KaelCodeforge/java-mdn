---
title: TypeNotPresentException(...)
compat: java.lang.TypeNotPresentException#TypeNotPresentException
---

# TypeNotPresentException(...)

```java
public TypeNotPresentException(String typeName, Throwable cause)
```

## 描述

为指定名字的缺失类型构造异常对象，并附带系统尝试加载该类型时抛出的原因。异常消息固定拼成 `Type <typeName> not present`。

## 参数

<dl class="api-list">
<dt><code>typeName</code></dt>
<dd>不可用类型的全限定名。它会出现在异常消息里，之后也可以通过 <code>typeName()</code> 取回。</dd>
<dt><code>cause</code></dt>
<dd>系统尝试加载该命名类型时抛出的异常；不可用或不适用时传 <code>null</code>。可通过 <code>getCause()</code> 读取。</dd>
</dl>

## 返回值

没有返回值。

## 示例

分别用非空原因和 `null` 原因构造，观察 `typeName()`、`getMessage()` 与 `getCause()`。

<!-- doctest java/lang/TypeNotPresentException/TypeNotPresentExceptionBasics.java#TypeNotPresentException-ctor -->
```java
Throwable cause = new NoClassDefFoundError("com/example/Ghost");
TypeNotPresentException e = new TypeNotPresentException("com.example.Ghost", cause);
System.out.println("typeName: " + e.typeName());
// => typeName: com.example.Ghost
System.out.println("消息: " + e.getMessage());
// => 消息: Type com.example.Ghost not present
System.out.println("getCause() 返回传入的 cause 本身: " + (e.getCause() == cause));
// => getCause() 返回传入的 cause 本身: true
TypeNotPresentException noCause = new TypeNotPresentException("com.example.Gone", null);
System.out.println("cause 为 null 时 getCause(): " + noCause.getCause());
// => cause 为 null 时 getCause(): null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.TypeNotPresentException#TypeNotPresentException}}

## 参见

- {{Jref java.lang.TypeNotPresentException#typeName}} —— 同类的方法，放在一起看更清楚
- [`TypeNotPresentException`](../index.md) —— 这个类型的全部成员
