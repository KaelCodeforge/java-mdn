---
title: size()
compat: java.util.List#size
---

# size()

```java
public abstract int size()
```

## 描述

`List` 的 **`size()`** 返回列表中当前的元素个数。

`size()` 是 O(1) 的；要判断列表是否为空，用 {{Jref java.util.List#isEmpty}} 更直接。注意 `size()` 会随 `add`、`remove`、`clear` 等结构修改实时变化。

## 返回值

返回 `int`，即列表中的元素个数。官方规定：如果列表中的元素超过 `Integer.MAX_VALUE` 个，返回 `Integer.MAX_VALUE`（实际实现几乎不可能达到这个规模，但规范明确写了这个上限）。

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#size-basic -->
```java
List<String> sizeList = new ArrayList<String>();
System.out.println("初始 size -> " + sizeList.size());
// => 初始 size -> 0
sizeList.add("a");
sizeList.add("b");
sizeList.add("c");
System.out.println("添加 3 个元素后 size -> " + sizeList.size());
// => 添加 3 个元素后 size -> 3
sizeList.remove(1);
System.out.println("remove(1) 后 size -> " + sizeList.size() + "，内容 -> " + sizeList);
// => remove(1) 后 size -> 2，内容 -> [a, c]
List<String> linked = new LinkedList<String>(Arrays.asList("x", "y"));
System.out.println("LinkedList 的 size -> " + linked.size());
// => LinkedList 的 size -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#size}}

## 参见

- {{Jref java.util.List#isEmpty}} —— 判断元素个数是否为 0
- {{Jref java.util.List#add-T}} —— 添加元素后 `size()` 加一
- {{Jref java.util.List#remove-int}} —— 按下标删除后 `size()` 减一
- [`List`](../index.md) —— 这个类型的全部成员
