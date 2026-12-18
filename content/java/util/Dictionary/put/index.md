---
title: put()
compat: java.util.Dictionary#put
---

# put()

```java
public abstract V put(K key, V value)
```

## 描述

`Dictionary` 的 **`put(K key, V value)`** 把指定的键映射到指定的值。键和值都不能为 `null`。

如果字典中已经存在这个键的条目，就先修改该条目使其保存新值，然后返回这个键原先关联的旧值。如果字典中还没有这个键的条目，就为这个键和值创建新条目，并返回 `null`。

之后可以用与原始键相等的键调用 {{Jref java.util.Dictionary#get}} 取回这个值。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要关联的键，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>要与该键关联的值，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `V`：这个键原先映射到的旧值；如果这个键之前没有映射，返回 `null`。返回的是旧值对象本身（引用）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| `value` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#put-insert-replace -->
```java
Dictionary<String, Integer> withPut = new MiniDictionary<String, Integer>();
System.out.println("首次 put 返回 -> " + withPut.put("a", 1));
// => 首次 put 返回 -> null
System.out.println("覆盖 put 返回旧值 -> " + withPut.put("a", 2));
// => 覆盖 put 返回旧值 -> 1
System.out.println("get(\"a\") -> " + withPut.get("a"));
// => get("a") -> 2
System.out.println("新键 put 返回 -> " + withPut.put("bb", 3));
// => 新键 put 返回 -> null
System.out.println("put 后大小 -> " + withPut.size());
// => put 后大小 -> 2
try {
    withPut.put(null, 1);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    withPut.put("x", null);
} catch (NullPointerException e) {
    System.out.println("null 值 -> " + e.getClass().getSimpleName());
// => null 值 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#put}}

## 参见

- {{Jref java.util.Dictionary#get}}：取回键对应的值
- {{Jref java.util.Dictionary#remove}}：删除键及其值
- [`Dictionary`](../index.md)：这个类型的全部成员
