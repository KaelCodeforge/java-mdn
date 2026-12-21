---
title: computeIfAbsent()
compat: java.util.HashMap#computeIfAbsent
---

# computeIfAbsent()

```java
public V computeIfAbsent(K key, java.util.function.Function<? super K, ? extends V> mappingFunction)
```

## 描述

`HashMap` 的 **`computeIfAbsent`** 在键还没有映射（或者映射到 `null`）时，用给定函数计算一个值并写入 map；如果键已经有非 `null` 的映射，则直接返回现有值，不调用函数。

如果函数返回 `null`，不会记录任何映射。如果函数本身抛出未受检异常，异常会原样重抛，也不会记录映射。最常见的用法是构造一个新对象作为初始值或缓存记忆化结果，例如 `map.computeIfAbsent(key, k -> new Value(f(k)))`；也常用于实现一个键对应多个值的 `Map<K, Collection<V>>`，例如 `map.computeIfAbsent(key, k -> new HashSet<V>()).add(v);`。

`Map` 接口给出的默认实现等价于对当前 map 执行以下步骤，然后返回当前值（如果现在不存在则返回 `null`）：

```java
// Map.computeIfAbsent 的默认实现步骤
if (map.get(key) == null) {
    V newValue = mappingFunction.apply(key);
    if (newValue != null)
        map.put(key, newValue);
}
```

默认实现不保证此方法的同步或原子性属性。任何提供原子性保证的实现都必须重写此方法并说明其并发属性；特别是 `java.util.concurrent.ConcurrentMap` 的所有实现，都必须说明仅在值不存在时函数是否以原子方式只应用一次。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与计算出的值关联的键；<code>HashMap</code> 允许 <code>null</code> 键。</dd>
<dt><code>mappingFunction</code></dt>
<dd>根据键计算值的函数，仅在键没有映射或映射为 <code>null</code> 时调用；返回 <code>null</code> 表示不写入映射。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的当前值（已有的或刚计算出来的）；如果函数返回 `null`，则返回 `null`，且不会写入映射。键已有非 `null` 映射时直接返回该值，映射函数不会执行；键映射到 `null` 时按「缺失」处理并执行函数，用计算结果覆盖原来的 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` 且此 map 不支持 `null` 键（`HashMap` 允许 `null` 键，因此不会因此抛异常） | `NullPointerException` |
| `mappingFunction` 为 `null` | `NullPointerException` |
| `put` 操作不受此 map 支持（可选） | `UnsupportedOperationException` |
| 键或值的类型不允许存入此 map（可选） | `ClassCastException` |
| 映射函数抛出未受检异常 | 原样重抛该异常，不记录映射 |

## 示例

**缺失时计算、已有值直接返回**

<!-- doctest java/util/HashMap/HashMapJob047.java#computeIfAbsent-basic -->
```java
HashMap<String, Integer> cia = new HashMap<String, Integer>();
final int[] calls = {0};
System.out.println("缺失时计算 -> " + cia.computeIfAbsent("a", k -> { calls[0]++; return 10; }));
// => 缺失时计算 -> 10
System.out.println("已有非 null 映射不调用函数 -> " + cia.computeIfAbsent("a", k -> { calls[0]++; return 99; }));
// => 已有非 null 映射不调用函数 -> 10
System.out.println("函数调用次数 -> " + calls[0]);
// => 函数调用次数 -> 1
cia.put("n", null);
System.out.println("映射为 null 视为缺失并计算 -> " + cia.computeIfAbsent("n", k -> 20));
// => 映射为 null 视为缺失并计算 -> 20
System.out.println("函数返回 null 不写入 -> " + cia.computeIfAbsent("z", k -> null) + "，containsKey(z) -> " + cia.containsKey("z"));
// => 函数返回 null 不写入 -> null，containsKey(z) -> false
```
<!-- /doctest -->

**空函数与 null 键**

<!-- doctest java/util/HashMap/HashMapJob047.java#computeIfAbsent-errors -->
```java
HashMap<String, String> ciaErr = new HashMap<String, String>();
try {
    ciaErr.computeIfAbsent("a", null);
} catch (NullPointerException ex) {
    System.out.println("mappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => mappingFunction 为 null -> NullPointerException
}
System.out.println("null 键也可计算 -> " + ciaErr.computeIfAbsent(null, k -> "null-key-value"));
// => null 键也可计算 -> null-key-value
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#computeIfAbsent}}

## 参见

- {{Jref java.util.HashMap#putIfAbsent}} —— 不计算，直接放入给定值
- {{Jref java.util.HashMap#compute}} —— 无论键是否存在都按旧值重新计算
- {{Jref java.util.HashMap#computeIfPresent}} —— 只在已有非 `null` 映射时计算
- {{Jref java.util.Map#computeIfAbsent}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
