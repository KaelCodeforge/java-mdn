---
title: putIfAbsent()
compat: java.util.HashMap#putIfAbsent
---

# putIfAbsent()

```java
public V putIfAbsent(K key, V value)
```

## 描述

`HashMap` 的 **`putIfAbsent`** 在指定键还没有关联值（不存在映射，或者映射为 `null`）时，把它与给定值关联并返回 `null`；否则不修改 map，返回该键当前的值。

它相当于「先 `get`，为 `null` 再 `put`」。注意判断是否缺失的标准是值是否为 `null`，而不是键是否存在：如果键存在但映射为 `null`，会被替换成给定值，并返回旧的 `null`。`HashMap` 允许 `null` 键和 `null` 值，因此两个参数都可以传 `null`。

`Map` 接口给出的默认实现（`@implSpec`）对此 map 等价于：

```java
// putIfAbsent 的默认实现
V v = map.get(key);
if (v == null) {
    v = map.put(key, value);
}
return v;
```

默认实现不保证该方法的同步或原子性属性；任何要提供原子性保证的实现都必须重写此方法并说明其并发属性。`HashMap` 重写了 `putIfAbsent` 来直接完成查找和写入，但 `HashMap` 本身不是线程安全的，不提供跨线程的原子性。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与指定值关联的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
<dt><code>value</code></dt>
<dd>当键缺失或映射为 <code>null</code> 时要关联的值；可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的先前值；如果该键没有映射则返回 `null`。如果指定键之前没有映射，或者映射为 `null`，则把 `value` 存入并返回 `null`；如果指定键已有非 `null` 的当前值，则不做修改并返回那个当前值。返回 `null` 也可能表示 map 之前把该键映射到了 `null`（`HashMap` 支持 `null` 值）。

## 异常

以下是 `Map` 接口为 `putIfAbsent` 声明的异常，均为**可选**，由具体实现决定是否抛出：

| 情况 | 抛出的异常 |
|---|---|
| 此 map 不支持 `put` 操作 | `UnsupportedOperationException` |
| 键或值的类型不适用于此 map | `ClassCastException` |
| 指定的键或值为 `null`，而此 map 不允许 `null` 键或值 | `NullPointerException` |
| 指定的键或值的某个属性阻止其被存储到此 map 中 | `IllegalArgumentException` |

`HashMap` 允许 `null` 键和 `null` 值，正常使用时不会因 `null` 参数抛出 `NullPointerException`。

## 示例

**缺失时放入、已有时返回旧值**

<!-- doctest java/util/HashMap/HashMapJob047.java#putIfAbsent-basic -->
```java
HashMap<String, Integer> pia = new HashMap<String, Integer>();
System.out.println("缺失时放入并返回 null -> " + pia.putIfAbsent("a", 1));
// => 缺失时放入并返回 null -> null
System.out.println("已有时不覆盖并返回旧值 -> " + pia.putIfAbsent("a", 99));
// => 已有时不覆盖并返回旧值 -> 1
System.out.println("a 的值仍为 -> " + pia.get("a"));
// => a 的值仍为 -> 1
pia.put("n", null);
System.out.println("映射为 null 时替换并返回旧值 -> " + pia.putIfAbsent("n", 5));
// => 映射为 null 时替换并返回旧值 -> null
System.out.println("n 的值变为 -> " + pia.get("n"));
// => n 的值变为 -> 5
System.out.println("null 键可 putIfAbsent -> " + pia.putIfAbsent(null, 7));
// => null 键可 putIfAbsent -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#putIfAbsent}}

## 参见

- {{Jref java.util.HashMap#put}} —— 无条件放入或覆盖
- {{Jref java.util.HashMap#computeIfAbsent}} —— 缺失时用函数计算值
- {{Jref java.util.HashMap#get}} —— 按键取值
- {{Jref java.util.Map#putIfAbsent}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
