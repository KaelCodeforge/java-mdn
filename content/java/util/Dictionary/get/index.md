---
title: get()
compat: java.util.Dictionary#get
---

# get()

```java
public abstract V get(Object key)
```

## 描述

`Dictionary` 的 **`get(Object key)`** 返回这个字典中键 `key` 所映射到的值。按通用契约，如果字典里存在这个键的条目，就返回关联的值；否则返回 `null`。

由于 `Dictionary` 约定键和值都不能为 `null`，返回 `null` 就表示这个键没有映射。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找的键，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `V`：键 `key` 所映射到的值；如果这个键在字典中没有映射，返回 `null`。返回的是字典里保存的值对象本身（引用），而不是副本。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#get-found-missing -->
```java
Dictionary<String, String> withGet = new MiniDictionary<String, String>();
withGet.put("cn", "中国");
System.out.println("get(\"cn\") -> " + withGet.get("cn"));
// => get("cn") -> 中国
System.out.println("get(\"jp\") -> " + withGet.get("jp"));
// => get("jp") -> null
try {
    withGet.get(null);
} catch (NullPointerException e) {
    System.out.println("get(null) -> " + e.getClass().getSimpleName());
// => get(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#get}}

## 参见

- {{Jref java.util.Dictionary#put}}：存入或覆盖键值对
- {{Jref java.util.Dictionary#remove}}：按键删除映射
- [`Dictionary`](../index.md)：这个类型的全部成员
