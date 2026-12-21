---
title: getOrDefault()
compat: java.util.HashMap#getOrDefault
---

# getOrDefault()

```java
public V getOrDefault(Object key, V defaultValue)
```

## 描述

`HashMap` 的 **`getOrDefault`** 返回指定键所映射的值；如果 map 中没有该键的映射，则返回给定的默认值 `defaultValue`。

与 {{Jref java.util.HashMap#get}} 的区别只在「键不存在」这一种情况：`get` 返回 `null`，`getOrDefault` 返回调用方给的默认值。注意，如果键存在但被显式映射为 `null`，同样按「有映射」处理，返回的是那个 `null`，不会回退到 `defaultValue`。查询本身不会向 map 写入任何映射。

`HashMap` 允许 `null` 键和 `null` 值，因此 `key` 与 `defaultValue` 都可以是 `null`。

**实现说明（`@implSpec`）**：默认实现不保证此方法的同步或原子性属性。任何提供原子性保证的实现都必须覆写此方法并记录其并发属性。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找其关联值的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
<dt><code>defaultValue</code></dt>
<dd>当 map 中不存在该键的映射时返回的默认值；可以为 <code>null</code>。</dd>
</dl>

## 返回值

如果 map 中存在指定键的映射，返回与之关联的当前值（即使这个值是 `null`）；如果不存在该键的映射，返回 `defaultValue`。不会修改 map 的内容。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 键的类型不适用于此 map | `ClassCastException`（可选） |
| 指定的键为 `null` 且此 map 不允许 `null` 键 | `NullPointerException`（可选） |

## 示例

**存在、缺失与映射为 null 的键**

<!-- doctest java/util/HashMap/HashMapJob047.java#getOrDefault-basic -->
```java
HashMap<String, Integer> god = new HashMap<String, Integer>();
god.put("a", 1);
god.put("nullVal", null);
System.out.println("存在键 -> " + god.getOrDefault("a", -1));
// => 存在键 -> 1
System.out.println("缺失键 -> " + god.getOrDefault("missing", -1));
// => 缺失键 -> -1
System.out.println("映射到 null 的键 -> " + god.getOrDefault("nullVal", -1));
// => 映射到 null 的键 -> null
System.out.println("查询不会写入映射 -> containsKey(missing)=" + god.containsKey("missing"));
// => 查询不会写入映射 -> containsKey(missing)=false
System.out.println("null 键缺失时也能取默认值 -> " + god.getOrDefault(null, 0));
// => null 键缺失时也能取默认值 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#getOrDefault}}

## 参见

- {{Jref java.util.HashMap#get}} —— 缺失时返回 `null`
- {{Jref java.util.HashMap#putIfAbsent}} —— 缺失或映射为 `null` 时写入给定值
- {{Jref java.util.HashMap#computeIfAbsent}} —— 缺失时用函数计算值并写入
- {{Jref java.util.Map#getOrDefault}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
