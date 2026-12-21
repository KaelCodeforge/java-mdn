---
title: putIfAbsent()
compat: java.util.Hashtable#putIfAbsent
---

# putIfAbsent()

```java
public V putIfAbsent(K key, V value)
```

## 描述

`Hashtable` 的 **`putIfAbsent`** 是「键还没映射时才写入」的原子操作：键不存在就把给定值放进去并返回 `null`；键已经存在则保留原值不动，返回已有的值。

它对应 `Map` 接口的 `putIfAbsent` 默认方法，`Hashtable` 把它重写成了 `synchronized` 方法，因此在并发场景下「检查不存在」和「写入」是一步完成的。由于 `Hashtable` 不允许 `null` 值，键一旦存在就一定有非 `null` 值，不会出现「已映射到 `null`」需要区分的情况。

**默认实现（`Map` 接口约定）**

官方 javadoc 的 `@implSpec` 说明：默认实现对该 `map` 等价于：

```java
V v = map.get(key);
if (v == null)
    v = map.put(key, value);
return v;
```

默认实现不保证该方法的同步或原子性属性。任何提供原子性保证的实现都必须重写此方法并说明其并发属性；`Hashtable` 就是这样重写并同步化的。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要关联值的键。不能为 <code>null</code>，否则在计算哈希时抛 <code>NullPointerException</code>。</dd>
<dt><code>value</code></dt>
<dd>键缺失时写入的值。不能为 <code>null</code>。</dd>
</dl>

## 返回值

- 键原本不存在：写入 `value` 并返回 `null`。
- 键原本存在：**不覆盖**，返回原来关联的值。
- 返回值不是原对象本身，而是键原先映射的值（或 `null`）。

按 `Map.putIfAbsent` 的一般约定，返回 `null` 也可能表示 map 之前已把该键映射到 `null`（前提是实现允许 `null` 值）；`Hashtable` 不允许 `null` 值，因此这里返回 `null` 只表示此前没有映射。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value` 为 `null` | `NullPointerException` |
| `key` 为 `null` | `NullPointerException` |
| 指定的键或值为 `null`，且该 map 不允许 `null` 键或值（可选；`Hashtable` 不允许） | `NullPointerException` |
| 该 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 键或值的类型不适用于该 map（可选） | `ClassCastException` |
| 键或值的某个属性阻止其存入该 map（可选） | `IllegalArgumentException` |

## 示例

**不存在时写入，已存在时保留旧值**

<!-- doctest java/util/Hashtable/HashtableJob037.java#putIfAbsent-basic -->
```java
Hashtable<String, Integer> absent = new Hashtable<>();
Integer first = absent.putIfAbsent("x", 10);
System.out.println("键不存在时返回：" + first + "，存入后 get：" + absent.get("x"));
// => 键不存在时返回：null，存入后 get：10
Integer second = absent.putIfAbsent("x", 20);
System.out.println("键已存在时返回旧值：" + second + "，get 仍是：" + absent.get("x"));
// => 键已存在时返回旧值：10，get 仍是：10
```
<!-- /doctest -->

**`null` 键或 `null` 值都会被拒绝**

<!-- doctest java/util/Hashtable/HashtableJob037.java#putIfAbsent-null -->
```java
Hashtable<String, Integer> absentNull = new Hashtable<>();
try {
    absentNull.putIfAbsent("x", null);
} catch (NullPointerException e) {
    System.out.println("值为 null 抛：" + e.getClass().getSimpleName());
// => 值为 null 抛：NullPointerException
}
try {
    absentNull.putIfAbsent(null, 1);
} catch (NullPointerException e) {
    System.out.println("键为 null 抛：" + e.getClass().getSimpleName());
// => 键为 null 抛：NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#putIfAbsent}}

## 参见

- {{Jref java.util.Hashtable#put}} —— 无条件写入并返回旧值，会覆盖已有映射
- {{Jref java.util.Hashtable#get}} —— 只读查询键对应的值
- {{Jref java.util.Hashtable#replace}} —— 键存在时才覆盖
- [`Hashtable`](../index.md) —— 这个类型的全部成员
