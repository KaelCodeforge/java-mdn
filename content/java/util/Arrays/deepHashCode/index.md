---
title: deepHashCode()
compat: java.util.Arrays#deepHashCode
---

# deepHashCode()

`Arrays` 的 **`deepHashCode`** 按**深层内容**算哈希：元素是数组时递归算下去。它是 {{Jref java.util.Arrays#deepEquals}} 的配套方法——deep 相等 ⇒ deep 哈希也相等，这正是 `hashCode` 契约要求的。

```java
public static int deepHashCode(Object[] a)
```

## 参数

<dl class="api-list">
<dt><code>a</code></dt>
<dd>要算哈希的数组，只接受 <code>Object[]</code>。为 <code>null</code> 时返回 <code>0</code>。</dd>
</dl>

## 返回值

一个 `int`。外层公式与 {{Jref java.util.Arrays#hashCode}} 相同（`31 * result + e`），唯一的区别是元素 `e` 是数组时，贡献的不是 `e` 的 identity 哈希，而是递归算出的**内容哈希**。

| 输入 | 与 `hashCode` 的关系 |
|---|---|
| 一维 `Object[]`（元素不是数组） | 完全等价 |
| 元素是内层数组 | `hashCode` 用内层数组的 identity 哈希，两个内容相同的数组算出不同结果；`deepHashCode` 递归算，结果相同 |
| `null` | 返回 `0` |

与 `deepEquals` 一样，**同一个类必须配对使用**：用 `deepEquals` 比较的多维数组，如果哈希却用一层版 `Arrays.hashCode`，就会出现"相等但哈希不同"的破约——放进 `HashSet` / `HashMap` 后按哈希定位不到。

## 示例

**内层数组参与哈希**

<!-- doctest java/util/Arrays/Compare.java#deep-hash-code -->
```java
Object[] d1 = {new int[] {1, 2}, new int[] {3}};
Object[] d2 = {new int[] {1, 2}, new int[] {3}};
System.out.println("内层数组也算内容: " + (Arrays.deepHashCode(d1) == Arrays.deepHashCode(d2)));
// => 内层数组也算内容: true
System.out.println("Arrays.hashCode(d1) 与 deepHashCode 不同: "
        + (Arrays.hashCode(d1) != Arrays.deepHashCode(d1)));
// => Arrays.hashCode(d1) 与 deepHashCode 不同: true
```
<!-- /doctest -->

`d1` 和 `d2` 的内层是两组新造的 `int[]`，`Arrays.hashCode` 在内层只能拿到 identity 哈希，两个结果几乎必然不同；`deepHashCode` 递归到内容，结果相同。同一批数组上两种哈希算出的值也不同（第二行），说明"一层"和"深层"根本是两种算法。

## 版本兼容性

{{Compat java.util.Arrays#deepHashCode}}

## 参见

- {{Jref java.util.Arrays#deepEquals}} —— 唯一与这个哈希配套的比较方法
- {{Jref java.util.Arrays#hashCode}} —— 一维数组用它
- {{Jref java.util.Arrays#deepToString}} —— 深层内容的打印
