---
title: hashCode()
compat: java.util.Arrays#hashCode
---

# hashCode()

```java
public static int hashCode(int[] array)
public static int hashCode(Object[] array)
public static int hashCode(boolean[] array)
```

## 描述

`Arrays` 的 **`hashCode`** 按**内容**算哈希：内容相同的两个数组得到相同的值。数组自己的 `hashCode()` 是从 `Object` 继承的身份哈希：只认对象本身，同一个内容每次运行都可能不同。

共 9 个重载：8 个基本类型 + `Object[]`。

算法与 `List.hashCode()` 同源：从 `1` 出发，逐个元素做 `31 * result + 元素哈希`，`boolean` 用 `1231`（`true`）和 `1237`（`false`）。所以 `{1, 2, 3}` 的哈希可以手算：

```text
result = 1
result = 31 * 1  + 1 = 32
result = 31 * 32 + 2 = 994
result = 31 * 994 + 3 = 30817
```

三条规则，都是为了能和 {{Jref java.util.Arrays#equals}} 结对使用：

- `Arrays.equals(a, b)` 为 `true` 时，`Arrays.hashCode(a)` 必须等于 `Arrays.hashCode(b)`。反过来不成立：哈希相同不代表内容相同，不同内容碰巧算出同一个数很正常。
- `null` 返回 `0`；空数组返回 `1`（一次循环都没进）。
- **对象数组只算一层**：元素是数组时用的是它的身份哈希（只看是不是同一个对象），两个内容相同的内层数组会算出不同的值。要按「里面装了什么」算，用 {{Jref java.util.Arrays#deepHashCode}}。

对基本类型数组，返回值与在一个按相同顺序包含对应包装类实例（`Boolean`、`Byte`、`Character`、`Double`、`Float`、`Integer`、`Long`、`Short`）的 `List` 上调用 `hashCode()` 得到的值相同。对 `Object[]`，返回值等于 `Arrays.asList(array).hashCode()`（`array` 为 `null` 时返回 `0`）。因为内层数组按身份而非内容参与哈希，`Object[]` 中直接或间接地包含自身作为元素时，调用本方法也是可接受的。

典型用途是把数组当作 `HashMap` / `HashSet` 的键的一部分。直接 `map.put(arr, v)` 是拿身份哈希定位：两个内容相同的数组是不同对象，会落在不同的桶里，取不出来。换成 `Arrays.hashCode` 算出的值当键（或者干脆别用数组当键）才符合预期。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要计算其基于内容的哈希码的数组。<code>null</code> 返回 <code>0</code>（不是抛异常）。</dd>
</dl>

## 返回值

返回 `array` 的基于内容的哈希码，类型为 `int`，由数组内容决定；`array` 为 `null` 时返回 `0`，空数组返回 `1`。9 个重载（8 个基本类型 + `Object[]`）的返回值规则一致。

## 示例

**内容相同则哈希相同**

<!-- doctest java/util/Arrays/Compare.java#hash-code -->
```java
int[] h1 = {1, 2, 3};
int[] h2 = {1, 2, 3};
int[] h3 = {1, 2, 4};
System.out.println("内容相同哈希相同: " + (Arrays.hashCode(h1) == Arrays.hashCode(h2)));
// => 内容相同哈希相同: true
System.out.println("内容不同哈希不同: " + (Arrays.hashCode(h1) != Arrays.hashCode(h3)));
// => 内容不同哈希不同: true
System.out.println("Arrays.hashCode(h1) -> " + Arrays.hashCode(h1));
// => Arrays.hashCode(h1) -> 30817
System.out.println("h1.hashCode() 是 identity，与内容无关: " + (h1.hashCode() != Arrays.hashCode(h1)));
// => h1.hashCode() 是 identity，与内容无关: true
```
<!-- /doctest -->

第三行打印的 `30817` 就是上面手算的结果；最后一行说明数组自己的 `hashCode()` 与内容无关。

## 版本兼容性

{{Compat java.util.Arrays#hashCode-int, java.util.Arrays#hashCode-byte, java.util.Arrays#hashCode-char, java.util.Arrays#hashCode-long, java.util.Arrays#hashCode-float, java.util.Arrays#hashCode-short, java.util.Arrays#hashCode-Object, java.util.Arrays#hashCode-double, java.util.Arrays#hashCode-boolean}}

## 参见

- {{Jref java.util.Arrays#deepHashCode}} —— 多维数组的递归哈希
- {{Jref java.util.Arrays#equals}} —— 与哈希配套的内容比较
- {{Jref java.util.Arrays#toString}} —— 哈希冲突时打印出来看内容
