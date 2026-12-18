---
title: toArray()
compat: java.util.LinkedList#toArray
---

# toArray()

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

## 描述

把列表中的全部元素按正确顺序（从第一个到最后一个）拷贝到一个数组中。无参版返回 `Object[]`；`toArray(T[] array)` 由调用方指定数组类型，并可以在容量足够时直接复用传入的数组。

两个重载的行为差异：

- **`toArray()`**：总是**新分配**一个数组，列表不持有对它的引用。调用方可以随意修改返回的数组，不会影响列表。这是数组 API 与集合 API 之间的桥梁。
- **`toArray(T[] array)`**：返回数组的运行时类型与传入数组一致。如果传入数组装得下整个列表，元素就放进该数组并**把它原样返回**；否则按传入数组的运行时类型和新列表大小重新分配一个数组。如果传入数组比列表大、有空余，紧跟在列表末尾之后的那个位置会被置为 `null`（只有调用方知道列表里没有 `null` 元素时，才能靠它判断列表长度）。传入 `new String[0]` 是把字符串列表转成 `String[]` 的常用写法，功能上等价于 `toArray()`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>用来存放列表元素的数组（若容量足够）；容量不够时会按它的运行时类型另分配一个新数组。传入 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

- **`toArray()`**：返回一个按正确顺序包含列表全部元素的新 `Object[]`。
- **`toArray(T[] array)`**：返回包含列表元素的数组；容量足够时就是传入的 `array` 本身（同一对象），否则是新分配的、类型与 `array` 相同的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `array` 的运行时类型不是列表里每个元素运行时类型的父类型（元素放不进该数组） | `ArrayStoreException` |
| 指定的数组 `array` 为 `null` | `NullPointerException` |

## 示例

**无参版：新数组，可自由修改**

<!-- doctest java/util/LinkedList/LinkedListJob31.java#toArray-noarg -->
```java
LinkedList<String> list13 = new LinkedList<>(Arrays.asList("a", "b", "c"));
Object[] array = list13.toArray();
System.out.println("toArray() = " + Arrays.toString(array));
// => toArray() = [a, b, c]
array[0] = "z";
System.out.println("修改返回数组后列表 = " + list13);
// => 修改返回数组后列表 = [a, b, c]
```
<!-- /doctest -->

**指定类型：容量足够时复用传入数组**

<!-- doctest java/util/LinkedList/LinkedListJob31.java#toArray-typed -->
```java
LinkedList<String> list14 = new LinkedList<>(Arrays.asList("a", "b", "c"));
String[] exact = list14.toArray(new String[0]);
System.out.println("toArray(new String[0]) = " + Arrays.toString(exact));
// => toArray(new String[0]) = [a, b, c]
String[] bigger = new String[5];
Arrays.fill(bigger, "x");
String[] result = list14.toArray(bigger);
System.out.println("容量足够时返回同一数组 = " + (result == bigger));
// => 容量足够时返回同一数组 = true
System.out.println("填充后的数组 = " + Arrays.toString(result));
// => 填充后的数组 = [a, b, c, null, x]
```
<!-- /doctest -->

**传入 `null`：**

<!-- doctest java/util/LinkedList/LinkedListJob31.java#toArray-null -->
```java
LinkedList<String> list15 = new LinkedList<>(Arrays.asList("a"));
try {
    list15.toArray(null);
} catch (NullPointerException e) {
    System.out.println("toArray(null) -> " + e.getClass().getName());
// => toArray(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

**元素类型与数组组件类型不兼容：**

<!-- doctest java/util/LinkedList/LinkedListJob31.java#toArray-store -->
```java
LinkedList<Object> mixed = new LinkedList<>(Arrays.asList("a", 1));
try {
    mixed.toArray(new String[0]);
} catch (ArrayStoreException e) {
    System.out.println("元素放不进 String[] -> " + e.getClass().getName());
// => 元素放不进 String[] -> java.lang.ArrayStoreException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#toArray, java.util.LinkedList#toArray-T}}

## 参见

- {{Jref java.util.LinkedList#spliterator}}：以可分割迭代器的方式遍历元素
- {{Jref java.util.LinkedList#listIterator}}：按下标方向遍历的迭代器
- {{Jref java.util.LinkedList#size}}：列表元素个数
- [`LinkedList`](../index.md) —— 这个类型的全部成员
