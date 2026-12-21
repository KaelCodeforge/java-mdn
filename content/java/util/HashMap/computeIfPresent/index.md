---
title: computeIfPresent()
compat: java.util.HashMap#computeIfPresent
---

# computeIfPresent()

```java
public V computeIfPresent(K key, java.util.function.BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

## 描述

`HashMap` 的 **`computeIfPresent`** 只在指定键当前已有非 `null` 映射时，根据键和当前值计算新映射；如果键不存在或映射为 `null`，则不调用函数并返回 `null`。

如果重映射函数返回非 `null`，该值会替换旧值并作为返回值；如果函数返回 `null`，该键的映射会被删除。如果函数本身抛出未受检异常，异常会原样重抛，当前映射保持不变。

默认实现说明（`@implSpec`）：默认实现对当前 `map` 执行以下步骤，然后返回当前值；若此时映射已不存在，则返回 `null`：

    if (map.get(key) != null) {
        V oldValue = map.get(key);
        V newValue = remappingFunction.apply(key, oldValue);
        if (newValue != null)
            map.put(key, newValue);
        else
            map.remove(key);
    }

默认实现不对本方法的同步或原子性作任何保证。任何提供原子性保证的实现都必须重写此方法，并说明其并发特性。特别是，`java.util.concurrent.ConcurrentMap` 子接口的所有实现都必须说明：是否仅在值不存在时才原子地应用该函数一次。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与计算结果关联的键；<code>HashMap</code> 允许 <code>null</code> 键。</dd>
<dt><code>remappingFunction</code></dt>
<dd>根据键和当前非 <code>null</code> 旧值计算新值的函数；仅在键存在且当前值非 <code>null</code> 时调用。返回 <code>null</code> 表示删除映射。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的新值；如果键不存在、映射为 `null`，或者重映射函数返回 `null`（此时映射被移除），则返回 `null`。只有键当前有非 `null` 映射时函数才会被调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` 且此 map 不支持 `null` 键，或 `remappingFunction` 为 `null` | `NullPointerException` |
| 重映射函数抛出未受检异常 | 原样重抛该异常，当前映射保持不变 |
| `put` 操作不受此 map 支持（可选） | `UnsupportedOperationException` |
| 指定键或值的类阻止其存入此 map（可选） | `ClassCastException` |

## 示例

**存在时计算、返回 null 时删除**

<!-- doctest java/util/HashMap/HashMapJob047.java#computeIfPresent-basic -->
```java
HashMap<String, Integer> cip = new HashMap<String, Integer>();
cip.put("a", 1);
final int[] cipCalls = {0};
System.out.println("存在时计算 -> " + cip.computeIfPresent("a", (k, v) -> { cipCalls[0]++; return v + 10; }));
// => 存在时计算 -> 11
System.out.println("缺失时不计算 -> " + cip.computeIfPresent("missing", (k, v) -> { cipCalls[0]++; return 1; }));
// => 缺失时不计算 -> null
cip.put("n", null);
System.out.println("映射为 null 时不计算 -> " + cip.computeIfPresent("n", (k, v) -> { cipCalls[0]++; return 2; }));
// => 映射为 null 时不计算 -> null
System.out.println("函数调用次数 -> " + cipCalls[0]);
// => 函数调用次数 -> 1
System.out.println("函数返回 null 移除映射 -> " + cip.computeIfPresent("a", (k, v) -> null) + "，containsKey(a) -> " + cip.containsKey("a"));
// => 函数返回 null 移除映射 -> null，containsKey(a) -> false
```
<!-- /doctest -->

**空重映射函数**

<!-- doctest java/util/HashMap/HashMapJob047.java#computeIfPresent-errors -->
```java
HashMap<String, Integer> cipErr = new HashMap<String, Integer>();
cipErr.put("a", 1);
try {
    cipErr.computeIfPresent("a", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => remappingFunction 为 null -> NullPointerException
}
System.out.println("原映射未受影响 -> " + cipErr.get("a"));
// => 原映射未受影响 -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#computeIfPresent}}

## 参见

- {{Jref java.util.HashMap#compute}} —— 无论键是否存在都计算，旧值可为 `null`
- {{Jref java.util.HashMap#computeIfAbsent}} —— 只在缺失或映射为 `null` 时计算
- {{Jref java.util.HashMap#remove}} —— 直接删除指定键的映射
- {{Jref java.util.Map#computeIfPresent}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
