---
title: toArray()
compat: java.util.ArrayDeque#toArray
---

# toArray()

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

## 描述

`ArrayDeque` 的 **`toArray`** 有两个重载，都把 deque 的全部元素按正确的顺序（从第一个到最后一个元素）拷贝到数组中：

- `toArray()` 返回一个 `Object[]`。返回的数组是"安全"的：deque 不保留对它的引用（也就是说本方法必须分配新数组），调用方可以随意修改它。本方法是数组 API 与集合 API 之间的桥梁。
- `toArray(T[])` 返回数组的运行时类型与传入数组相同。如果 deque 能放进指定数组，就返回放进元素后的那个数组本身；否则按指定数组的运行时类型和 deque 的大小分配一个新数组。如果 deque 放进指定数组后还有富余位置，紧跟 deque 末尾之后的那个元素会被置为 `null`。

`x.toArray(new String[0])` 是获得 `String[]` 的常见写法；`toArray(new Object[0])` 的功能与 `toArray()` 相同。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>元素要放入的目标数组：够大时元素直接写入它，否则会新建一个相同运行时类型、大小为 deque 元素个数的数组。<code>toArray()</code> 无参重载没有参数。</dd>
</dl>

## 返回值

两个重载都返回包含 deque 全部元素、按从队头到队尾排列的数组。

- `toArray()` 返回新分配的 `Object[]`，与 deque 的内部存储无关；修改返回的数组不影响 deque。
- `toArray(T[])` 若传入数组长度不小于 deque 大小，返回传入的同一个数组对象（身份相同），并在末尾之后的一个位置写 `null`（仅紧跟末尾的那一格）；否则返回新分配的数组，运行时类型为传入数组的组件类型。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定数组的运行时类型不是 deque 中每个元素运行时类型的父类型 | `ArrayStoreException` |
| 指定数组为 `null` | `NullPointerException` |

## 示例

**无参与带类型参数的常规用法**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#toArray-basic -->
```java
ArrayDeque<String> dq = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
Object[] snapshot = dq.toArray();
System.out.println("toArray() 内容 -> " + Arrays.toString(snapshot));
// => toArray() 内容 -> [a, b, c]
snapshot[0] = "changed";
System.out.println("修改返回数组不影响 deque -> " + dq);
// => 修改返回数组不影响 deque -> [a, b, c]
String[] typed = dq.toArray(new String[0]);
System.out.println("toArray(new String[0]) 运行时类型 -> " + typed.getClass().getSimpleName());
// => toArray(new String[0]) 运行时类型 -> String[]
System.out.println("toArray(new String[0]) 内容 -> " + Arrays.toString(typed));
// => toArray(new String[0]) 内容 -> [a, b, c]
```
<!-- /doctest -->

**目标数组够大时复用并补 null**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#toArray-roomy -->
```java
ArrayDeque<String> roomySource = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
String[] roomy = new String[] {"x", "x", "x", "x", "x"};
String[] returned = roomySource.toArray(roomy);
System.out.println("数组够大时返回同一数组 -> " + (returned == roomy));
// => 数组够大时返回同一数组 -> true
System.out.println("内容 -> " + Arrays.toString(returned));
// => 内容 -> [a, b, c, null, x]
System.out.println("紧跟末尾的元素被置 null -> " + (returned[3] == null));
// => 紧跟末尾的元素被置 null -> true
System.out.println("再后面的元素保持原值 -> " + returned[4]);
// => 再后面的元素保持原值 -> x
```
<!-- /doctest -->

**异常情况**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#toArray-exceptions -->
```java
ArrayDeque<String> stringDeque = new ArrayDeque<>(Arrays.asList("a", "b"));
try {
    stringDeque.toArray(null);
} catch (NullPointerException ex) {
    System.out.println("toArray(null) -> " + ex.getClass().getName());
// => toArray(null) -> java.lang.NullPointerException
}
ArrayDeque<Object> mixed = new ArrayDeque<>();
mixed.add("a");
mixed.add(Integer.valueOf(1));
try {
    mixed.toArray(new String[0]);
} catch (ArrayStoreException ex) {
    System.out.println("元素类型不兼容的数组 -> " + ex.getClass().getName());
// => 元素类型不兼容的数组 -> java.lang.ArrayStoreException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#toArray, java.util.ArrayDeque#toArray-T}}

## 参见

- {{Jref java.util.ArrayDeque#size}}：数组长度等于调用时的元素个数
- {{Jref java.util.ArrayDeque#iterator}}：逐个遍历元素
- [`ArrayDeque`](../index.md)：这个类型的全部成员
