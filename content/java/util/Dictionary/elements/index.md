---
title: elements()
compat: java.util.Dictionary#elements
---

# elements()

```java
public abstract Enumeration<V> elements()
```

## 描述

`Dictionary` 的 **`elements()`** 返回这个字典中所有值的枚举（`Enumeration`）。按通用契约，返回的 `Enumeration` 会依次生成字典各条目中包含的全部值。

它与 {{Jref java.util.Dictionary#keys}} 相对：`keys()` 枚举键，`elements()` 枚举值。使用方式是经典的 `hasMoreElements()` 加 `nextElement()` 循环。

## 返回值

返回 `Enumeration<V>`：遍历这个字典中所有值的枚举，每个值恰好出现一次。枚举的遍历顺序由具体实现决定，不应依赖；返回的是枚举快照，不是 `Collection` 视图。

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#elements-values -->
```java
Dictionary<String, Integer> withValues = new MiniDictionary<String, Integer>();
withValues.put("one", 1);
withValues.put("two", 2);
withValues.put("three", 3);
Enumeration<Integer> values = withValues.elements();
while (values.hasMoreElements()) {
    System.out.println("value -> " + values.nextElement());
// => value -> 1
// => value -> 2
// => value -> 3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#elements}}

## 参见

- {{Jref java.util.Dictionary#keys}}：枚举所有键
- {{Jref java.util.Dictionary#size}}：条目的数量
- [`Dictionary`](../index.md)：这个类型的全部成员
