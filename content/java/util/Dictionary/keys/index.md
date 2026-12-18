---
title: keys()
compat: java.util.Dictionary#keys
---

# keys()

```java
public abstract Enumeration<K> keys()
```

## 描述

`Dictionary` 的 **`keys()`** 返回这个字典中所有键的枚举（`Enumeration`）。通用契约要求返回的 `Enumeration` 会生成字典中包含条目的全部键。

它与 {{Jref java.util.Dictionary#elements}} 相对：`keys()` 枚举键，`elements()` 枚举值。

## 返回值

返回 `Enumeration<K>`：遍历这个字典中所有键的枚举，每个键恰好出现一次。枚举的遍历顺序由具体实现决定，不应依赖；返回的是枚举快照，不是 `Collection` 视图。

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#keys-all-keys -->
```java
Dictionary<String, Integer> withKeys = new MiniDictionary<String, Integer>();
withKeys.put("one", 1);
withKeys.put("two", 2);
withKeys.put("three", 3);
Enumeration<String> keys = withKeys.keys();
while (keys.hasMoreElements()) {
    System.out.println("key -> " + keys.nextElement());
// => key -> one
// => key -> two
// => key -> three
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#keys}}

## 参见

- {{Jref java.util.Dictionary#elements}}：枚举所有值
- {{Jref java.util.Dictionary#get}}：按键取值
- [`Dictionary`](../index.md)：这个类型的全部成员
