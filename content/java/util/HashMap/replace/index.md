---
title: replace()
compat: java.util.HashMap#replace
---

# replace()

```java
public V replace(K key, V value)
public boolean replace(K key, V oldValue, V newValue)
```

## 描述

`HashMap` 的 **`replace`** 有两个重载：`replace(K key, V value)` 仅在指定键当前已有映射时把它的值替换为给定值；`replace(K key, V oldValue, V newValue)` 仅在指定键当前映射到 `oldValue` 时才替换为 `newValue`。

单参数值重载只要求键存在映射，不关心旧值是什么：键不存在时什么也不做并返回 `null`。如果键存在但旧值恰好是 `null`，它同样会被替换为新值，返回值也是 `null`，因此不能仅凭返回 `null` 判断是否替换成功。

三参数重载先比较当前值与 `oldValue` 是否相等（使用 `equals`，允许为 `null`），相等才写入 `newValue` 并返回 `true`，否则不修改并返回 `false`。`HashMap` 允许 `null` 键和 `null` 值，两个重载对这些情况都不会抛出空指针异常。

官方对 `Map` 默认实现的说明（@implSpec）：`replace(K, V)` 等价于

```java
// HashMap 沿用的 Map.replace 默认实现说明（两参数）
if (map.containsKey(key)) {
    return map.put(key, value);
} else return null;
```

`replace(K, V, V)` 等价于

```java
// HashMap 沿用的 Map.replace 默认实现说明（三参数）
if (map.containsKey(key) && Objects.equals(map.get(key), oldValue)) {
    map.put(key, newValue);
    return true;
} else return false;
```

默认实现不保证此方法的同步或原子性，任何提供原子性保证的实现都必须重写此方法并说明其并发特性。另外，对于不支持 `null` 值的 map，如果 `oldValue` 为 `null`（且 `newValue` 也不为 `null`），默认实现不会抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要替换其关联值的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
<dt><code>value</code></dt>
<dd><code>replace(K, V)</code> 中要与键关联的新值；可以为 <code>null</code>。</dd>
<dt><code>oldValue</code></dt>
<dd><code>replace(K, V, V)</code> 中期望该键当前关联的值；仅当当前值与它 <code>equals</code> 相等时才替换，可以为 <code>null</code>。</dd>
<dt><code>newValue</code></dt>
<dd><code>replace(K, V, V)</code> 中条件满足时要写入的新值；可以为 <code>null</code>。</dd>
</dl>

## 返回值

`replace(K key, V value)` 返回该键之前关联的值；如果该键没有映射，返回 `null`（返回 `null` 也可能表示之前的值就是 `null`，此时替换仍然发生了）。

`replace(K key, V oldValue, V newValue)` 返回 `boolean`：如果值被替换则返回 `true`；否则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 此 map 不支持 `put` 操作（可选行为） | `UnsupportedOperationException` |
| 指定的键或值的类不允许存入此 map（可选行为） | `ClassCastException` |
| 指定的键或值为 `null`，且此 map 不允许 `null` 键或值；三参数重载中 `oldValue` 为 `null` 且此 map 不允许 `null` 值（可选行为） | `NullPointerException` |
| 指定的键或值的某个属性不允许存入此 map | `IllegalArgumentException` |

这些是官方 `Map.replace` 约定允许具体实现抛出的异常；`HashMap` 允许 `null` 键和值，不会因键或值为 `null` 抛出 `NullPointerException`。

## 示例

**两种重载的替换与条件判断**

<!-- doctest java/util/HashMap/HashMapJob047.java#replace-basic -->
```java
HashMap<String, Integer> rp = new HashMap<String, Integer>();
rp.put("a", 1);
rp.put("nullVal", null);
System.out.println("replace(a, 10) 返回旧值 -> " + rp.replace("a", 10));
// => replace(a, 10) 返回旧值 -> 1
System.out.println("a 现在的值 -> " + rp.get("a"));
// => a 现在的值 -> 10
System.out.println("replace 不存在的键 -> " + rp.replace("missing", 5) + "，containsKey -> " + rp.containsKey("missing"));
// => replace 不存在的键 -> null，containsKey -> false
System.out.println("replace(nullVal, 3) 返回 null 但会写入 -> " + rp.replace("nullVal", 3) + "，当前值 -> " + rp.get("nullVal"));
// => replace(nullVal, 3) 返回 null 但会写入 -> null，当前值 -> 3
System.out.println("replace(a, 10, 20) 两项匹配 -> " + rp.replace("a", 10, 20) + "，当前值 -> " + rp.get("a"));
// => replace(a, 10, 20) 两项匹配 -> true，当前值 -> 20
System.out.println("replace(a, 10, 30) 旧值不匹配 -> " + rp.replace("a", 10, 30) + "，当前值仍为 -> " + rp.get("a"));
// => replace(a, 10, 30) 旧值不匹配 -> false，当前值仍为 -> 20
System.out.println("replace(missing, 1, 2) -> " + rp.replace("missing", 1, 2));
// => replace(missing, 1, 2) -> false
rp.put("n", null);
System.out.println("replace(n, null, 8) 匹配 null -> " + rp.replace("n", null, 8) + "，当前值 -> " + rp.get("n"));
// => replace(n, null, 8) 匹配 null -> true，当前值 -> 8
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#replace-T-T, java.util.HashMap#replace-T-T-T}}

## 参见

- {{Jref java.util.HashMap#replaceAll}} —— 用函数批量替换所有值
- {{Jref java.util.HashMap#put}} —— 无条件放入或覆盖
- {{Jref java.util.HashMap#remove}} —— 条件删除
- {{Jref java.util.Map#replace}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
