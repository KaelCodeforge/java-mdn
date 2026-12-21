---
title: valueOf()
compat: java.lang.Float#valueOf
---

# valueOf()

```java
public static Float valueOf(String string)
public static Float valueOf(float value)
```

## 描述

`Float` 的静态方法 **`valueOf`** 把字符串解析或把原始 `float` 装箱成 `Float` 对象：一个重载接收 `String`，另一个重载接收 `float`。

### valueOf(String)

返回持有字符串所表示数值的 `Float` 对象，解析规则与 `parseFloat` 相同：去掉首尾空白；接受 `NaN`、`Infinity`、十进制浮点字面量、十六进制浮点字面量、带符号整数；`f`/`d` 类型后缀不影响结果；数字间不接受下划线；按就近舍入转换并保留零的符号；过大舍入为无穷大，过小舍入为零。

### valueOf(float)

返回表示 `value` 的 `Float` 实例，与 `new Float(value)` 的值相等。不需要新实例时优先用它而不是构造器，实现可能缓存常用值，从而有更好的空间和时间性能；不要依赖两次调用返回同一对象引用。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>要装箱的 <code>float</code> 值。</dd>
</dl>

## 返回值

- `valueOf(String)`：返回持有字符串所表示数值的 `Float` 对象。
- `valueOf(float)`：返回表示 `value` 的 `Float` 实例，与 `new Float(value)` 的值相等。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传给 `valueOf(String)` 的字符串为 `null` | `NullPointerException` |
| 字符串不是可解析的数字（如 `"abc"`、空串） | `NumberFormatException` |

## 示例

**解析字符串**

<!-- doctest java/lang/Float/FloatJob033.java#valueOf-string -->
```java
Float fromString = Float.valueOf("3.14");
System.out.println("Float.valueOf(\"3.14\") = " + fromString);
// => Float.valueOf("3.14") = 3.14
System.out.println("Float.valueOf(\" 1.5f \") = " + Float.valueOf(" 1.5f "));
// => Float.valueOf(" 1.5f ") = 1.5
System.out.println("Float.valueOf(\"0x1.8p1\") = " + Float.valueOf("0x1.8p1"));
// => Float.valueOf("0x1.8p1") = 3.0
System.out.println("Float.valueOf(\"NaN\").isNaN() = " + Float.valueOf("NaN").isNaN());
// => Float.valueOf("NaN").isNaN() = true
System.out.println("Float.valueOf(\"Infinity\") = " + Float.valueOf("Infinity"));
// => Float.valueOf("Infinity") = Infinity
System.out.println("负零: 1.0f / Float.valueOf(\"-0.0\") = "
        + (1.0f / Float.valueOf("-0.0")));
// => 负零: 1.0f / Float.valueOf("-0.0") = -Infinity
```
<!-- /doctest -->

首尾空白、类型后缀、十六进制表示、`NaN`、`Infinity` 和负零都能正确解析。

**解析失败与 null**

<!-- doctest java/lang/Float/FloatJob033.java#valueOf-string-errors -->
```java
try {
    Float.valueOf("abc");
} catch (NumberFormatException ex) {
    System.out.println("Float.valueOf(\"abc\") -> " + ex.getClass().getName());
// => Float.valueOf("abc") -> java.lang.NumberFormatException
}
try {
    Float.valueOf((String) null);
} catch (NullPointerException ex) {
    System.out.println("Float.valueOf((String) null) -> " + ex.getClass().getName());
// => Float.valueOf((String) null) -> java.lang.NullPointerException
}
try {
    Float.valueOf("");
} catch (NumberFormatException ex) {
    System.out.println("Float.valueOf(\"\") -> " + ex.getClass().getName());
// => Float.valueOf("") -> java.lang.NumberFormatException
}
```
<!-- /doctest -->

字符串为 `null` 抛 `NullPointerException`；格式不合法抛 `NumberFormatException`。

**装箱 float**

<!-- doctest java/lang/Float/FloatJob033.java#valueOf-float -->
```java
Float boxed = Float.valueOf(1.5f);
System.out.println("Float.valueOf(1.5f) = " + boxed);
// => Float.valueOf(1.5f) = 1.5
System.out.println("与 new Float(1.5f) 相等: " + boxed.equals(new Float(1.5f)));
// => 与 new Float(1.5f) 相等: true
System.out.println("Float.valueOf(-0.0f) 保留负零: 1.0f / 结果 = "
        + (1.0f / Float.valueOf(-0.0f)));
// => Float.valueOf(-0.0f) 保留负零: 1.0f / 结果 = -Infinity
System.out.println("Float.valueOf(Float.NaN).isNaN() = " + Float.valueOf(Float.NaN).isNaN());
// => Float.valueOf(Float.NaN).isNaN() = true
System.out.println("Float.valueOf(Float.MAX_VALUE) = " + Float.valueOf(Float.MAX_VALUE));
// => Float.valueOf(Float.MAX_VALUE) = 3.4028235E38
```
<!-- /doctest -->

`valueOf(float)` 与 `new Float(value)` 数值相等，`NaN` 和负零等特殊值也原样保留。

## 版本兼容性

{{Compat java.lang.Float#valueOf-String, java.lang.Float#valueOf-float}}

## 参见

- {{Jref java.lang.Float#parseFloat}}：只解析成原始 `float`，不装箱
- {{Jref java.lang.Float#toString}}：把 `Float` 转回字符串
- [`constructors`](../constructors/index.md)：`Float` 的构造器重载
- [`Float`](../index.md)：这个类型的全部成员
