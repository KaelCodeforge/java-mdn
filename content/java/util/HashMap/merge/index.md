---
title: merge()
compat: java.util.HashMap#merge
---

# merge()

```java
public V merge(K key, V value, java.util.function.BiFunction<? super V, ? super V, ? extends V> remappingFunction)
```

## 描述

`HashMap` 的 **`merge`** 把给定值合并到指定键：如果键还没有映射，或者映射到 `null`，就直接把它关联到给定的非 `null` 值；否则用重映射函数结合旧值和给定值算出新值，函数返回 `null` 时删除映射。

当键已有非 `null` 值时，`remappingFunction` 接收到两个参数：第一个是旧值，第二个是传入的 `value`。若函数返回非 `null`，该值替换旧值并作为结果返回；若函数返回 `null`，该键的映射被移除，方法返回 `null`。如果函数本身抛出未受检异常，异常会原样重抛，当前映射保持不变。

这个方法在把多个值累加到同一个键时很方便，例如 `map.merge(key, msg, String::concat)`。与 {{Jref java.util.HashMap#compute}} 相比，它把「缺失时直接采用给定值」这一步内置了，不需要在函数里判断旧值是否为 `null`。`HashMap` 允许 `null` 键，但 `value` 和 `remappingFunction` 都不能为 `null`。

**默认实现（`Map` 接口约定）**

官方 javadoc 的 `@implSpec` 说明：默认实现等价于对该 `map` 执行以下步骤，然后返回当前值（不存在时返回 `null`）：

```java
// HashMap.merge 继承自 Map 的默认实现步骤
V oldValue = map.get(key);
V newValue = (oldValue == null) ? value : remappingFunction.apply(oldValue, value);
if (newValue == null)
    map.remove(key);
else
    map.put(key, newValue);
```

默认实现不保证该方法的同步或原子性属性。任何提供原子性保证的实现都必须重写此方法并说明其并发属性。特别是，`ConcurrentMap` 子接口的所有实现都必须说明：函数是否仅在值不存在时才被原子地应用一次。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与结果值关联的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
<dt><code>value</code></dt>
<dd>要与已有值合并的值（非 <code>null</code>）；如果键缺失或当前映射为 <code>null</code>，则直接以它作为该键的值。</dd>
<dt><code>remappingFunction</code></dt>
<dd>当键已有非 <code>null</code> 值时用于重新计算值的函数，接收旧值和给定值两个参数；返回 <code>null</code> 表示删除映射。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的新值：键缺失或映射为 `null` 时返回 `value`；已有值时返回重映射函数的结果。如果重映射函数返回 `null`，映射被移除，方法返回 `null`。如果最终没有值与键关联，同样返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value` 为 `null` | `NullPointerException` |
| `remappingFunction` 为 `null` | `NullPointerException` |
| 指定的键为 `null` 且该 map 不允许 `null` 键（`HashMap` 允许 `null` 键） | `NullPointerException` |
| 该 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 指定的键或值的类不允许其存入该 map（可选） | `ClassCastException` |
| 重映射函数抛出未受检异常 | 原样重抛该异常，当前映射保持不变 |

## 示例

**合并值、删除映射与异常检查**

<!-- doctest java/util/HashMap/HashMapJob047.java#merge-basic -->
```java
HashMap<String, String> mg = new HashMap<String, String>();
System.out.println("缺失时直接放入 value -> " + mg.merge("a", "1", String::concat));
// => 缺失时直接放入 value -> 1
System.out.println("已有值时合并 -> " + mg.merge("a", "2", String::concat));
// => 已有值时合并 -> 12
System.out.println("remappingFunction 收到 (旧值, 新值) -> " + mg.merge("a", "3", (oldV, newV) -> oldV + "+" + newV));
// => remappingFunction 收到 (旧值, 新值) -> 12+3
System.out.println("函数返回 null 移除映射 -> " + mg.merge("a", "x", (oldV, newV) -> null) + "，containsKey(a) -> " + mg.containsKey("a"));
// => 函数返回 null 移除映射 -> null，containsKey(a) -> false
mg.put("n", null);
final boolean[] merged = {false};
String nullResult = mg.merge("n", "fresh", (oldV, newV) -> {
    merged[0] = true;
    return oldV + newV;
});
System.out.println("映射为 null 时直接使用 value -> " + nullResult + "，函数调用=" + merged[0]);
// => 映射为 null 时直接使用 value -> fresh，函数调用=false
System.out.println("null 键也能 merge -> " + mg.merge(null, "nk", String::concat));
// => null 键也能 merge -> nk
```
<!-- /doctest -->

<!-- doctest java/util/HashMap/HashMapJob047.java#merge-errors -->
```java
HashMap<String, String> mgErr = new HashMap<String, String>();
try {
    mgErr.merge("a", null, String::concat);
} catch (NullPointerException ex) {
    System.out.println("value 为 null -> " + ex.getClass().getSimpleName());
// => value 为 null -> NullPointerException
}
try {
    mgErr.merge("a", "v", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => remappingFunction 为 null -> NullPointerException
}
System.out.println("失败后 map 仍为空 -> " + mgErr.isEmpty());
// => 失败后 map 仍为空 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#merge}}

## 参见

- {{Jref java.util.HashMap#compute}} —— 无论是否存在都根据旧值计算
- {{Jref java.util.HashMap#computeIfAbsent}} —— 缺失时计算初始值
- {{Jref java.util.HashMap#putIfAbsent}} —— 缺失时直接放入给定值
- {{Jref java.util.Map#merge}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
