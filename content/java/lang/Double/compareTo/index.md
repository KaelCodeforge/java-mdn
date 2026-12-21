---
title: compareTo()
compat: java.lang.Double#compareTo
---

# compareTo()

```java
public int compareTo(Double anotherDouble)
```

## 描述

按数值比较两个 `Double` 对象的大小。它实现 `Comparable<Double>` 的自然顺序，内部直接委托给 `Double.compare(value, anotherDouble.value)`。

与 Java 语言对原始 `double` 的数值比较运算符（`<`、`<=`、`==`、`>=`、`>`）相比，本方法的比较有**两处不同**：

- `Double.NaN` 被视为与自身相等，并且大于其他所有 `double` 值（包括 `Double.POSITIVE_INFINITY`）。
- `0.0d` 被视为大于 `-0.0d`。

这两条保证了本方法强加给 `Double` 对象的自然顺序与 `equals` 一致：`compareTo` 返回 `0` 当且仅当 `equals` 为 `true`。因此 `Double` 可以安全地用作有序集合、有序映射的键或交给 `Collections.sort` / `Arrays.sort` 排序。

## 参数

<dl class="api-list">
<dt><code>anotherDouble</code></dt>
<dd>要被比较的 <code>Double</code> 对象，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：如果 `anotherDouble` 在数值上等于这个 `Double`，返回 `0`；如果这个 `Double` 小于 `anotherDouble`，返回小于 `0` 的值；如果大于，返回大于 `0` 的值。`NaN` 等于自身且大于一切其他值，`0.0` 大于 `-0.0`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `anotherDouble` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#compareTo-basic -->
```java
Double one = new Double(1.5);
Double two = new Double(2.5);
System.out.println("1.5 compareTo 2.5 = " + one.compareTo(two));
// => 1.5 compareTo 2.5 = -1
System.out.println("2.5 compareTo 1.5 = " + two.compareTo(one));
// => 2.5 compareTo 1.5 = 1
System.out.println("1.5 compareTo 1.5 = " + one.compareTo(new Double(1.5)));
// => 1.5 compareTo 1.5 = 0
```
<!-- /doctest -->

`NaN` 与带符号零的规则：

<!-- doctest java/lang/Double/DoubleJob31.java#compareTo-special -->
```java
System.out.println("NaN compareTo NaN = " + new Double(Double.NaN).compareTo(new Double(Double.NaN)));
// => NaN compareTo NaN = 0
System.out.println("NaN compareTo POSITIVE_INFINITY = "
        + new Double(Double.NaN).compareTo(new Double(Double.POSITIVE_INFINITY)));
// => NaN compareTo POSITIVE_INFINITY = 1
System.out.println("+0.0 compareTo -0.0 = " + new Double(0.0).compareTo(new Double(-0.0)));
// => +0.0 compareTo -0.0 = 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#compareTo}}

## 参见

- {{Jref java.lang.Double#compare}}：直接比较两个原始 `double`
- {{Jref java.lang.Double#equals}}：与自然顺序一致的相等判断
- [`Double`](../index.md) —— 这个类型的全部成员
