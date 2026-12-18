---
title: Float(...)
compat: java.lang.Float#constructors
---

# Float(...)

```java
public Float(String string)
public Float(double value)
public Float(float value)
```

## 描述

`Float` 的构造器重载组，共 3 个：用 `float` 值、`double` 值或字符串创建 `Float` 对象。新代码里装箱通常优先用 `Float.valueOf`，而不是直接 `new`。

三个重载的行为分别是：

- `Float(float value)`：直接包装给定的 `float` 值。
- `Float(double value)`：先把参数**窄化**为 `float`（等价于 `(float) value`），再包装。精度会按单精度舍入，例如 `new Float(0.1d)` 存进去的是 `0.1f`；超出 `float` 范围的 `double` 会变成 `Infinity` / `-Infinity`。
- `Float(String string)`：按 `Float.parseFloat(string)` 的规则解析字符串，得到 `float` 后包装。字符串为 `null` 时抛 `NullPointerException`；无法解析时抛 `NumberFormatException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要转换的字符串，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>要由 <code>Float</code> 表示的数值（<code>float</code> 重载直接包装，<code>double</code> 重载先窄化为 <code>float</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串不是可解析的数字 | `NumberFormatException` |

此外，`Float(String)` 传入 `null` 时会抛出 `NullPointerException`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#constructors-basic -->
```java
System.out.println("new Float(1.5f).floatValue() = " + new Float(1.5f).floatValue());
// => new Float(1.5f).floatValue() = 1.5
System.out.println("new Float(1.5d).floatValue() = " + new Float(1.5d).floatValue());
// => new Float(1.5d).floatValue() = 1.5
System.out.println("new Float(\"3.14\").floatValue() = " + new Float("3.14").floatValue());
// => new Float("3.14").floatValue() = 3.14
System.out.println("new Float(\"1.5f\").floatValue() = " + new Float("1.5f").floatValue());
// => new Float("1.5f").floatValue() = 1.5
System.out.println("new Float(0.1d) 收窄到 float: " + new Float(0.1d).floatValue());
// => new Float(0.1d) 收窄到 float: 0.1
System.out.println("等同于 0.1f: " + (new Float(0.1d).floatValue() == 0.1f));
// => 等同于 0.1f: true
System.out.println("new Float(Double.MAX_VALUE) 溢出为: " + new Float(Double.MAX_VALUE).floatValue());
// => new Float(Double.MAX_VALUE) 溢出为: Infinity
System.out.println("new Float(\"NaN\").isNaN() = " + new Float("NaN").isNaN());
// => new Float("NaN").isNaN() = true
System.out.println("与 valueOf(String) 结果相等: "
        + new Float("2.5").equals(Float.valueOf("2.5")));
// => 与 valueOf(String) 结果相等: true
```
<!-- /doctest -->

**非法输入**

<!-- doctest java/lang/Float/FloatJob32.java#constructors-invalid -->
```java
try {
    new Float("abc");
} catch (NumberFormatException ex) {
    System.out.println("new Float(\"abc\") -> " + ex.getClass().getName());
// => new Float("abc") -> java.lang.NumberFormatException
    System.out.println("消息: " + ex.getMessage());
// => 消息: For input string: "abc"
}
try {
    new Float("");
} catch (NumberFormatException ex) {
    System.out.println("new Float(\"\") -> " + ex.getClass().getName());
// => new Float("") -> java.lang.NumberFormatException
    System.out.println("消息: " + ex.getMessage());
// => 消息: empty String
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#Float-String, java.lang.Float#Float-double, java.lang.Float#Float-float}}

## 参见

- {{Jref java.lang.Float#valueOf-String}}：返回 `Float` 的解析与装箱方法
- {{Jref java.lang.Float#parseFloat}}：把字符串解析成原始 `float`
- {{Jref java.lang.Float#floatValue}}：取回包装的原始 `float`
- [`Float`](../index.md) —— 这个类型的全部成员
