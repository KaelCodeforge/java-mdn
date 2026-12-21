---
title: computeIfAbsent()
compat: java.util.Map#computeIfAbsent
---

# computeIfAbsent()

```java
public V computeIfAbsent(K key, java.util.function.Function<? super K, ? extends V> mappingFunction)
```

## 描述

`Map` 的 **`computeIfAbsent`** 在键还没有映射（或映射到 `null`）时，用给定的函数计算一个值并写入 map；如果键已经有非 `null` 的映射，则直接返回现有值，不调用函数。

最常见的用法是构造一个新对象作为初始值，或者缓存记忆化结果：

```java
map.computeIfAbsent(key, k -> new Value(f(k)));
```

也常用于实现一个键对应多个值的 `Map<K, Collection<V>>`：

```java
map.computeIfAbsent(key, k -> new HashSet<V>()).add(v);
```

如果函数返回 `null`，不会记录任何映射。如果函数本身抛出未受检异常，异常会原样重抛，也不会记录映射。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与计算出的值关联的键。</dd>
<dt><code>mappingFunction</code></dt>
<dd>根据键计算值的函数；仅在键没有映射或映射为 <code>null</code> 时调用。返回 <code>null</code> 表示不写入映射。</dd>
</dl>

## 返回值

返回与指定键关联的当前值（已有的或刚计算出来的）；如果函数返回 `null`，则返回 `null`。键已有非 `null` 映射时直接返回该映射，函数不会被调用；键映射到 `null` 时按“缺失”处理并尝试计算。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` 且这个 map 不支持 `null` 键，或 `mappingFunction` 为 `null` | `NullPointerException` |
| 这个 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 键或值的类型不允许存入这个 map（可选） | `ClassCastException` |

## 示例

**多值 map 与缓存惯用法**

<!-- doctest java/util/Map/MapJob044.java#computeIfAbsent-basic -->
```java
Map<String, List<String>> groups = new HashMap<>();
groups.computeIfAbsent("fruit", k -> new ArrayList<>()).add("apple");
groups.computeIfAbsent("fruit", k -> new ArrayList<>()).add("pear");
groups.computeIfAbsent("veg", k -> new ArrayList<>()).add("carrot");
System.out.println("多值 map fruit -> " + groups.get("fruit"));
// => 多值 map fruit -> [apple, pear]
System.out.println("多值 map veg -> " + groups.get("veg"));
// => 多值 map veg -> [carrot]
Map<String, String> cache = new LinkedHashMap<>();
cache.put("k1", "cached");
final int[] calls = {0};
String got = cache.computeIfAbsent("k1", k -> {
    calls[0]++;
    return "new";
});
System.out.println("已有映射不调用函数 -> " + got + "，调用次数 " + calls[0]);
// => 已有映射不调用函数 -> cached，调用次数 0
String computed = cache.computeIfAbsent("k2", k -> {
    calls[0]++;
    return "v-" + k;
});
System.out.println("缺失时计算 -> " + computed + "，调用次数 " + calls[0]);
// => 缺失时计算 -> v-k2，调用次数 1
System.out.println("函数返回 null 不写入 -> " + cache.computeIfAbsent("k3", k -> null) + "，containsKey -> " + cache.containsKey("k3"));
// => 函数返回 null 不写入 -> null，containsKey -> false
```
<!-- /doctest -->

**空函数与空键**

<!-- doctest java/util/Map/MapJob044.java#computeIfAbsent-errors -->
```java
Map<String, String> ciaErr = new HashMap<>();
try {
    ciaErr.computeIfAbsent("k", null);
} catch (NullPointerException ex) {
    System.out.println("mappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => mappingFunction 为 null -> NullPointerException
}
Map<String, String> ciaTree = new TreeMap<>();
try {
    ciaTree.computeIfAbsent(null, k -> "v");
} catch (NullPointerException ex) {
    System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
// => 自然顺序 TreeMap 的 null 键 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#computeIfAbsent}}

## 参见

- {{Jref java.util.Map#compute}} —— 无论是否存在都按旧值重新计算
- {{Jref java.util.Map#computeIfPresent}} —— 只在已有映射时计算
- {{Jref java.util.Map#putIfAbsent}} —— 不计算，直接放入给定值
- [`Map`](../index.md) —— 这个接口的全部成员
