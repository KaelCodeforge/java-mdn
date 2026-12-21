---
title: valueOf()
compat: java.lang.Double#valueOf
---

# valueOf()

```java
public static Double valueOf(String string)
public static Double valueOf(double value)
```

## 描述

把字符串或原始 `double` 值转成 `Double` 对象。两个重载分别对应文本框解析和自动装箱两条路径：

### valueOf(String)

返回一个包装了字符串所表示数值的 `Double` 对象，效果等同于 `new Double(Double.parseDouble(string))`。解析规则与 `Double.parseDouble` 完全相同：忽略首尾空白，接受 `NaN`、`Infinity`、十进制、十六进制浮点和 `f` / `d` 后缀，不接受数字间下划线；输入不合法时抛 `NumberFormatException`，字符串为 `null` 时抛 `NullPointerException`。文档也提醒：字符串直接舍入到 `double`，不会经过 `float` 中转。

### valueOf(double)

返回表示该 `double` 值的 `Double` 实例，也是自动装箱走的方法。官方建议不需要新对象时优先用它而不是构造器 `new Double(double)`：实现可以缓存常用值以节省空间与时间。比较两个 `Double` 的数值一律用 `equals`，不要用 `==`，因为 `==` 比较的是对象引用。

需要把结果作为本地化文本展示时用 `java.text.NumberFormat`；要把字符串转成原始 `double` 而不要对象时直接调用 `Double.parseDouble`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>原始 <code>double</code> 重载要装箱的数值。</dd>
</dl>

## 返回值

返回 `Double`：

- `valueOf(String)` 返回包装了字符串所表示数值的 `Double` 对象，永远不会返回 `null`。
- `valueOf(double)` 返回表示给定 `double` 值的 `Double` 对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `valueOf(String)` 的字符串为 `null` | `NullPointerException` |
| `valueOf(String)` 的字符串不是可解析的数字 | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#valueOf-basic -->
```java
System.out.println("Double.valueOf(\"3.14\") = " + Double.valueOf("3.14"));
// => Double.valueOf("3.14") = 3.14
System.out.println("Double.valueOf(\" 2.5 \") = " + Double.valueOf(" 2.5 "));
// => Double.valueOf(" 2.5 ") = 2.5
System.out.println("Double.valueOf(\"1.0d\") = " + Double.valueOf("1.0d"));
// => Double.valueOf("1.0d") = 1.0
System.out.println("Double.valueOf(\"0x1.8p1\") = " + Double.valueOf("0x1.8p1"));
// => Double.valueOf("0x1.8p1") = 3.0
System.out.println("Double.valueOf(\"NaN\").isNaN() = " + Double.valueOf("NaN").isNaN());
// => Double.valueOf("NaN").isNaN() = true
System.out.println("Double.valueOf(\"-Infinity\") = " + Double.valueOf("-Infinity"));
// => Double.valueOf("-Infinity") = -Infinity
System.out.println("Double.valueOf(3.14) = " + Double.valueOf(3.14));
// => Double.valueOf(3.14) = 3.14
System.out.println("valueOf(double) 与 new Double 相等: "
        + Double.valueOf(3.14).equals(new Double(3.14)));
// => valueOf(double) 与 new Double 相等: true
System.out.println("+0.0 与 -0.0 equals = " + Double.valueOf(0.0).equals(Double.valueOf(-0.0)));
// => +0.0 与 -0.0 equals = false
```
<!-- /doctest -->

**异常输入**

<!-- doctest java/lang/Double/DoubleJob32.java#valueOf-exceptions -->
```java
try {
    Double.valueOf("abc");
} catch (NumberFormatException ex) {
    System.out.println("Double.valueOf(\"abc\") -> " + ex.getClass().getName());
// => Double.valueOf("abc") -> java.lang.NumberFormatException
    System.out.println("消息: " + ex.getMessage());
// => 消息: For input string: "abc"
}
try {
    Double.valueOf((String) null);
} catch (NullPointerException ex) {
    System.out.println("Double.valueOf((String) null) -> " + ex.getClass().getName());
// => Double.valueOf((String) null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#valueOf-String, java.lang.Double#valueOf-double}}

## 参见

- {{Jref java.lang.Double#parseDouble}}：返回原始 `double` 的解析方法
- {{Jref java.lang.Double#toString}}：把 `Double` 对象转回字符串
- {{Jref java.lang.Double#equals}}：判断两个 `Double` 的数值是否相等
- [`Double`](../index.md) —— 这个类型的全部成员
