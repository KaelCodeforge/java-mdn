---
title: compareTo()
compat: java.lang.Comparable#compareTo
---

# compareTo()

```java
int compareTo(T value)
```

## 描述

比较本对象与指定对象的顺序。当本对象小于、等于、大于指定对象时，分别返回负整数、零、正整数。

上述叙述中，`sgn(expression)` 表示数学上的**符号函数**（signum），按 `expression` 的值分别为负、零、正时返回 `-1`、`0` 或 `1`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的对象。</dd>
</dl>

## 返回值

`int` 类型的负整数、零或正整数，分别表示本对象小于、等于、大于 `value`。只有符号有约定，数值大小不作约定。

## 异常

- `NullPointerException` —— 指定对象为 `null`。
- `ClassCastException` —— 指定对象的类型使两者无法比较。

**实现约束**（`sgn` 为符号函数）：

1. 对任意 `x`、`y`，`sgn(x.compareTo(y)) == -sgn(y.compareTo(x))`。这蕴含 `x.compareTo(y)` 抛异常当且仅当 `y.compareTo(x)` 抛异常。
2. 可传递：`x.compareTo(y) > 0` 且 `y.compareTo(z) > 0` 蕴含 `x.compareTo(z) > 0`。
3. 对任意 `z`，`x.compareTo(y) == 0` 蕴含 `sgn(x.compareTo(z)) == sgn(y.compareTo(z))`。

另外强烈建议（但**不**是严格要求）`(x.compareTo(y) == 0) == (x.equals(y))`。一般来说，任何实现了 `Comparable` 接口却违反此条件的类都应明确说明这一事实，推荐的说法是：`Note: this class has a natural ordering that is inconsistent with equals.`（注意：此类的自然顺序与 equals 不一致。）

## 示例

<!-- doctest java/lang/Comparable/ComparableBasics.java#compareto -->
```java
System.out.println("\"apple\".compareTo(\"fig\") = " + "apple".compareTo("fig") + "（码点差，负数表示在前）");
// => "apple".compareTo("fig") = -5（码点差，负数表示在前）
System.out.println("\"fig\".compareTo(\"apple\") = " + "fig".compareTo("apple"));
// => "fig".compareTo("apple") = 5
String[] words = {"pear", "apple", "fig"};
Arrays.sort(words);
System.out.println("Arrays.sort 就是反复调它：" + Arrays.toString(words));
// => Arrays.sort 就是反复调它：[apple, fig, pear]
```
<!-- /doctest -->

**参见**：`java.util.Comparator` —— 外挂的比较器，一个类可以有多个，不必修改类（本站的 `java.util` 包尚未收录）

## 版本兼容性

{{Compat java.lang.Comparable#compareTo}}
