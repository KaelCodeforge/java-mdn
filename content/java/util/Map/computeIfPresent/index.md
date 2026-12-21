---
title: computeIfPresent()
compat: java.util.Map#computeIfPresent
---

# computeIfPresent()

```java
public V computeIfPresent(K key, java.util.function.BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

## 描述

`Map` 的 **`computeIfPresent`** 在指定键当前存在非 `null` 映射时，用键和当前值计算一个新映射；如果计算结果为 `null`，则删除该键的映射。

如果键没有映射，或者映射到 `null`，则不做任何事并返回 `null`，函数不会被调用。如果函数返回 `null`，映射会被移除；如果函数抛出未受检异常，异常会原样重抛，当前映射保持不变。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与结果值关联的键。</dd>
<dt><code>remappingFunction</code></dt>
<dd>用键和当前值计算新值的函数；返回 <code>null</code> 表示删除该键的映射。</dd>
</dl>

## 返回值

返回与指定键关联的新值；如果键没有映射、映射为 `null`，或函数返回 `null`，则返回 `null`。函数返回 `null` 时，原有映射会被删除。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` 且这个 map 不支持 `null` 键，或 `remappingFunction` 为 `null` | `NullPointerException` |
| 这个 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 键或值的类型不允许存入这个 map（可选） | `ClassCastException` |

## 示例

**只对存在的键重算**

<!-- doctest java/util/Map/MapJob044.java#computeIfPresent-basic -->
```java
Map<String, Integer> stock = new LinkedHashMap<>();
stock.put("apple", 5);
System.out.println("存在的键重算 -> " + stock.computeIfPresent("apple", (k, v) -> v + 3));
// => 存在的键重算 -> 8
System.out.println("重算后 -> " + stock);
// => 重算后 -> {apple=8}
System.out.println("不存在的键 -> " + stock.computeIfPresent("pear", (k, v) -> 1) + "，仍不含 pear -> " + !stock.containsKey("pear"));
// => 不存在的键 -> null，仍不含 pear -> true
System.out.println("函数返回 null 删除 -> " + stock.computeIfPresent("apple", (k, v) -> null));
// => 函数返回 null 删除 -> null
System.out.println("删除后 containsKey -> " + stock.containsKey("apple"));
// => 删除后 containsKey -> false
```
<!-- /doctest -->

**空函数与异常**

<!-- doctest java/util/Map/MapJob044.java#computeIfPresent-errors -->
```java
Map<String, Integer> cipErr = new LinkedHashMap<>();
cipErr.put("a", 1);
try {
    cipErr.computeIfPresent("a", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => remappingFunction 为 null -> NullPointerException
}
try {
    cipErr.computeIfPresent("a", (k, v) -> {
        throw new IllegalStateException("boom");
    });
} catch (IllegalStateException ex) {
    System.out.println("函数抛异常 -> " + ex.getClass().getSimpleName() + "，原映射不变 -> " + cipErr.get("a"));
// => 函数抛异常 -> IllegalStateException，原映射不变 -> 1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#computeIfPresent}}

## 参见

- {{Jref java.util.Map#compute}} —— 键不存在时也会调用函数
- {{Jref java.util.Map#computeIfAbsent}} —— 只在缺少映射时计算
- {{Jref java.util.Map#replace}} —— 不经过函数，直接替换值
- [`Map`](../index.md) —— 这个接口的全部成员
