---
title: toArray()
compat: java.util.Set#toArray
---

# toArray()

```java
public abstract Object[] toArray()
public abstract T[] toArray(T[] array)
```

## 描述

返回一个包含这个 set 所有元素的数组。如果这个 set 对迭代器返回元素的顺序有任何保证，那么本方法必须按相同的顺序返回元素。这个方法是基于数组的 API 与基于集合的 API 之间的桥梁。

两个重载的行为如下：

- **`toArray()`**：返回 `Object[]`。返回的数组是“安全”的：set 不会保留对它的引用（即使 set 内部由数组支撑，也必须新分配一个数组），调用方可以随意修改返回的数组，不会影响 set。
- **`toArray(T[] array)`**：返回数组的运行时类型与传入数组相同。如果 set 放得进传入的数组，元素就直接放进它并返回同一个数组；否则按传入数组的运行时类型和新的大小分配一个新数组。如果放得下且还有空余（数组比 set 长），紧跟在 set 末尾之后的那一个元素会被置为 `null`，这可以在调用方确定 set 不含 `null` 元素时用来判断 set 的长度。

`toArray(T[] array)` 除了像 `toArray()` 一样充当桥梁，还允许精确控制输出数组的运行时类型，在某些情况下可以节省分配开销。例如，已知一个 set 只包含字符串时，可以这样把它倒进一个新分配的字符串数组：

```java
String[] y = x.toArray(new String[0]);
```

注意 `toArray(new Object[0])` 在功能上与 `toArray()` 完全相同。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>用于存放 set 元素的数组（仅 <code>toArray(T[])</code> 重载）：如果它足够大，元素就存进这个数组；否则会分配一个与之运行时类型相同的新数组。</dd>
</dl>

## 返回值

- `toArray()` 返回包含这个 set 全部元素的 `Object[]`，每次调用都分配新数组，修改它不影响 set。
- `toArray(T[])` 返回包含这个 set 全部元素的 `T[]`：如果传入数组的容量足够，返回的就是传入的那个数组对象本身（身份相同），元素之后的下一个位置被置为 `null`；容量不足时返回新分配的、运行时类型与传入数组相同的新数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定数组的运行时类型不是这个 set 中每一个元素运行时类型的超类型（仅 `toArray(T[])`） | `ArrayStoreException` |
| 指定数组为 `null`（仅 `toArray(T[])`） | `NullPointerException` |

## 示例

<!-- doctest java/util/Set/SetJob063.java#toArray-basic -->
```java
Set<String> arrSet = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
Object[] plainArr = arrSet.toArray();
System.out.println("toArray() -> " + Arrays.toString(plainArr));
// => toArray() -> [a, b, c]
plainArr[0] = "改过";
System.out.println("改返回数组不影响 Set -> " + arrSet);
// => 改返回数组不影响 Set -> [a, b, c]
String[] exactInput = new String[3];
String[] exact = arrSet.toArray(exactInput);
System.out.println("长度恰好时复用传入数组 -> " + (exact == exactInput) + "，内容 -> " + Arrays.toString(exact));
// => 长度恰好时复用传入数组 -> true，内容 -> [a, b, c]
String[] spare = new String[5];
spare[4] = "旧值";
String[] reused = arrSet.toArray(spare);
System.out.println("装得下时返回原数组 -> " + (reused == spare) + "，内容 -> " + Arrays.toString(reused));
// => 装得下时返回原数组 -> true，内容 -> [a, b, c, null, 旧值]
String[] small = arrSet.toArray(new String[1]);
System.out.println("装不下时新分配 -> " + (small == null ? "" : small.getClass().getSimpleName()) + " 长度 " + small.length + "，" + Arrays.toString(small));
// => 装不下时新分配 -> String[] 长度 3，[a, b, c]
try {
    arrSet.toArray(new Integer[0]);
} catch (ArrayStoreException ex) {
    System.out.println("元素类型与数组运行时类型不匹配 -> " + ex.getClass().getSimpleName());
// => 元素类型与数组运行时类型不匹配 -> ArrayStoreException
}
try {
    arrSet.toArray((String[]) null);
} catch (NullPointerException ex) {
    System.out.println("传入 null 数组 -> " + ex.getClass().getSimpleName());
// => 传入 null 数组 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#toArray, java.util.Set#toArray-T}}

## 参见

- {{Jref java.util.Set#iterator}} —— 逐个取出元素
- {{Jref java.util.Arrays#toString-Object}} / {{Jref java.util.Arrays#toString-int}} —— 打印返回的数组内容
- [`Set`](../index.md) —— 这个接口的全部成员
