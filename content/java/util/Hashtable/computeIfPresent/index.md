---
title: computeIfPresent()
compat: java.util.Hashtable#computeIfPresent
---

# computeIfPresent()

```java
public V computeIfPresent(K key, java.util.function.BiFunction<? super K, ? super V, ? extends V> remappingFunction)
```

## 描述

`Hashtable` 的 **`computeIfPresent(K key, BiFunction remappingFunction)`** 方法在指定键当前已有值（且非 `null`）时，用给定的重映射函数根据键和当前值计算新值；键不存在时直接返回 `null`，不调用函数。

- 键不存在：不调用 `remappingFunction`，返回 `null`。
- 键存在且函数返回非 `null`：用结果替换现有值并返回新值。
- 键存在且函数返回 `null`：删除该键对应的映射，返回 `null`。
- 如果函数抛出非受检异常，异常会原样重新抛出，当前映射保持不变。

方法整体是同步的。

`Map` 接口给出的默认实现等价于对当前 map 执行以下步骤，然后返回当前值（如果现在不存在则返回 `null`）：

```java
// Map.computeIfPresent 的默认实现步骤
if (map.get(key) != null) {
    V oldValue = map.get(key);
    V newValue = remappingFunction.apply(key, oldValue);
    if (newValue != null)
        map.put(key, newValue);
    else
        map.remove(key);
}
```

默认实现不保证此方法的同步或原子性属性。任何提供原子性保证的实现都必须重写此方法并说明其并发属性；特别是 `java.util.concurrent.ConcurrentMap` 的所有实现，都必须说明仅在值不存在时函数是否以原子方式只应用一次。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要计算值的键，不能为 <code>null</code>。</dd>
<dt><code>remappingFunction</code></dt>
<dd>用于计算新值的函数，接收键与当前值；返回 <code>null</code> 表示删除映射。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的新值；如果键原本不存在，或函数返回 `null` 导致映射被移除，则返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` 且此 map 不支持 `null` 键，或 `remappingFunction` 为 `null` | `NullPointerException` |
| `put` 操作不受此 map 支持（可选） | `UnsupportedOperationException` |
| 键或值的类型不允许存入此 map（可选） | `ClassCastException` |

## 示例

**键不存在时不调用函数**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfPresent-absent -->
```java
final int[] calls2 = {0};
Hashtable<String, Integer> table7 = new Hashtable<String, Integer>();
Integer none = table7.computeIfPresent("missing", (k, v) -> {
    calls2[0]++;
    return v + 1;
});
System.out.println("键不存在时返回 -> " + none);
// => 键不存在时返回 -> null
System.out.println("函数被调用次数 -> " + calls2[0]);
// => 函数被调用次数 -> 0
```
<!-- /doctest -->

**基于旧值计算新值**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfPresent-update -->
```java
Hashtable<String, Integer> table8 = new Hashtable<String, Integer>();
table8.put("a", 3);
Integer newValue = table8.computeIfPresent("a", (k, v) -> v * v);
System.out.println("计算后的新值 -> " + newValue);
// => 计算后的新值 -> 9
System.out.println("表中新值 -> " + table8.get("a"));
// => 表中新值 -> 9
```
<!-- /doctest -->

**函数返回 null 时删除映射**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfPresent-remove -->
```java
Hashtable<String, Integer> table9 = new Hashtable<String, Integer>();
table9.put("a", 3);
Integer removed2 = table9.computeIfPresent("a", (k, v) -> null);
System.out.println("函数返回 null 时返回 -> " + removed2);
// => 函数返回 null 时返回 -> null
System.out.println("映射被移除 -> " + (table9.containsKey("a") == false));
// => 映射被移除 -> true
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#computeIfPresent-errors -->
```java
Hashtable<String, String> table10 = new Hashtable<String, String>();
try {
    table10.computeIfPresent("a", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getName());
// => remappingFunction 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#computeIfPresent}}

## 参见

- {{Jref java.util.Hashtable#compute}} —— 键存在与否都调用函数
- {{Jref java.util.Hashtable#computeIfAbsent}} —— 仅在键不存在时计算
- {{Jref java.util.Hashtable#merge}} —— 把一个值与现有值合并
- {{Jref java.util.Hashtable#remove-Object}} —— 直接删除映射
- [`Hashtable`](../index.md) —— 这个类型的全部成员
