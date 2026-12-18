---
title: isEmpty()
compat: java.util.List#isEmpty
---

# isEmpty()

```java
public abstract boolean isEmpty()
```

## 描述

`List` 的 **`isEmpty()`** 判断列表是否不含任何元素，为空时返回 `true`。

## 返回值

返回 `boolean`：列表中没有元素时返回 `true`，否则返回 `false`。空列表的 `size()` 为 `0`，`isEmpty()` 与 `size() == 0` 含义一致；应优先用 `isEmpty()` 表达意图，读起来更清楚。

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#isEmpty-basic -->
```java
List<String> emptyList = new ArrayList<String>();
System.out.println("空列表 isEmpty -> " + emptyList.isEmpty());
// => 空列表 isEmpty -> true
emptyList.add("a");
System.out.println("加入一个元素后 isEmpty -> " + emptyList.isEmpty());
// => 加入一个元素后 isEmpty -> false
emptyList.clear();
System.out.println("clear() 后 isEmpty -> " + emptyList.isEmpty());
// => clear() 后 isEmpty -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#isEmpty}}

## 参见

- {{Jref java.util.List#size}} —— 返回元素个数
- {{Jref java.util.List#clear}} —— 清空列表，之后 `isEmpty()` 为 `true`
- {{Jref java.util.List#add-T}} —— 添加元素后不再是空列表
- [`List`](../index.md) —— 这个类型的全部成员
