---
title: nullsLast()
compat: java.util.Comparator#nullsLast
---

# nullsLast()

```java
public static Comparator<T> nullsLast(java.util.Comparator<? super T> comparator)
```

## 描述

`Comparator` 的 **`nullsLast`** 方法把一个普通比较器包装成「对 `null` 友好」的比较器：它认为 `null` **大于**任何非 `null` 值，于是排序时所有 `null` 都排到最后面；两个非 `null` 值仍交给给定的比较器决定顺序。如果传入的比较器可序列化，返回的比较器也可序列化。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用来比较非 <code>null</code> 值的比较器。可以为 <code>null</code>：此时返回的比较器把所有非 <code>null</code> 值都视为相等。</dd>
</dl>

## 返回值

返回 `Comparator<T>`：认为 `null` 大于非 `null`，非 `null` 值之间用传入的比较器比较。具体规则：

| 两个参数 | 结果 |
|---|---|
| 都是 `null` | 视为相等，返回 `0` |
| 一个是 `null`、一个非 `null` | `null` 较大 |
| 都是非 `null` 且 `comparator` 非 `null` | 委托给 `comparator` |
| 都是非 `null` 且 `comparator` 为 `null` | 视为相等，返回 `0` |

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#nullsLast-basic -->
```java
List<String> withNull2 = words("pear", null, "fig", "apple");
Comparator<String> nullsLast = Comparator.nullsLast(Comparator.naturalOrder());
Collections.sort(withNull2, nullsLast);
System.out.println("非 null 升序、null 在后 -> " + withNull2);
// => 非 null 升序、null 在后 -> [apple, fig, pear, null]
System.out.println("compare(null, null) -> " + nullsLast.compare(null, null));
// => compare(null, null) -> 0
System.out.println("compare(\"a\", null) -> " + nullsLast.compare("a", null));
// => compare("a", null) -> -1
Comparator<String> nullsLastNoOrder = Comparator.nullsLast(null);
List<String> anyOrder2 = words("pear", null, "fig", null, "apple");
Collections.sort(anyOrder2, nullsLastNoOrder);
System.out.println("comparator 为 null 时非 null 视为相等（稳定排序保持原序）-> " + anyOrder2);
// => comparator 为 null 时非 null 视为相等（稳定排序保持原序）-> [pear, fig, apple, null, null]
System.out.println("非 null 之间 compare -> " + nullsLastNoOrder.compare("pear", "fig"));
// => 非 null 之间 compare -> 0
```
<!-- /doctest -->

注意 `naturalOrder()` 自己遇到 `null` 会抛 `NullPointerException`；用 `nullsLast` 包一层之后，`null` 在这些比较器比较之前就被拦截处理掉了。要把 `null` 放到最前，见 {{Jref java.util.Comparator#nullsFirst}}。

## 版本兼容性

{{Compat java.util.Comparator#nullsLast}}

## 参见

- {{Jref java.util.Comparator#nullsFirst}} —— 把 `null` 排在最前
- {{Jref java.util.Comparator#naturalOrder}} —— 可被包装的自然顺序比较器
- [`Comparator`](../index.md) —— 这个类型的全部成员
