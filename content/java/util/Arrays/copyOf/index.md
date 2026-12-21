---
title: copyOf()
compat: java.util.Arrays#copyOf
---

# copyOf()

```java
public static int[] copyOf(int[] original, int newLength)
public static <T> T[] copyOf(T[] original, int newLength)
public static <T, U> T[] copyOf(U[] original, int newLength, Class<? extends T[]> newType)
```

## 描述

`Arrays` 的 **`copyOf`** 按指定的新长度复制数组：新长度比原来大就**补默认值**，比原来小就**截断**。它永远返回一个新数组，原数组不动。

对所有重载，在原数组和新数组中都有效的下标，两个数组包含相同的值；只在新数组里有效、原数组里没有的下标，新数组填入默认值（`null`、`false` 或相应数值/字符类型的零值）。这样的下标存在当且仅当 `newLength` 大于原数组长度。

共 10 个重载：8 个基本类型（`int` / `long` / `short` / `char` / `byte` / `float` / `double` / `boolean`）各一个，加引用类型数组 `T[]` 版和带目标类型的泛型版。

- 基本类型重载（如 `copyOf(int[], int)`）：按新长度复制并补该类型的零值或截断。具体补的值：`boolean` 补 `false`，`byte` 补 `(byte)0`，`short` 补 `(short)0`，`int` 补 `0`，`long` 补 `0L`，`float` 补 `0f`，`double` 补 `0d`，`char` 补 `'\u0000'`（null 字符）。
- `copyOf(T[], int)`：复制 `T[]`，同样按新长度补 `null` 或截断；结果数组与原数组的运行时类完全相同。类型参数 `T` 是数组中对象的类。
- `copyOf(U[], int, Class<? extends T[]>)`：用来改变数组的运行时类型。`String[]` 和 `Object[]` 是协变关系，但 `Object[]` 里装的仍是 `String` 时，只有用这个方法才能得到真正声明为 `Object[]` 的数组（`String[]` 直接赋给 `Object[]` 变量只是引用转换，运行时类型还是 `String[]`）。类型参数 `U` 是原数组中对象的类，`T` 是返回数组中对象的类；结果数组的运行时类是 `newType`。

对象数组只复制**引用**，不复制元素本身：`String[]` 复制完两个数组指向同一批 `String` 对象。因为 `String` 不可变，这没问题；如果元素是可变对象，改一个数组里的元素会同时影响另一个。

## 参数

<dl class="api-list">
<dt><code>original</code></dt>
<dd>原数组。为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>newLength</code></dt>
<dd>新数组的长度。可以比原数组长（补默认值），也可以短（截断）。负数抛 <code>NegativeArraySizeException</code>。</dd>
<dt><code>newType</code></dt>
<dd>只有泛型版有：新数组的运行时类型，用 <code>Object[].class</code> 这样的写法传。</dd>
</dl>

## 返回值

返回一个**新数组**，长度正好是 `newLength`：

- `copyOf(int[], int)` 及各个基本类型重载：返回对应的基本类型数组。
- `copyOf(T[], int)`：返回 `T[]`，运行时类与原数组完全相同。
- `copyOf(U[], int, Class<? extends T[]>)`：返回运行时类型为 `newType` 的 `T[]`。

| 情况 | 新数组内容 |
|---|---|
| `newLength > original.length` | 前 `original.length` 个照抄，多出来的位置填默认值：`0` / `'\u0000'` / `false` / `null` |
| `newLength == original.length` | 完整副本，内容一样但对象不同 |
| `newLength < original.length` | 只留前 `newLength` 个，后面的丢掉 |
| `newLength == 0` | 空数组，不是 `null` |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `newLength` 为负数 | `NegativeArraySizeException` |
| `original` 为 `null` | `NullPointerException` |
| 仅三参数重载：从 `original` 复制出的元素，其运行时类型不能存入 `newType` 类的数组 | `ArrayStoreException` |

## 示例

**扩容：多出来的位置补默认值**

<!-- doctest java/util/Arrays/CopyFill.java#copy-of-grow -->
```java
int[] small = {1, 2, 3};
int[] big = Arrays.copyOf(small, 5);
System.out.println("扩到 5 个: " + Arrays.toString(big));
// => 扩到 5 个: [1, 2, 3, 0, 0]
```
<!-- /doctest -->

这是「数组长度固定」的标准解法：容量不够就 `copyOf` 一个更大的，再把引用指过去。

**缩容：截断，原数组不变**

<!-- doctest java/util/Arrays/CopyFill.java#copy-of-shrink -->
```java
int[] cut = Arrays.copyOf(small, 2);
System.out.println("缩到 2 个: " + Arrays.toString(cut));
// => 缩到 2 个: [1, 2]
System.out.println("原数组没变: " + Arrays.toString(small));
// => 原数组没变: [1, 2, 3]
```
<!-- /doctest -->

`copyOf` 不修改 `small`，所以「原数组没变」那行输出 `[1, 2, 3]`。

**换一个数组类型**

<!-- doctest java/util/Arrays/CopyFill.java#copy-of-type -->
```java
String[] strs = {"a"};
Object[] objs = Arrays.copyOf(strs, 2, Object[].class);
System.out.println("换个数组类型: " + Arrays.toString(objs));
// => 换个数组类型: [a, null]
System.out.println("得到的是 Object[]: " + (objs instanceof Object[]));
// => 得到的是 Object[]: true
```
<!-- /doctest -->

`String[]`（长度 1）复制成 `Object[]`（长度 2），第 2 个位置补 `null`。这个重载在泛型代码里把"元素类型为 `U`"的数组转成"元素类型为 `T`"的数组时用得上。

## 版本兼容性

{{Compat java.util.Arrays#copyOf-T-int, java.util.Arrays#copyOf-int-int, java.util.Arrays#copyOf-byte-int, java.util.Arrays#copyOf-char-int, java.util.Arrays#copyOf-long-int, java.util.Arrays#copyOf-float-int, java.util.Arrays#copyOf-short-int, java.util.Arrays#copyOf-double-int, java.util.Arrays#copyOf-boolean-int, java.util.Arrays#copyOf-T-int-Class}}

## 参见

- {{Jref java.util.Arrays#copyOfRange}} —— 复制其中一段，`to` 可以越过数组末尾
- {{Jref java.util.Arrays#fill}} —— 复制之后给新数组填初值
- {{Jref java.util.Arrays#sort}} —— 想在副本上排序，先 `copyOf`
