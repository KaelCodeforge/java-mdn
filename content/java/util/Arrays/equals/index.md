---
title: equals()
compat: java.util.Arrays#equals
---

# equals()

```java
public static boolean equals(int[] array, int[] otherArray)
public static boolean equals(Object[] array, Object[] otherArray)
public static boolean equals(boolean[] array, boolean[] otherArray)
```

## 描述

`Arrays` 的 **`equals`** 按**内容**比较两个数组：元素类型、长度、逐位比较都一致才返回 `true`。数组自己的 `equals` 是从 `Object` 继承来的，比的是引用，所以永远别用。

共 9 个重载：8 个基本类型 + `Object[]`，一个类型一个方法——因为 `int[]` 不是 `Object[]`，套不进泛型。所有重载的语义一致，可以统一看待：两个数组都包含相同数量的元素，且所有对应位置的元素都相等时，才认为两个数组相等；换句话说，即包含相同元素且顺序相同。两个数组引用都为 `null` 时也视为相等。对于 `Object[]`，两个对象 `e1` 和 `e2` 相等是指 `(e1 == null ? e2 == null : e1.equals(e2))`。

两条容易踩的边界：

- **对象数组只比一层**。`Object[] a = {new int[]{1}}`、`Object[] b = {new int[]{1}}`，`Arrays.equals(a, b)` 是 `false`——内层数组用的是 `equals`，也就是比引用。要递归比到底，用 {{Jref java.util.Arrays#deepEquals}}。
- **`double[]` / `float[]` 的相等规则跟着包装类的 `equals` 走**：`NaN` 与 `NaN` 视为相等，`0.0` 与 `-0.0` 视为**不**相等。这和 `==` 运算符的规则正好相反（`0.0 == -0.0` 是 `true`，`NaN == NaN` 是 `false`）。

## 参数

<dl class="api-list">
<dt><code>array</code> / <code>otherArray</code></dt>
<dd>要比较的两个数组。允许为 <code>null</code>：两个都是 <code>null</code> 返回 <code>true</code>，只有一个是 <code>null</code> 返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `true` 或 `false`：`true` 表示两个数组**内容和顺序完全一致**，否则 `false`。8 个基本类型重载与 `equals(Object[], Object[])` 的返回值规则相同；判定顺序是：先看是否同一个引用，再看是否有一个为 `null`，再比长度，最后逐个元素比。

| 情况 | 结果 |
|---|---|
| 同一个数组对象（`equals(array, array)`） | `true` |
| 两者都 `null` | `true` |
| 只有一个 `null` | `false` |
| 长度不同 | `false`（不需要比较元素） |
| 元素顺序不同 | `false` |
| 内容与顺序都相同 | `true` |

## 示例

**别在数组上用 `equals`**

<!-- doctest java/util/Arrays/Compare.java#equals-vs-array -->
```java
int[] a = {1, 2, 3};
int[] b = {1, 2, 3};
System.out.println("a.equals(b) -> " + a.equals(b) + "（Object.equals 比引用）");
// => a.equals(b) -> false（Object.equals 比引用）
System.out.println("a == b -> " + (a == b));
// => a == b -> false
System.out.println("Arrays.equals(a, b) -> " + Arrays.equals(a, b));
// => Arrays.equals(a, b) -> true
```
<!-- /doctest -->

`a` 和 `b` 内容一模一样，`a.equals(b)` 却是 `false`：`int[]` 没有覆写 `Object.equals`，比的是 `this == other`。

**长度和顺序都影响结果**

<!-- doctest java/util/Arrays/Compare.java#equals-length -->
```java
System.out.println("长度不同 -> " + Arrays.equals(new int[] {1}, new int[] {1, 2}));
// => 长度不同 -> false
System.out.println("顺序不同 -> " + Arrays.equals(new int[] {1, 2}, new int[] {2, 1}));
// => 顺序不同 -> false
```
<!-- /doctest -->

**`null` 安全**

<!-- doctest java/util/Arrays/Compare.java#null-safe -->
```java
int[] none = null;
System.out.println("两个 null -> " + Arrays.equals(none, null));
// => 两个 null -> true
System.out.println("一个 null -> " + Arrays.equals(none, a));
// => 一个 null -> false
```
<!-- /doctest -->

不用先判 `null` 是 `Arrays.equals` 相对 `a.equals(b)` 的额外好处：手写循环比较时，`a == null` 的情况很容易漏判。

## 版本兼容性

{{Compat java.util.Arrays#equals-int-int, java.util.Arrays#equals-byte-byte, java.util.Arrays#equals-char-char, java.util.Arrays#equals-long-long, java.util.Arrays#equals-float-float, java.util.Arrays#equals-short-short, java.util.Arrays#equals-Object-Object, java.util.Arrays#equals-double-double, java.util.Arrays#equals-boolean-boolean}}

## 参见

- {{Jref java.util.Arrays#deepEquals}} —— 多维数组的递归比较
- {{Jref java.util.Arrays#hashCode}} —— 与 `equals` 配套的哈希，改了一方就要改另一方
- {{Jref java.util.Arrays#toString}} —— 比较结果不符时把数组打印出来看
