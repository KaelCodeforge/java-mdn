---
title: isEmpty()
compat: java.util.Map#isEmpty
---

# isEmpty()

```java
public abstract boolean isEmpty()
```

## 描述

`Map` 的 **`isEmpty`** 判断这个 map 是否不包含任何键值对映射。

它等价于 `size() == 0`，但语义更直接。

## 返回值

如果这个 map 不包含任何键值对映射则返回 `true`，否则返回 `false`。新建的空 map 返回 `true`；放入映射后返回 `false`；所有映射被移除后重新返回 `true`。

## 示例

<!-- doctest java/util/Map/MapJob044.java#isEmpty-basic -->
```java
Map<String, Integer> emptyCheck = new HashMap<>();
System.out.println("新建 isEmpty -> " + emptyCheck.isEmpty());
// => 新建 isEmpty -> true
emptyCheck.put("k", 1);
System.out.println("放入一个后 -> " + emptyCheck.isEmpty());
// => 放入一个后 -> false
emptyCheck.remove("k");
System.out.println("移除后 -> " + emptyCheck.isEmpty());
// => 移除后 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#isEmpty}}

## 参见

- {{Jref java.util.Map#clear}} —— 清空全部映射
- {{Jref java.util.Map#size}} —— 返回映射的数量
- [`Map`](../index.md) —— 这个接口的全部成员
