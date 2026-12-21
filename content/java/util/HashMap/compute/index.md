---
title: compute()
compat: java.util.HashMap#compute
---

# compute()

```java
public V compute(K key, java.util.function.BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

## 描述

`HashMap` 的 **`compute`** 尝试为指定键及其当前映射值计算新映射：无论键是否存在都会调用重映射函数，键不存在时函数收到的旧值为 `null`。

函数返回非 `null` 时，返回值会被存入 map（键不存在则新建映射，已存在则替换）；函数返回 `null` 时，该键的映射会被删除（原本不存在则保持不存在）。如果函数本身抛出未受检异常，异常会原样重抛，当前映射保持不变。

一个常见用法是「不存在就创建，存在就追加」，例如 `map.compute(key, (k, v) -> (v == null) ? msg : v.concat(msg))`；这种合并场景用 `merge` 往往更简洁。

### 实现说明

`Map` 接口给出的默认实现等价于对此 `map` 执行以下步骤，然后返回当前值（不存在则返回 `null`）：

```java
// HashMap.compute 的默认实现（Map 接口约定）
V oldValue = map.get(key);
V newValue = remappingFunction.apply(key, oldValue);
if (oldValue != null) {
    if (newValue != null)
        map.put(key, newValue);
    else
        map.remove(key);
} else {
    if (newValue != null)
        map.put(key, newValue);
    else
        return null;
}
```

默认实现不保证此方法的同步或原子性。任何提供原子性保证的实现都必须重写本方法并说明其并发性质。特别是 `java.util.concurrent.ConcurrentMap` 的子接口实现必须说明：是否仅在值不存在时才原子地应用函数一次。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与计算结果关联的键；<code>HashMap</code> 允许 <code>null</code> 键。</dd>
<dt><code>remappingFunction</code></dt>
<dd>根据键和当前旧值计算新值的函数；键不存在或映射为 <code>null</code> 时旧值参数为 <code>null</code>。函数不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的新值；如果重映射函数返回 `null`，则对应映射被移除（或原本就不存在），方法返回 `null`。键的旧值不存在时，传给函数的旧值为 `null`，但方法本身不会仅因旧值为 `null` 就跳过函数：这与 `computeIfPresent` 不同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键为 `null` 且此 map 不支持 null 键，或 `remappingFunction` 为 `null` | `NullPointerException` |
| 重映射函数抛出未受检异常 | 原样重抛该异常，当前映射保持不变 |
| 此 map 不支持 `put` 操作 | `UnsupportedOperationException`（可选） |
| 指定的键或值的类不允许存入此 map | `ClassCastException`（可选） |

## 示例

**计算、更新与删除**

<!-- doctest java/util/HashMap/HashMapJob047.java#compute-basic -->
```java
HashMap<String, Integer> comp = new HashMap<String, Integer>();
System.out.println("缺失时 compute(a) 收到旧值 null -> " + comp.compute("a", (k, v) -> v == null ? 1 : v + 1));
// => 缺失时 compute(a) 收到旧值 null -> 1
System.out.println("已有值时 compute(a) 收到旧值 -> " + comp.compute("a", (k, v) -> v + 1));
// => 已有值时 compute(a) 收到旧值 -> 2
System.out.println("compute(a) 返回 null 会删除 -> " + comp.compute("a", (k, v) -> null));
// => compute(a) 返回 null 会删除 -> null
System.out.println("删除后 containsKey(a) -> " + comp.containsKey("a"));
// => 删除后 containsKey(a) -> false
comp.put("b", 5);
try {
    comp.compute("b", (k, v) -> {
        throw new IllegalStateException("计算失败");
    });
} catch (IllegalStateException ex) {
    System.out.println("函数抛异常透传 -> " + ex.getMessage());
// => 函数抛异常透传 -> 计算失败
}
System.out.println("抛异常后原映射保留 -> " + comp.get("b"));
// => 抛异常后原映射保留 -> 5
```
<!-- /doctest -->

**空函数与 null 键**

<!-- doctest java/util/HashMap/HashMapJob047.java#compute-errors -->
```java
HashMap<String, Integer> compErr = new HashMap<String, Integer>();
try {
    compErr.compute("a", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => remappingFunction 为 null -> NullPointerException
}
System.out.println("HashMap 允许 null 键 -> " + compErr.compute(null, (k, v) -> 42));
// => HashMap 允许 null 键 -> 42
System.out.println("null 键映射可读 -> " + compErr.get(null));
// => null 键映射可读 -> 42
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#compute}}

## 参见

- {{Jref java.util.HashMap#computeIfPresent}} —— 只在已有非 `null` 映射时计算
- {{Jref java.util.HashMap#computeIfAbsent}} —— 只在缺失或映射为 `null` 时计算
- {{Jref java.util.HashMap#merge}} —— 合并键值对，返回 `null` 时删除
- {{Jref java.util.Map#compute}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
