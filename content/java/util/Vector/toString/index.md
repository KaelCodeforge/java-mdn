---
title: toString()
compat: java.util.Vector#toString
---

# toString()

```java
public String toString()
```

## 描述

`Vector.toString` 返回本 `Vector` 的字符串表示，其中包含每个元素的字符串表示。

它沿用 `AbstractCollection` 的约定：按迭代顺序把每个元素用 `String.valueOf(element)` 转成字符串，再用 `", "` 连接，并在首尾加上方括号，例如 `[甲, 乙, 丙]`。`Vector` 的迭代顺序就是下标顺序，即从下标 0 到 `size() - 1`。

## 返回值

返回 `String`，表示该 `Vector` 当前的内容，格式为 `[元素1, 元素2, ...]`；空 `Vector` 返回 `"[]"`。返回的是新构造的字符串，不返回原对象。

## 示例

**空 Vector 与普通内容的格式**

<!-- doctest java/util/Vector/VectorJob019.java#toString-basic -->
```java
Vector<String> names = new Vector<String>();
System.out.println("空 Vector: [" + names + "]");
// => 空 Vector: [[]]
names.add("甲");
names.add("乙");
names.add("丙");
String text = names.toString();
System.out.println("toString() -> " + text);
// => toString() -> [甲, 乙, 丙]
System.out.println("与方括号拼接一致: " + text.equals("[甲, 乙, 丙]"));
// => 与方括号拼接一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#toString}}

## 参见

- {{Jref java.util.Vector#elements}} —— 按顺序枚举全部元素
- {{Jref java.util.Vector#toArray}} —— 取出全部元素组成的数组
- [`Vector`](../index.md) —— 这个类型的全部成员
