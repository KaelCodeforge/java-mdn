---
title: toArray()
compat: java.util.List#toArray
---

# toArray()

```java
public abstract Object[] toArray()
public abstract T[] toArray(T[] array)
```

## 描述

`List` 的实例方法 **`toArray`** 把列表中的全部元素按遍历顺序复制到一个数组里，是数组式 API 与集合式 API 之间的桥梁。无参重载返回 `Object[]`；带数组参数的重载允许指定结果数组的运行时类型。

`toArray()` 返回的数组由本方法新分配，列表不保留对它的引用，即使列表内部本身就是数组也一样，因此调用方可以随意修改返回的数组而不影响列表。`toArray(T[] array)` 中如果 `array` 比列表长，紧跟最后一个元素的下一个位置会被置为 `null`，只在调用方确信列表不含 `null` 时才能用来推断列表长度。

注意 `toArray(new Object[0])` 与 `toArray()` 功能完全相同；想把元素放进具体类型的数组，写作 `String[] y = x.toArray(new String[0])`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>用来存放列表元素的数组（仅带参数的重载有）。如果它的长度足够容纳全部元素，元素就复制进这个数组并直接返回它；否则按这个数组的运行时类型分配一个与列表等长的新数组并返回。</dd>
</dl>

## 返回值

- `toArray()` 返回一个 `Object[]`，按列表顺序（从第一个元素到最后一个）包含全部元素。数组由本方法新分配，列表不保留对它的引用。
- `toArray(T[] array)` 返回包含列表元素的 `T[]`，运行时类型与传入数组相同。若列表长度不大于 `array.length`，元素被复制进 `array` 并返回**同一个数组对象**；若 `array` 装不下，则分配一个与列表等长、类型相同的新数组并返回。如果 `array` 比列表长，紧跟最后一个元素的下一个位置会被置为 `null`。

## 异常

`toArray()` 无参重载不抛异常；带参数的重载在以下情况抛出异常：

| 情况 | 抛出的异常 |
|---|---|
| `array` 为 `null` | `NullPointerException` |
| `array` 的运行时类型不是列表中每个元素运行时类型的父类型 | `ArrayStoreException` |

## 示例

<!-- doctest java/util/List/ListJob049.java#toArray-basic -->
```java
List<String> list = new ArrayList<>(Arrays.asList("a", "b", "c"));
Object[] objects = list.toArray();
System.out.println("数组长度 = " + objects.length);
// => 数组长度 = 3
System.out.println("数组内容 = " + Arrays.toString(objects));
// => 数组内容 = [a, b, c]
System.out.println("数组类型 = " + objects.getClass().getSimpleName());
// => 数组类型 = Object[]
objects[0] = "changed";
System.out.println("修改返回的数组不影响列表 = " + list);
// => 修改返回的数组不影响列表 = [a, b, c]
```
<!-- /doctest -->

<!-- doctest java/util/List/ListJob049.java#toArray-typed -->
```java
List<String> words = new ArrayList<>(Arrays.asList("x", "y"));
String[] exact = words.toArray(new String[2]);
System.out.println("容量刚好: " + Arrays.toString(exact));
// => 容量刚好: [x, y]
String[] roomy = new String[4];
String[] returned = words.toArray(roomy);
System.out.println("容量有多余时返回原数组本身: " + (returned == roomy));
// => 容量有多余时返回原数组本身: true
System.out.println("多余位置置为 null: " + Arrays.toString(returned));
// => 多余位置置为 null: [x, y, null, null]
System.out.println("roomy[2] == null: " + (roomy[2] == null));
// => roomy[2] == null: true
String[] empty = words.toArray(new String[0]);
System.out.println("传入空数组得到新数组: " + Arrays.toString(empty));
// => 传入空数组得到新数组: [x, y]
System.out.println("新数组类型 = " + empty.getClass().getName());
// => 新数组类型 = [Ljava.lang.String;
try {
    words.toArray(new Integer[0]);
} catch (ArrayStoreException e) {
    System.out.println("元素类型不匹配 -> " + e.getClass().getSimpleName());
// => 元素类型不匹配 -> ArrayStoreException
}
try {
    words.toArray(null);
} catch (NullPointerException e) {
    System.out.println("传入 null -> " + e.getClass().getSimpleName());
// => 传入 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#toArray, java.util.List#toArray-T}}

## 参见

- {{Jref java.util.List#toArray-T}} —— 指定结果数组运行时类型的重载
- {{Jref java.util.Arrays#asList}} —— 反向的桥：把数组包装成列表
- [`List`](../index.md) —— 这个接口的全部成员
