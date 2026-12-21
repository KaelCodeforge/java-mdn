---
title: clear()
compat: java.util.Map#clear
---

# clear()

```java
public abstract void clear()
```

## 描述

`Map` 的 **`clear`** 移除这个 map 中的所有映射（可选操作）；调用返回后 map 为空。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 map 不支持 `clear` 操作 | `UnsupportedOperationException` |

## 示例

**清空全部映射**

<!-- doctest java/util/Map/MapJob044.java#clear-basic -->
```java
Map<String, Integer> cleared = new LinkedHashMap<>();
cleared.put("a", 1);
cleared.put("b", 2);
System.out.println("clear 前 size -> " + cleared.size());
// => clear 前 size -> 2
cleared.clear();
System.out.println("clear 后 size -> " + cleared.size() + "，isEmpty -> " + cleared.isEmpty());
// => clear 后 size -> 0，isEmpty -> true
cleared.clear();
System.out.println("对空 map 再 clear -> " + cleared.size());
// => 对空 map 再 clear -> 0
cleared.put("c", 3);
System.out.println("clear 后仍可使用 -> " + cleared);
// => clear 后仍可使用 -> {c=3}
```
<!-- /doctest -->

**只读 map**

<!-- doctest java/util/Map/MapJob044.java#clear-errors -->
```java
Map<String, Integer> fixedClear = Collections.unmodifiableMap(new HashMap<String, Integer>());
try {
    fixedClear.clear();
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map clear -> " + ex.getClass().getSimpleName());
// => 只读 map clear -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#clear}}

## 参见

- {{Jref java.util.Map#remove}} —— 按单个键移除映射
- {{Jref java.util.Map#isEmpty}} —— 判断 map 是否为空
- [`Map`](../index.md) —— 这个接口的全部成员
