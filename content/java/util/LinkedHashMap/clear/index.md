---
title: clear()
compat: java.util.LinkedHashMap#clear
---

# clear()

```java
public void clear()
```

## 描述

`LinkedHashMap` 的 **`clear`** 移除 map 中的全部映射；方法返回后 map 为空。

清空时除了清除哈希表中的条目，还会把维护迭代顺序的双向链表头尾指针置空。所有集合视图（`keySet`、`values`、`entrySet`）都由 map 支撑，因此清空 map 后它们也同步变为空。清空之后 map 可以继续正常使用，重新放入新的键值对，顺序从零开始。

## 返回值

没有返回值。

## 示例

**清空 map 与视图联动**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#clear-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("a", 1);
    map.put("b", 2);
    Set<String> keys = map.keySet();
    System.out.println("clear 前 -> " + map);
// => clear 前 -> {a=1, b=2}
    map.clear();
    System.out.println("clear 后 -> " + map + ", isEmpty -> " + map.isEmpty());
// => clear 后 -> {}, isEmpty -> true
    System.out.println("keySet 视图同步清空 -> " + keys);
// => keySet 视图同步清空 -> []
    map.put("c", 3);
    System.out.println("清空后可继续使用 -> " + map);
// => 清空后可继续使用 -> {c=3}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#clear}}

## 参见

- {{Jref java.util.LinkedHashMap#entrySet}}：查看全部映射的视图
- {{Jref java.util.LinkedHashMap#keySet}}：查看全部键的视图
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
