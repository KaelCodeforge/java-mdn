---
title: clear()
compat: java.util.AbstractMap#clear
---

# clear()

```java
public void clear()
```

## 描述

删除 map 中的**全部映射**（可选操作），调用返回后 map 为空。`AbstractMap` 的默认实现只有一句：调用 `entrySet().clear()`。

因此它能否成功、会不会抛异常，完全取决于 `entrySet()` 返回的集合是否支持 `clear`。而 `entrySet()` 返回的往往是一个 `AbstractSet` 子类，其 `clear()` 又会通过迭代器的 `remove()` 逐个删除条目，所以也要求迭代器支持 `remove()`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `entrySet()` 返回的集合不支持 `clear`（或其迭代器不支持 `remove`） | `UnsupportedOperationException` |

## 示例

`ModifiableMap` 的 `entrySet` 迭代器支持 `remove`，`clear` 后 map 为空；`FixedMap` 的迭代器不支持删除，`clear` 抛 `UnsupportedOperationException`：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#clear -->
```java
ModifiableMap<String, Integer> cl = new ModifiableMap<String, Integer>();
cl.put("a", 1);
cl.put("b", 2);
cl.clear();
System.out.println("clear 后: " + cl + "，isEmpty: " + cl.isEmpty());
// => clear 后: {}，isEmpty: true
FixedMap<String, Integer> fixedClear = new FixedMap<String, Integer>();
fixedClear.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
try {
    fixedClear.clear();
} catch (UnsupportedOperationException e) {
    System.out.println("entrySet 不支持 clear 时抛: " + e.getClass().getSimpleName());
// => entrySet 不支持 clear 时抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#clear}}

## 参见

- {{Jref java.util.AbstractMap#remove}} —— 删除单个键的映射
- {{Jref java.util.AbstractMap#isEmpty}} —— 清空后判断是否为空
- {{Jref java.util.AbstractMap#entrySet}} —— 默认实现委托的对象
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
