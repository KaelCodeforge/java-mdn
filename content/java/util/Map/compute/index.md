---
title: compute()
compat: java.util.Map#compute
---

# compute()

```java
public V compute(K key, java.util.function.BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

## 描述

`Map` 的 **`compute`** 按键尝试计算一个新值并写入 map：计算时同时拿到键和该键当前的映射值（没有映射时旧值为 `null`）；如果计算结果是 `null`，则删除该键的映射。

它要么创建、要么更新一个映射。例如给某个键拼接字符串：

```java
map.compute(key, (k, v) -> (v == null) ? msg : v.concat(msg));
```

如果函数返回 `null`，映射会被移除（原本就不存在则保持不存在）。如果函数本身抛出未受检异常，异常会原样重抛，当前映射保持不变。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与结果值关联的键。</dd>
<dt><code>remappingFunction</code></dt>
<dd>用键和当前值计算新值的函数；第一个参数是键，第二个参数是当前映射值，没有映射时为 <code>null</code>。返回 <code>null</code> 表示删除该键的映射。</dd>
</dl>

## 返回值

返回与指定键关联的新值；没有新值时返回 `null`。具体来说：函数返回非 `null` 时写入 map 并返回该值；函数返回 `null` 时删除已有映射（如果存在）并返回 `null`；键原本不存在且函数返回 `null` 时不做任何修改，同样返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` 且这个 map 不支持 `null` 键，或 `remappingFunction` 为 `null` | `NullPointerException` |
| 这个 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 键或值的类型不允许存入这个 map（可选） | `ClassCastException` |

## 示例

**按旧值计算并写回**

<!-- doctest java/util/Map/MapJob044.java#compute-basic -->
```java
Map<String, Integer> counts = new LinkedHashMap<>();
counts.put("x", 3);
System.out.println("compute 旧值 3 -> " + counts.compute("x", (k, v) -> v + 1));
// => compute 旧值 3 -> 4
System.out.println("compute 后 map -> " + counts);
// => compute 后 map -> {x=4}
System.out.println("compute 不存在的键 -> " + counts.compute("y", (k, v) -> v == null ? 10 : v + 1));
// => compute 不存在的键 -> 10
System.out.println("加入 y 后 map -> " + counts);
// => 加入 y 后 map -> {x=4, y=10}
System.out.println("compute 返回 null 删除 -> " + counts.compute("x", (k, v) -> null));
// => compute 返回 null 删除 -> null
System.out.println("删除后 containsKey(\"x\") -> " + counts.containsKey("x"));
// => 删除后 containsKey("x") -> false
System.out.println("对不存在的键返回 null -> " + counts.compute("z", (k, v) -> null) + "，仍不存在 -> " + !counts.containsKey("z"));
// => 对不存在的键返回 null -> null，仍不存在 -> true
```
<!-- /doctest -->

**空函数与异常**

<!-- doctest java/util/Map/MapJob044.java#compute-errors -->
```java
Map<String, Integer> computeErr = new LinkedHashMap<>();
computeErr.put("a", 1);
try {
    computeErr.compute("a", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => remappingFunction 为 null -> NullPointerException
}
try {
    computeErr.compute("a", (k, v) -> {
        throw new IllegalStateException("计算失败");
    });
} catch (IllegalStateException ex) {
    System.out.println("函数抛异常 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage() + "，原值保留 -> " + computeErr.get("a"));
// => 函数抛异常 -> IllegalStateException：计算失败，原值保留 -> 1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#compute}}

## 参见

- {{Jref java.util.Map#computeIfAbsent}} —— 只有键没有映射时才计算
- {{Jref java.util.Map#computeIfPresent}} —— 只有键有映射时才计算
- {{Jref java.util.Map#merge}} —— 把新值并入已有值，别处另有实现时更简单
- [`Map`](../index.md) —— 这个接口的全部成员
