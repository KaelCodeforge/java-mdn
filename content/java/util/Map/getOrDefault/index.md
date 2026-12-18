---
title: getOrDefault()
compat: java.util.Map#getOrDefault
---

# getOrDefault()

```java
public V getOrDefault(Object key, V defaultValue)
```

## 描述

`Map` 的 **`getOrDefault`** 返回指定键所映射到的值；如果这个 map 不包含该键的映射，则返回给定的默认值 `defaultValue`。

默认实现先调用 `get(key)`，当结果不为 `null` **或** `containsKey(key)` 为 `true` 时返回该值，否则返回 `defaultValue`。因此，如果键存在但被映射到 `null`，返回的是 `null`，而不是 `defaultValue`。

默认实现不保证同步或原子性；需要原子性保证的实现类应当重写该方法并说明其并发语义。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要返回其关联值的键。</dd>
<dt><code>defaultValue</code></dt>
<dd>键没有映射时要返回的默认值。</dd>
</dl>

## 返回值

返回指定键所映射到的值；如果 map 不包含该键的映射，则返回 `defaultValue`。键有映射但值为 `null` 时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 键的类型不适合这个 map（可选） | `ClassCastException` |
| 指定的键为 `null`，且这个 map 不允许 `null` 键（可选） | `NullPointerException` |

## 示例

**有映射、无映射与 null 值**

<!-- doctest java/util/Map/MapJob044.java#getOrDefault-basic -->
```java
Map<String, Integer> defaults = new HashMap<>();
defaults.put("a", 1);
defaults.put("nullValue", null);
System.out.println("存在键 -> " + defaults.getOrDefault("a", 99));
// => 存在键 -> 1
System.out.println("不存在键 -> " + defaults.getOrDefault("missing", 99));
// => 不存在键 -> 99
System.out.println("键映射到 null 时仍返回 null，不回落默认值 -> " + defaults.getOrDefault("nullValue", 99));
// => 键映射到 null 时仍返回 null，不回落默认值 -> null
System.out.println("默认值为 null -> " + defaults.getOrDefault("missing", null));
// => 默认值为 null -> null
```
<!-- /doctest -->

**不允许 null 键的 map**

<!-- doctest java/util/Map/MapJob044.java#getOrDefault-errors -->
```java
Map<String, Integer> godTree = new TreeMap<>();
godTree.put("a", 1);
try {
    godTree.getOrDefault(null, 99);
} catch (NullPointerException ex) {
    System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
// => 自然顺序 TreeMap 的 null 键 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#getOrDefault}}

## 参见

- {{Jref java.util.Map#get}} —— 缺失时只返回 `null`
- {{Jref java.util.Map#containsKey}} —— 判断是否真的存在映射
- {{Jref java.util.Map#computeIfAbsent}} —— 缺失时计算一个值并写入
- [`Map`](../index.md) —— 这个接口的全部成员
