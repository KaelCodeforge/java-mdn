---
title: getOrDefault()
compat: java.util.Hashtable#getOrDefault
---

# getOrDefault()

```java
public V getOrDefault(Object key, V defaultValue)
```

## 描述

`Hashtable` 的 **`getOrDefault(Object key, V defaultValue)`** 方法返回指定键映射到的值；如果此映射不包含该键的映射，则返回 `defaultValue`。

`Hashtable` 覆写了 `Map` 的默认实现并加上了 `synchronized`。查找本身委托给 `get(key)`，因此键为 `null` 时会直接抛 `NullPointerException`。`defaultValue` 可以为 `null`，此时键不存在就返回 `null`；`defaultValue` 不会被写入表中，只是作为返回值。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要返回其关联值的键，不能为 <code>null</code>。</dd>
<dt><code>defaultValue</code></dt>
<dd>键没有映射时要返回的默认值，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回指定键映射到的值；如果此映射不包含该键的映射，返回 `defaultValue`。方法不会修改哈希表。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 的类型对此映射不合适（可选行为） | `ClassCastException` |
| `key` 为 `null` | `NullPointerException` |

## 示例

**键存在、不存在与默认值为 null**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#getOrDefault-basic -->
```java
Hashtable<String, Integer> table20 = new Hashtable<String, Integer>();
table20.put("a", 1);
System.out.println("键存在 -> " + table20.getOrDefault("a", 0));
// => 键存在 -> 1
System.out.println("键不存在 -> " + table20.getOrDefault("missing", 0));
// => 键不存在 -> 0
System.out.println("defaultValue 为 null -> " + table20.getOrDefault("missing", null));
// => defaultValue 为 null -> null
try {
    table20.getOrDefault(null, 0);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getName());
// => key 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#getOrDefault}}

## 参见

- {{Jref java.util.Hashtable#get}} —— 键不存在时返回 null
- {{Jref java.util.Hashtable#containsKey}} —— 判断键是否存在
- {{Jref java.util.Hashtable#put}} —— 写入默认值
- [`Hashtable`](../index.md) —— 这个类型的全部成员
