---
title: toString()
compat: java.lang.Short#toString
---

# toString()

```java
public String toString()
public static String toString(short value)
```

## 描述

`Short` 的 **`toString`** 把值转为十进制有符号字符串：实例方法输出当前对象的值，静态方法输出指定 `short` 的值。字符串拼接（`"值=" + s`）会自动调用实例方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换的 <code>short</code> 值，仅静态重载使用。</dd>
</dl>

## 返回值

返回 `String`。两个重载都按十进制有符号形式输出，不带前导 `+`，与 `Integer.toString` 对同一数值的结果一致：实例方法的结果等于 `Short.toString(shortValue())`；静态方法返回一个表示指定 `short` 值的新字符串。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#toString-basic -->
```java
Short ts = Short.valueOf((short) -123);
System.out.println("ts.toString() = " + ts.toString());
// => ts.toString() = -123
System.out.println("Short.toString((short) 32767) = " + Short.toString((short) 32767));
// => Short.toString((short) 32767) = 32767
System.out.println("Short.toString(Short.MIN_VALUE) = " + Short.toString(Short.MIN_VALUE));
// => Short.toString(Short.MIN_VALUE) = -32768
System.out.println("Short.toString((short) 0) = " + Short.toString((short) 0));
// => Short.toString((short) 0) = 0
System.out.println("字符串拼接自动调用 toString: " + ("值=" + ts));
// => 字符串拼接自动调用 toString: 值=-123
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#toString, java.lang.Short#toString-short}}

## 参见

- {{Jref java.lang.Short#parseShort}} —— 反向操作：字符串解析为 `short`
- {{Jref java.lang.Short#decode}} —— 支持多种进制的解析
- [`Short`](../index.md) —— 这个类型的全部成员
