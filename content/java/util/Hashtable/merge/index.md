---
title: merge()
compat: java.util.Hashtable#merge
---

# merge()

```java
public V merge(K key, V value, java.util.function.BiFunction<? super V, ? super V, ? extends V> remappingFunction)
```

## 描述

`Hashtable` 的 **`merge(K key, V value, BiFunction remappingFunction)`** 方法在指定键尚未关联值或关联 `null` 时，把它关联到给定的非 `null` 值；否则用给定的重映射函数计算新值来替换现有值，如果计算结果为 `null` 则删除该映射。

这个方法适合把多个值合并到同一个键上，例如把字符串拼接起来：`map.merge(key, msg, String::concat)`。

- 键不存在：直接把 `value` 写入表中并返回它，不调用函数（若 `value` 为 `null` 则不建立映射并返回 `null`）。
- 键存在：以“现有值”和 `value` 为参数调用 `remappingFunction`，返回非 `null` 则替换并返回，返回 `null` 则删除映射并返回 `null`。
- 如果函数抛出非受检异常，异常会原样重新抛出，当前映射保持不变。

方法整体是同步的。

**实现说明（`@implSpec`）**：默认实现等价于对此 map 执行以下步骤，然后返回当前值（如果不存在则返回 `null`）：

```java
// Hashtable 的默认实现等价于：
V oldValue = map.get(key);
V newValue = (oldValue == null) ? value : remappingFunction.apply(oldValue, value);
if (newValue == null)
    map.remove(key);
else
    map.put(key, newValue);
```

默认实现不保证此方法的同步或原子性属性。任何提供原子性保证的实现都必须覆写此方法并记录其并发属性。特别是，`ConcurrentMap` 子接口的所有实现都必须说明：是否仅在值不存在时才原子地应用一次函数。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与结果值关联的键，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>要合并的非 <code>null</code> 值；如果键没有现有值，就直接关联这个值。</dd>
<dt><code>remappingFunction</code></dt>
<dd>键已有值时用来重新计算值的函数，接收现有值和传入的 <code>value</code>；返回 <code>null</code> 表示删除映射。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回与指定键关联的新值；如果键没有关联任何值，返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| `value` 为 `null` | `NullPointerException` |
| `remappingFunction` 为 `null` | `NullPointerException` |
| 此 map 不支持 `put` 操作 | `UnsupportedOperationException`（可选） |
| 指定的键或值的类使它无法被存储在此 map 中 | `ClassCastException`（可选） |

## 示例

**键不存在时直接写入**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#merge-absent -->
```java
Hashtable<String, String> table25 = new Hashtable<String, String>();
String merged = table25.merge("k", "v", (oldVal, newVal) -> oldVal + newVal);
System.out.println("键不存在时返回 -> " + merged);
// => 键不存在时返回 -> v
System.out.println("直接写入 -> " + table25.get("k"));
// => 直接写入 -> v
```
<!-- /doctest -->

**键存在时合并**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#merge-present -->
```java
Hashtable<String, String> table26 = new Hashtable<String, String>();
table26.put("k", "hello");
String joined = table26.merge("k", " world", String::concat);
System.out.println("已存在时合并结果 -> " + joined);
// => 已存在时合并结果 -> hello world
System.out.println("表里新值 -> " + table26.get("k"));
// => 表里新值 -> hello world
System.out.println("多个字符合并 -> "
        + table26.merge("k", "!", (oldVal, newVal) -> oldVal + newVal + newVal));
// => 多个字符合并 -> hello world!!
```
<!-- /doctest -->

**函数返回 null 时删除**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#merge-remove -->
```java
Hashtable<String, Integer> table27 = new Hashtable<String, Integer>();
table27.put("a", 1);
Integer removedVal = table27.merge("a", 5, (oldVal, newVal) -> null);
System.out.println("函数返回 null 时返回 -> " + removedVal);
// => 函数返回 null 时返回 -> null
System.out.println("映射被移除 -> " + (table27.containsKey("a") == false));
// => 映射被移除 -> true
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#merge-errors -->
```java
Hashtable<String, String> table28 = new Hashtable<String, String>();
try {
    table28.merge("k", "v", null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getName());
// => remappingFunction 为 null -> java.lang.NullPointerException
}
try {
    table28.merge(null, "v", (a, b) -> a);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getName());
// => key 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#merge}}

## 参见

- {{Jref java.util.Hashtable#compute}} —— 基于旧值计算新值
- {{Jref java.util.Hashtable#put}} —— 无条件覆盖
- {{Jref java.util.Hashtable#get}} —— 读取现有值
- [`Hashtable`](../index.md) —— 这个类型的全部成员
