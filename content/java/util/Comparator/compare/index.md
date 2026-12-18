---
title: compare()
compat: java.util.Comparator#compare
---

# compare()

```java
public abstract int compare(T value, T other)
```

## 描述

`Comparator` 的 **`compare`** 方法比较两个参数以确定先后：第一个参数小于、等于、大于第二个参数时，分别返回负数、`0` 或正数。排序方法（如 `Collections.sort`、`Arrays.sort`）和有序集合就是靠这个返回值的符号来排定元素顺序的。

### 实现者必须遵守的约定

设 `sgn(expression)` 是取符号函数：表达式为负、零、正时分别得到 `-1`、`0`、`1`。实现类必须保证下面的性质对任意 `x`、`y`、`z` 成立，否则 `Collections.sort`、`TreeSet` 等依赖比较器的结构会给出错误结果甚至死循环：

| 性质 | 要求 |
|---|---|
| 反对称 | `sgn(compare(x, y)) == -sgn(compare(y, x))`，这也意味着 `compare(x, y)` 抛异常当且仅当 `compare(y, x)` 抛异常 |
| 传递性 | `compare(x, y) > 0` 且 `compare(y, z) > 0` 时，必有 `compare(x, z) > 0` |
| 相等的一致性 | `compare(x, y) == 0` 时，对任意 `z` 都有 `sgn(compare(x, z)) == sgn(compare(y, z))` |

它并不严格要求 `(compare(x, y) == 0) == x.equals(y)` 成立，但一旦不成立，比较器应在文档里明说，推荐的措辞是「注意：此比较器施加的排序与 equals 不一致」。详见 {{Jref java.util.Comparator#equals}}。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个待比较的对象。</dd>
<dt><code>other</code></dt>
<dd>第二个待比较的对象。</dd>
</dl>

## 返回值

返回 `int`：**负数**表示 `value` 排在 `other` 之前，**`0`** 表示两者并列，**正数**表示 `value` 排在 `other` 之后。排序只关心返回值的符号，不关心绝对值大小；写实现时用 `Integer.compare`、`Long.compare` 这类方法比直接相减更安全，可以避免溢出把符号弄反。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 某个参数为 `null`，且该比较器不允许 `null` 参数 | `NullPointerException` |
| 参数的类型让该比较器无法比较 | `ClassCastException` |

## 示例

**负、零、正三种结果与排序**

<!-- doctest java/util/Comparator/ComparatorBasics.java#compare-basic -->
```java
Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
System.out.println("compare(\"pear\", \"fig\") -> " + byLength.compare("pear", "fig"));
// => compare("pear", "fig") -> 1
System.out.println("compare(\"fig\", \"pear\") -> " + byLength.compare("fig", "pear"));
// => compare("fig", "pear") -> -1
System.out.println("compare(\"fig\", \"fig\") -> " + byLength.compare("fig", "fig"));
// => compare("fig", "fig") -> 0
List<String> list = words("pear", "fig", "banana", "apple");
Collections.sort(list, byLength);
System.out.println("按长度升序 -> " + list);
// => 按长度升序 -> [fig, pear, apple, banana]
```
<!-- /doctest -->

**不允许 null 会抛异常，类型不匹配抛 ClassCastException**

<!-- doctest java/util/Comparator/ComparatorBasics.java#compare-null-and-cast -->
```java
Comparator<String> naive = (a, b) -> Integer.compare(a.length(), b.length());
try {
    naive.compare(null, "a");
} catch (NullPointerException e) {
    System.out.println("比较器不允许 null 时 -> " + e.getClass().getSimpleName());
// => 比较器不允许 null 时 -> NullPointerException
}
Comparator<String> nullFriendly = Comparator.nullsFirst(naive);
System.out.println("允许 null 的比较器 compare(null, \"a\") -> " + nullFriendly.compare(null, "a"));
// => 允许 null 的比较器 compare(null, "a") -> -1
Comparator<Object> raw = (a, b) -> ((Comparable<Object>) a).compareTo(b);
try {
    raw.compare("a", Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("类型无法互相比较时 -> " + e.getClass().getSimpleName());
// => 类型无法互相比较时 -> ClassCastException
}
```
<!-- /doctest -->

要让比较器容忍 `null`，用 {{Jref java.util.Comparator#nullsFirst}} 或 {{Jref java.util.Comparator#nullsLast}} 把普通比较器包一层。

## 版本兼容性

{{Compat java.util.Comparator#compare}}

## 参见

- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 用提取排序键的函数快速构造比较器
- {{Jref java.util.Comparator#thenComparing-Comparator}} —— 前一档相等时追加下一档比较
- [`Comparator`](../index.md) —— 这个类型的全部成员
