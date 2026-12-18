---
title: clear()
compat: java.util.TreeMap#clear
---

# clear()

```java
public void clear()
```

## 描述

`TreeMap` 的 **`clear`** 移除映射中的所有条目；调用返回后映射为空。

## 返回值

没有返回值。

## 示例

**清空映射与视图同步**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#clear-basic -->
```java
TreeMap<String, Integer> clearMap = new TreeMap<>();
clearMap.put("a", 1);
clearMap.put("b", 2);
Set<String> clearKeys = clearMap.keySet();
System.out.println("clear 前 size -> " + clearMap.size());
// => clear 前 size -> 2
clearMap.clear();
System.out.println("clear 后 size -> " + clearMap.size() + "，isEmpty -> " + clearMap.isEmpty());
// => clear 后 size -> 0，isEmpty -> true
System.out.println("键视图同步变空 -> " + clearKeys.isEmpty());
// => 键视图同步变空 -> true
clearMap.clear();
System.out.println("对空 map 再 clear -> size " + clearMap.size());
// => 对空 map 再 clear -> size 0
clearMap.put("c", 3);
System.out.println("clear 后可继续写入 -> " + clearMap);
// => clear 后可继续写入 -> {c=3}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#clear}}

## 参见

- {{Jref java.util.TreeMap#remove}} —— 只移除一个键的映射
- {{Jref java.util.TreeMap#size}} —— 查看清空后的条目数
- [`TreeMap`](../index.md) —— 这个类型的全部成员
