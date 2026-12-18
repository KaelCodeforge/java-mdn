---
title: deepHashCode()
compat: java.util.Arrays#deepHashCode
---

# deepHashCode()

```java
public static int deepHashCode(Object[] array)
```

## 描述

`Arrays` 的 **`deepHashCode`** 按**深层内容**算哈希：元素还是数组时，就钻进去接着算。

为什么要专门有这么一个方法？因为 {{Jref java.util.Arrays#deepEquals}} 判断两个数组相等时是逐层钻进去比的，而「两个对象相等，哈希值就必须相同」是这个语言里所有哈希容器的前提。一层版 `Arrays.hashCode` 碰到内层数组只看它是不是同一个对象，两个内容一样的数组会算出不同的数，就和 `deepEquals` 的结论打架了。

外层算法与 {{Jref java.util.Arrays#hashCode}} 相同（`31 * result + e`），区别只在元素 `e` 是数组时：一层版拿的是这个内层数组的**身份哈希**（按「是不是同一个对象」算，不看里面装了什么），`deepHashCode` 钻进去按内容算。

所以这两个方法要**配对用**：比较用 `deepEquals`、哈希却用一层版 `Arrays.hashCode`，就会出现「明明相等、哈希却不同」的情况。这样的数组放进 `HashSet`、或者当 `HashMap` 的键，放进去之后按内容再也找不回来。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要算哈希的数组，只接受 <code>Object[]</code>。为 <code>null</code> 时返回 <code>0</code>。</dd>
</dl>

## 返回值

返回一个 `int` 哈希值。`array` 为 `null` 时返回 `0`。

| 输入 | 与 `hashCode` 的关系 |
|---|---|
| 一维 `Object[]`（元素不是数组） | 完全等价 |
| 元素是内层数组 | `hashCode` 用内层数组的身份哈希，两个内容相同的数组会算出不同结果；`deepHashCode` 钻进去算，结果相同 |
| `null` | 返回 `0` |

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

`d1` 和 `d2` 的内层是两组新造出来的 `int[]`，内容一样但是四个不同的对象。`Arrays.hashCode` 到内层只能拿到身份哈希，两个结果几乎必然不同；`deepHashCode` 钻进去按内容算，所以相等。第二行还验证了同一批数组上两种算法算出的值本身就不一样——「只看一层」和「看进去」是两套算法。

## 版本兼容性

{{Compat java.util.Arrays#deepHashCode}}

## 参见

- {{Jref java.util.Arrays#deepEquals}} —— 唯一与这个哈希配套的比较方法
- {{Jref java.util.Arrays#hashCode}} —— 一维数组用它
- {{Jref java.util.Arrays#deepToString}} —— 深层内容的打印
