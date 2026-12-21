---
title: Double(...)
compat: java.lang.Double#constructors
---

# Double(...)

```java
public Double(String string)
public Double(double value)
```

## 描述

`Double` 的两个构造器都用于**新建**一个包装对象：`Double(double)` 直接包装一个原始 `double` 值；`Double(String)` 先按 `Double.valueOf(String)` 的规则把字符串解析成 `double`，再包装结果。日常装箱更推荐静态工厂 `Double.valueOf`，本类不需要每次新建实例。

`Double(String)` 解析字符串的规则与 `Double.parseDouble` / `Double.valueOf(String)` 一致：忽略首尾空白，接受可选正负号、`NaN`、`Infinity`、十进制或十六进制浮点字面量，以及整数形式的字符串；末尾的 `f` / `d` 类型后缀不影响结果。字符串为 `null` 时抛 `NullPointerException`。

`Double(double)` 只是把传入的 `double` 存进对象，不做任何转换，`NaN`、`Infinity`、`-0.0` 都会原样保留。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要转换为 <code>Double</code> 的字符串，格式须符合可解析的浮点数（忽略首尾空白）。不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>要由这个 <code>Double</code> 对象表示的 <code>double</code> 值。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 不包含可解析的数字（如 `"abc"`、空串） | `NumberFormatException` |
| `string` 为 `null` | `NullPointerException` |

## 示例

**从字符串构造**

<!-- doctest java/lang/Double/DoubleJob31.java#constructors-string -->
```java
Double fromText = new Double("3.14");
System.out.println("new Double(\"3.14\") = " + fromText);
// => new Double("3.14") = 3.14
System.out.println("doubleValue() = " + fromText.doubleValue());
// => doubleValue() = 3.14
System.out.println("new Double(\" -2.5e2 \") = " + new Double(" -2.5e2 "));
// => new Double(" -2.5e2 ") = -250.0
System.out.println("new Double(\"0x1.8p1\") = " + new Double("0x1.8p1"));
// => new Double("0x1.8p1") = 3.0
```
<!-- /doctest -->

无法解析的字符串与 `null`：

<!-- doctest java/lang/Double/DoubleJob31.java#constructors-string-invalid -->
```java
try {
    new Double("abc");
} catch (NumberFormatException e) {
    System.out.println("类型 = " + e.getClass().getName());
// => 类型 = java.lang.NumberFormatException
    System.out.println("消息 = " + e.getMessage());
// => 消息 = For input string: "abc"
}
try {
    new Double("");
} catch (NumberFormatException e) {
    System.out.println("空串 -> " + e.getClass().getName());
// => 空串 -> java.lang.NumberFormatException
}
try {
    new Double((String) null);
} catch (NullPointerException e) {
    System.out.println("null 字符串 -> " + e.getClass().getName());
// => null 字符串 -> java.lang.NullPointerException
}
```
<!-- /doctest -->

**从原始 `double` 构造**

<!-- doctest java/lang/Double/DoubleJob31.java#constructors-double -->
```java
Double positive = new Double(1.5);
System.out.println("new Double(1.5) = " + positive);
// => new Double(1.5) = 1.5
System.out.println("doubleValue() = " + positive.doubleValue());
// => doubleValue() = 1.5
System.out.println("new Double(-0.0) = " + new Double(-0.0));
// => new Double(-0.0) = -0.0
System.out.println("new Double(Double.NaN) = " + new Double(Double.NaN));
// => new Double(Double.NaN) = NaN
System.out.println("new Double(Double.POSITIVE_INFINITY) = " + new Double(Double.POSITIVE_INFINITY));
// => new Double(Double.POSITIVE_INFINITY) = Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#Double-String, java.lang.Double#Double-double}}

## 参见

- {{Jref java.lang.Double#valueOf-double}} / {{Jref java.lang.Double#valueOf-String}}：推荐的静态工厂
- {{Jref java.lang.Double#parseDouble}}：只解析成原始 `double`
- {{Jref java.lang.Double#doubleValue}}：取回对象里的 `double` 值
- [`Double`](../index.md) —— 这个类型的全部成员
