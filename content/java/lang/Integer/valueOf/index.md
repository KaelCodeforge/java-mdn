---
title: valueOf()
compat: java.lang.Integer#valueOf
---

# valueOf()

```java
public static Integer valueOf(int value)
public static Integer valueOf(String string) throws NumberFormatException
public static Integer valueOf(String string, int radix) throws NumberFormatException
```

## 描述

三个重载：`valueOf(int)`（自动装箱走的就是它）、`valueOf(String)` 与 `valueOf(String, int)`（解析规则同 `parseInt`）。**装箱永远走它，不走构造器**。

- `valueOf(int value)`：返回表示指定 `int` 值的 `Integer` 实例。如果不需要新的 `Integer` 实例，一般应优先使用本方法而不是 `Integer(int)` 构造器，因为它通过缓存频繁请求的值，通常能显著改善空间和时间性能。本方法**总是**缓存 `-128` 到 `127`（含两端）的值，也**可能**缓存此范围之外的其他值。
- `valueOf(String string)`：返回保存指定 `String` 值的 `Integer` 对象。参数按带符号十进制整数解释，效果与把它传给 `parseInt(String)` 完全相同；结果等同于 `new Integer(Integer.parseInt(string))`。
- `valueOf(String string, int radix)`：返回从指定 `String` 中提取值的 `Integer` 对象，解析使用第二个参数给出的进制。第一个参数按该进制下的带符号整数解释，效果与把这两个参数传给 `parseInt(String, int)` 完全相同；结果等同于 `new Integer(Integer.parseInt(string, radix))`。

`valueOf(int)` 的核心价值是**装箱缓存**：`-128 ~ 127` 落在缓存里，同值同对象；范围外**可能**新建对象，也可能命中缓存。这就是 `==` 比较时真时假的根源——**比较永远用 `equals`**。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待装箱的 <code>int</code> 值（<code>valueOf(int)</code>）。</dd>
<dt><code>string</code></dt>
<dd>要解析的字符串（<code>valueOf(String)</code> 及 <code>valueOf(String, int)</code>）。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的进制（<code>valueOf(String, int)</code>），例如 <code>valueOf("ff", 16)</code> 得 255。</dd>
</dl>

## 返回值

- `valueOf(int value)`：返回表示 `value` 的 `Integer` 实例；`-128 ~ 127` 总是从缓存取得（同值同对象），范围外可能从缓存取得，也可能每次新建。
- `valueOf(String string)`：返回保存字符串参数所表示值的 `Integer` 对象，等价于 `new Integer(Integer.parseInt(string))`。
- `valueOf(String string, int radix)`：返回保存字符串参数在指定进制下所表示值的 `Integer` 对象，等价于 `new Integer(Integer.parseInt(string, radix))`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 不能按对应进制解析为整数（完全交给 `parseInt` 校验） | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#valueof -->
```java
Integer c1 = Integer.valueOf(127);
Integer c2 = Integer.valueOf(127);
System.out.println("127 两次装箱同一个对象：" + (c1 == c2));
// => 127 两次装箱同一个对象：true
Integer d1 = Integer.valueOf(1000);
Integer d2 = Integer.valueOf(1000);
System.out.println("1000 两次装箱是两个对象：" + (d1 == d2));
// => 1000 两次装箱是两个对象：false
System.out.println("valueOf(\"ff\", 16) = " + Integer.valueOf("ff", 16));
// => valueOf("ff", 16) = 255
```
<!-- /doctest -->

**参见**：[parseInt()](../parseInt/) —— 只要 `int` 不要对象时，少一层装箱

## 版本兼容性

{{Compat java.lang.Integer#valueOf-String, java.lang.Integer#valueOf-String-int, java.lang.Integer#valueOf-int}}
