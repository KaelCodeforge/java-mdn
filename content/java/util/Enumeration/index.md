---
title: Enumeration
compat: java.util.Enumeration
---

# Enumeration

**`Enumeration`** 是逐个产生元素的遍历接口：实现它的对象把一系列元素一次一个地交出来，连续调用 `nextElement()` 会依次返回下一项。

```java
public interface Enumeration<E>
```

## 描述

实现 `Enumeration` 接口的对象一次生成一个元素；连续调用 `nextElement` 方法会返回序列中相继的元素。典型的遍历循环是先问有没有（`hasMoreElements()`），有就取（`nextElement()`）。例如，打印 `Vector<E>` `v` 的全部元素：

```java
for (Enumeration<E> e = v.elements(); e.hasMoreElements();)
    System.out.println(e.nextElement());
```

**哪些地方会用到它。** 这个接口最早用于旧式集合：`Vector` 提供 `elements()` 枚举其元素；`Hashtable` 提供 `keys()` 和 `elements()` 分别枚举键和值。`Collections.enumeration(Collection)` 可以把任何 `Collection` 包装成 `Enumeration`。此外，`java.io.SequenceInputStream` 的构造器接收一个输入流的 `Enumeration`，用来指定依次读取的多个输入流；`StringTokenizer` 自己也实现了 `Enumeration<Object>`。

| 成员 | 作用 |
|---|---|
| [`hasMoreElements()`](hasMoreElements/index.md) | 判断是否还有下一个元素 |
| [`nextElement()`](nextElement/index.md) | 取出下一个元素，没有更多元素时抛异常 |

**新代码优先用 `Iterator`。** 这个方法族的功能已被 `Iterator` 接口重复实现，而且 `Iterator` 方法名更短、还多一个可选的 `remove` 操作。新实现应当考虑优先使用 `Iterator` 而不是 `Enumeration`；只有在对接只接收 `Enumeration` 的旧 API（如 `SequenceInputStream`）时，才需要用 `Collections.enumeration` 等方式转换。

## 示例

用 `Vector.elements()` 取得枚举对象，按标准循环依次取出元素。

<!-- doctest java/util/Enumeration/EnumerationBasics.java#Enumeration-class -->
```java
Vector<String> v = new Vector<String>();
v.add("alpha");
v.add("beta");
v.add("gamma");
Enumeration<String> e = v.elements();
while (e.hasMoreElements()) {
    System.out.println("元素: " + e.nextElement());
// => 元素: alpha
// => 元素: beta
// => 元素: gamma
}
```
<!-- /doctest -->

{{Members java.util.Enumeration}}

## 版本兼容性

{{Compat java.util.Enumeration}}

{{MemberCompat java.util.Enumeration}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Iterator`](../Iterator/index.md) —— 功能重叠但更新的遍历接口，新代码优先使用
- [`Vector`](../Vector/index.md) —— `elements()` 返回枚举
- [`Hashtable`](../Hashtable/index.md) —— `keys()` 与 `elements()` 返回枚举
- [`Collections`](../Collections/index.md) —— `enumeration(Collection)` 把集合转成枚举
- {{Jref java.util.Enumeration#hasMoreElements}} / {{Jref java.util.Enumeration#nextElement}} —— 接口的两个方法
