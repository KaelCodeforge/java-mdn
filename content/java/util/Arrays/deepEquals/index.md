---
title: deepEquals()
compat: java.util.Arrays#deepEquals
---

# deepEquals()

```java
public static boolean deepEquals(Object[] array, Object[] otherArray)
```

## 描述

`Arrays` 的 **`deepEquals`** 递归比较两个 `Object[]`：元素本身又是数组时，继续往里比，直到每层都是「真值」为止。{{Jref java.util.Arrays#equals}} 只比一层，遇到二维数组就会给出「错误」的 `false`。

「运行时类型相同」是递归的前提：`Object[] a = {new int[]{1}}` 和 `Object[] b = {new long[]{1}}`，内层内容看似一样，类型不同，直接按对象 `equals` 比，结果是 `false`。

对象数组里混着非数组元素时，比较退化为 `equals`，所以给自定义类型配好 `equals` / `hashCode` 之后，`deepEquals` 才能给出正确结果——它自己不发明比较规则。

## 参数

<dl class="api-list">
<dt><code>array</code> / <code>otherArray</code></dt>
<dd>要比较的两个数组，只接受 <code>Object[]</code>（<code>int[]</code> 编译不过，<code>int[][]</code> 可以）。允许为 <code>null</code>。</dd>
</dl>

## 返回值

`true` / `false`，规则与 `Arrays.equals` 相同（先比引用、再判 `null`、再比长度），只在**逐个元素比较**这一步升级：元素都是数组且**运行时类型相同**时递归调用自己，否则用元素的 `equals`。

| 输入 | 结果 |
|---|---|
| 两个 `null` | `true` |
| 一维内容相同的 `Object[]` | `true`（和 `Arrays.equals` 一致） |
| 二维内容相同的 `int[][]` | `true`（`Arrays.equals` 会给 `false`） |
| 内层长度不同 | `false` |
| 元素用 `equals` 不相等 | `false` |

## 示例

**二维数组：`equals` 和 `deepEquals` 的分水岭**

<!-- doctest java/util/Arrays/Compare.java#deep-equals -->
```java
Object[] x = {new int[] {1, 2}, new int[] {3}};
Object[] y = {new int[] {1, 2}, new int[] {3}};
System.out.println("Arrays.equals(x, y) -> " + Arrays.equals(x, y) + "（内层数组还是比引用）");
// => Arrays.equals(x, y) -> false（内层数组还是比引用）
System.out.println("Arrays.deepEquals(x, y) -> " + Arrays.deepEquals(x, y));
// => Arrays.deepEquals(x, y) -> true
```
<!-- /doctest -->

`x` 和 `y` 是两个新造的 `Object[]`，内层的 `int[]` 也各是各的引用。`Arrays.equals` 在内层拿到的是两个不同的数组对象，按引用比，`false`；`deepEquals` 走进内层逐个数比，`true`。

## 版本兼容性

{{Compat java.util.Arrays#deepEquals}}

## 参见

- {{Jref java.util.Arrays#equals}} —— 一维比较用这个，更快
- {{Jref java.util.Arrays#deepHashCode}} —— 递归比较配套的递归哈希
- {{Jref java.util.Arrays#deepToString}} —— 比较不符时把两边的深层内容打印出来
