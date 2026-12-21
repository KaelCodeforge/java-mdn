---
title: computeIfAbsent()
compat: java.util.Hashtable#computeIfAbsent
---

# computeIfAbsent()

```java
public V computeIfAbsent(K key, java.util.function.Function<? super K, ? extends V> mappingFunction)
```

## 描述

`Hashtable` 的 **`computeIfAbsent(K key, Function mappingFunction)`** 方法在指定键尚未关联值（或映射到 `null`）时，用给定的映射函数计算它的值并写入表中；如果键已经有值，则直接返回现有值，不调用函数。

- 键已存在：不调用 `mappingFunction`，直接返回当前值。
- 键不存在且函数返回非 `null`：把结果写入表中并返回。
- 键不存在且函数返回 `null`：不记录任何映射，返回 `null`。
- 如果函数抛出非受检异常，异常会原样重新抛出，不记录映射。

最常见的用法是构造一个对象作为初始映射值，例如 `map.computeIfAbsent(key, k -> new Value(f(k)))`；或者实现一个键对应多个值的映射：`map.computeIfAbsent(key, k -> new HashSet<V>()).add(v)`。方法整体是同步的。

### 实现说明

`Map` 接口给出的默认实现等价于对此 `map` 执行以下步骤，然后返回当前值（现在不存在则返回 `null`）：

```java
if (map.get(key) == null) {
    V newValue = mappingFunction.apply(key);
    if (newValue != null)
        map.put(key, newValue);
}
```

默认实现不保证此方法的同步或原子性。任何提供原子性保证的实现都必须重写本方法并说明其并发性质。特别是 `java.util.concurrent.ConcurrentMap` 的子接口实现必须说明：是否仅在值不存在时才原子地应用函数一次。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要关联值的键，不能为 <code>null</code>。</dd>
<dt><code>mappingFunction</code></dt>
<dd>在键不存在时用来计算值的函数，接收该键，返回要写入的新值；返回 <code>null</code> 表示不建立映射。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的当前值（已有的或刚计算出的）；如果计算出的值为 `null`，则不建立映射并返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null`（此 map 不支持 null 键） | `NullPointerException` |
| `mappingFunction` 为 `null` | `NullPointerException` |
| 此 map 不支持 `put` 操作 | `UnsupportedOperationException`（可选） |
| 指定的键或值的类不允许存入此 map | `ClassCastException`（可选） |

## 示例

**键已存在时不调用函数**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfAbsent-present -->
```java
final int[] calls = {0};
Hashtable<String, Integer> table3 = new Hashtable<String, Integer>();
table3.put("a", 7);
Integer existing = table3.computeIfAbsent("a", k -> {
    calls[0]++;
    return 99;
});
System.out.println("键已存在时返回 -> " + existing);
// => 键已存在时返回 -> 7
System.out.println("函数被调用次数 -> " + calls[0]);
// => 函数被调用次数 -> 0
System.out.println("表里仍是原值 -> " + table3.get("a"));
// => 表里仍是原值 -> 7
```
<!-- /doctest -->

**键不存在时计算并写入**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfAbsent-missing -->
```java
Hashtable<String, Integer> table4 = new Hashtable<String, Integer>();
Integer computed = table4.computeIfAbsent("x", k -> k.length() * 10);
System.out.println("键不存在时计算并返回 -> " + computed);
// => 键不存在时计算并返回 -> 10
System.out.println("新值已写入 -> " + table4.get("x"));
// => 新值已写入 -> 10
Integer second = table4.computeIfAbsent("x", k -> 999);
System.out.println("再次调用直接返回旧值 -> " + second);
// => 再次调用直接返回旧值 -> 10
```
<!-- /doctest -->

**函数返回 null 与多值映射**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfAbsent-null-result -->
```java
Hashtable<String, StringBuilder> table5 = new Hashtable<String, StringBuilder>();
StringBuilder result = table5.computeIfAbsent("k", k -> null);
System.out.println("函数返回 null 时返回 -> " + result);
// => 函数返回 null 时返回 -> null
System.out.println("没有记录映射 -> " + (table5.containsKey("k") == false));
// => 没有记录映射 -> true
table5.computeIfAbsent("k", k -> new StringBuilder());
System.out.println("多值场景：同一列表累加 -> "
        + table5.computeIfAbsent("k", k -> new StringBuilder()).append("v1").append(",").append("v2"));
// => 多值场景：同一列表累加 -> v1,v2
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfAbsent-errors -->
```java
Hashtable<String, String> table6 = new Hashtable<String, String>();
try {
    table6.computeIfAbsent("a", null);
} catch (NullPointerException ex) {
    System.out.println("mappingFunction 为 null -> " + ex.getClass().getName());
// => mappingFunction 为 null -> java.lang.NullPointerException
}
try {
    table6.computeIfAbsent(null, k -> "v");
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getName());
// => key 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#computeIfAbsent}}

## 参见

- {{Jref java.util.Hashtable#compute}} —— 键存在与否都调用函数
- {{Jref java.util.Hashtable#computeIfPresent}} —— 仅在键存在时计算
- {{Jref java.util.Hashtable#get}} —— 只读取不写入
- {{Jref java.util.Hashtable#put}} —— 无条件写入
- [`Hashtable`](../index.md) —— 这个类型的全部成员
