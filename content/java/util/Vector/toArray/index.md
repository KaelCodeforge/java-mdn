---
title: toArray()
compat: java.util.Vector#toArray
---

# toArray()

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

## 描述

`Vector.toArray` 按正确顺序返回包含本 `Vector` 全部元素的数组，共两个重载：无参版返回 `Object[]`，泛型版把元素存入调用方提供的数组（或新建同类型数组）并返回它。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>元素要存入的目标数组：容量足够时元素直接写入并返回该数组，不够时新建一个与它运行时类型相同、长度等于本 <code>Vector</code> 大小的数组。</dd>
</dl>

## 返回值

- 无参版 `toArray()`：返回一个包含全部元素的 `Object[]`，是新分配的数组，修改它不会影响 `Vector`。
- 泛型版 `toArray(T[] array)`：返回类型为 `T[]`，运行时类型与传入数组相同。容量足够时返回的就是传入的 `array` 本身（同一对象）；不够时返回新分配的数组。若数组比 `Vector` 大（有富余位置），紧跟最后一个元素之后的那一项会被置为 `null`（仅当调用方知道 `Vector` 不含 `null` 元素时，这个规律才可用于判断长度）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入数组的运行时类型不是 `Vector` 中所有元素运行时类型的父类型（元素无法存入该数组） | `ArrayStoreException` |
| 传入的数组为 `null` | `NullPointerException` |

## 示例

**两个重载的基本用法与返回数组的身份**

<!-- doctest java/util/Vector/VectorJob019.java#toArray-basic -->
```java
Vector<String> v = new Vector<String>();
v.add("A");
v.add("B");
v.add("C");
Object[] objects = v.toArray();
System.out.println("toArray() 的运行时类型: " + objects.getClass().getName());
// => toArray() 的运行时类型: [Ljava.lang.Object;
System.out.println("toArray() 长度: " + objects.length);
// => toArray() 长度: 3
System.out.println("toArray()[1]: " + objects[1]);
// => toArray()[1]: B
objects[0] = "X";
System.out.println("改返回的数组不影响 Vector: " + v.get(0));
// => 改返回的数组不影响 Vector: A

String[] exact = new String[3];
String[] same = v.toArray(exact);
System.out.println("数组刚好够大时返回同一数组: " + (same == exact));
// => 数组刚好够大时返回同一数组: true
System.out.println("exact[2]: " + exact[2]);
// => exact[2]: C

String[] bigger = new String[5];
String[] result = v.toArray(bigger);
System.out.println("数组更大时返回同一数组: " + (result == bigger));
// => 数组更大时返回同一数组: true
System.out.println("bigger[3]（紧跟末尾置 null）: " + bigger[3]);
// => bigger[3]（紧跟末尾置 null）: null

String[] smaller = new String[1];
String[] grown = v.toArray(smaller);
System.out.println("数组太小则新分配: " + (grown != smaller));
// => 数组太小则新分配: true
System.out.println("新数组长度: " + grown.length + "，元素: " + grown[0] + "," + grown[1] + "," + grown[2]);
// => 新数组长度: 3，元素: A,B,C
```
<!-- /doctest -->

**类型不匹配与空数组**

<!-- doctest java/util/Vector/VectorJob019.java#toArray-errors -->
```java
Vector<Object> mixed = new Vector<Object>();
mixed.add("str");
mixed.add(Integer.valueOf(1));
try {
    mixed.toArray(new String[2]);
} catch (ArrayStoreException ex) {
    System.out.println("元素类型不匹配 -> " + ex.getClass().getName());
// => 元素类型不匹配 -> java.lang.ArrayStoreException
}
try {
    v.toArray(null);
} catch (NullPointerException ex) {
    System.out.println("传入 null -> " + ex.getClass().getName());
// => 传入 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#toArray, java.util.Vector#toArray-T}}

## 参见

- {{Jref java.util.Vector#copyInto}} —— 把元素复制到已有的数组
- {{Jref java.util.Vector#clone}} —— 克隆整个 Vector
- [`Vector`](../index.md) —— 这个类型的全部成员
