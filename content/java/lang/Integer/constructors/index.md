---
title: Integer(...)
compat: java.lang.Integer#constructors
---

# Integer(...)

```java
@Deprecated(since = "9")
public Integer(int value)

@Deprecated(since = "9")
public Integer(String string) throws NumberFormatException
```

## 描述

两个构造器：接 `int` 或数字字符串。**两个构造器都已废弃**（构建新实例一律用 [valueOf()](../valueOf/)，走缓存）；新的代码永远不该写 `new Integer(...)`。

构造器**不走装箱缓存**：`new Integer(42)` 每次都建新对象，这也是它被废弃的理由之一。两个 `new` 出来的对象即使同值，`==` 也是 `false`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>装箱的数值（<code>Integer(int)</code>）。</dd>
<dt><code>string</code></dt>
<dd>待解析的十进制字符串，规则与 <code>parseInt(String)</code> 一致，非法时抛 <code>NumberFormatException</code>（<code>Integer(String)</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#ctor -->
```java
Integer a = new Integer(42);
Integer b = new Integer("42");
System.out.println("new Integer(42) -> " + a + "，new Integer(\"42\") -> " + b);
// => new Integer(42) -> 42，new Integer("42") -> 42
System.out.println("两个对象用 == 比是 false：" + (a == b));
// => 两个对象用 == 比是 false：false
System.out.println("但 equals 是 true：" + a.equals(b));
// => 但 equals 是 true：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#Integer-String, java.lang.Integer#Integer-int}}
