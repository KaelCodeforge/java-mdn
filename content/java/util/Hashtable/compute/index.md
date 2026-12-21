---
title: compute()
compat: java.util.Hashtable#compute
---

# compute()

```java
public V compute(K key, java.util.function.BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

## 描述

`Hashtable` 的 **`compute(K key, BiFunction remappingFunction)`** 方法尝试为指定键计算新值，并把结果写回表中。无论键当前是否存在，都会调用 `remappingFunction`：键不存在时传入的旧值是 `null`，键存在时传入当前映射值。

计算结果分三种情况：

| 函数返回值 | 表中发生的变化 | 方法返回 |
|---|---|---|
| 非 `null` | 不存在则新增，已存在则覆盖 | 该新值 |
| `null` 且键存在 | 删除该键对应的映射 | `null` |
| `null` 且键本来就不存在 | 什么都不做，保持不存在 | `null` |

如果函数本身抛出非受检异常，异常会原样重新抛出，当前映射保持不变。方法整体是同步的，适合做“读取-计算-写回”的原子更新。由于 `Hashtable` 不允许 `null` 值，函数返回 `null` 的含义就是删除映射；要追加一个字符串，可以写成 `map.compute(key, (k, v) -> (v == null) ? msg : v.concat(msg))`，更简单的场景也可以看 {{Jref java.util.Hashtable#merge}}。

官方默认实现（`Map` 接口）等价于对此 map 执行以下步骤，然后返回当前值；若不存在映射则返回 `null`：

```java
// Hashtable.compute（Map 默认实现）等价于：
V oldValue = map.get(key);
V newValue = remappingFunction.apply(key, oldValue);
if (oldValue != null) {
    if (newValue != null) {
        map.put(key, newValue);
    } else {
        map.remove(key);
    }
} else {
    if (newValue != null) {
        map.put(key, newValue);
    } else {
        return null;
    }
}
```

默认实现不保证此方法的同步性或原子性；任何提供原子性保证的实现都必须重写此方法并说明其并发性质。特别地，`ConcurrentMap` 子接口的所有实现都必须说明：是否仅在值不存在时才以原子方式应用该函数一次。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要关联新值的键，不能为 <code>null</code>。</dd>
<dt><code>remappingFunction</code></dt>
<dd>用于计算新值的函数，接收当前键与该键现有的值（键不存在时为 <code>null</code>），返回要保存的新值；返回 <code>null</code> 表示删除映射。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的新值。如果函数返回 `null`，映射会被移除（或原本就不存在），方法返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` 且此 map 不支持 `null` 键（`Hashtable` 即如此） | `NullPointerException` |
| `remappingFunction` 为 `null` | `NullPointerException` |
| 此 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 指定的键或值的类型不允许存入此 map（可选） | `ClassCastException` |

## 示例

**键不存在时计算并插入**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#compute-insert -->
```java
Hashtable<String, Integer> counts = new Hashtable<String, Integer>();
Integer first = counts.compute("apple", (k, v) -> (v == null) ? 1 : v + 1);
System.out.println("不存在时 compute 返回 -> " + first);
// => 不存在时 compute 返回 -> 1
System.out.println("计算后 get(\"apple\") -> " + counts.get("apple"));
// => 计算后 get("apple") -> 1
```
<!-- /doctest -->

**键已存在时基于旧值更新**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#compute-update -->
```java
Hashtable<String, Integer> counts2 = new Hashtable<String, Integer>();
counts2.put("apple", 2);
Integer updated = counts2.compute("apple", (k, v) -> v + 10);
System.out.println("已存在时 compute 返回 -> " + updated);
// => 已存在时 compute 返回 -> 12
System.out.println("计算时拿到的旧值 -> " + (updated == 12));
// => 计算时拿到的旧值 -> true
```
<!-- /doctest -->

**函数返回 null 时删除映射**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#compute-remove -->
```java
Hashtable<String, Integer> counts3 = new Hashtable<String, Integer>();
counts3.put("apple", 5);
Integer removed = counts3.compute("apple", (k, v) -> null);
System.out.println("函数返回 null 时返回值 -> " + removed);
// => 函数返回 null 时返回值 -> null
System.out.println("此后 containsKey(\"apple\") -> " + counts3.containsKey("apple"));
// => 此后 containsKey("apple") -> false
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#compute-errors -->
```java
Hashtable<String, Integer> table2 = new Hashtable<String, Integer>();
try {
    table2.compute("a", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getName());
// => remappingFunction 为 null -> java.lang.NullPointerException
}
try {
    table2.compute(null, (k, v) -> 1);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getName());
// => key 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#compute}}

## 参见

- {{Jref java.util.Hashtable#computeIfAbsent}} —— 仅在键不存在时计算
- {{Jref java.util.Hashtable#computeIfPresent}} —— 仅在键存在时计算
- {{Jref java.util.Hashtable#merge}} —— 把一个非 null 值与现有值合并
- {{Jref java.util.Hashtable#get}} —— 读取当前值
- [`Hashtable`](../index.md) —— 这个类型的全部成员
