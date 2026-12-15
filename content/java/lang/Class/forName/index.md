---
title: forName()
compat: java.lang.Class#forName
generated: true
---

# forName()

`Class` 的 `forName` 是静态方法，接收 1 个参数，返回 `Class<?>`，共 2 个重载。

```java
public static Class<?> forName(String className)
public static Class<?> forName(String name, boolean initialize, ClassLoader loader)
```

> 规范原文：Returns the Class object associated with the class or interface with the given string name. Invoking this method is equivalent to: &lt;blockquote&gt; Class.forName(className, true, currentLoader) &lt;/blockquote&gt; where currentLoader denotes the defining class loader of the current class. For example, the following code fragment returns the runtime Class descriptor for the class named java.lang.…

> 其余重载：Returns the Class object associated with the class or interface with the given string name, using the given class loader. Given the fully qualified name for a class or interface (in the same format returned by getName) this method attempts to locate, load, and link the class or interface. The specif…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>className</code></dt>
<dd>the fully qualified name of the desired class</dd>
<dt><code>name</code></dt>
<dd>fully qualified name of the desired class</dd>
<dt><code>initialize</code></dt>
<dd>if true the class will be initialized. See Section 12.4 of The Java Language Specification</dd>
<dt><code>loader</code></dt>
<dd>class loader from which the class must be loaded</dd>
</dl>

## 返回值

- the Class object for the class with the specified name
- class object representing the desired class

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#forName-String, java.lang.Class#forName-String-boolean-ClassLoader}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员