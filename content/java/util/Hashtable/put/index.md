---
title: put()
compat: java.util.Hashtable#put
---

# put()

```java
public V put(K key, V value)
```

## 描述

`Hashtable` 的 **`put(K key, V value)`** 方法把指定的键映射到指定的值。键和值都不能为 `null`。之后可以用等于原键的键调用 {{Jref java.util.Hashtable#get}} 取回这个值。

如果键已经存在，旧值会被新值替换，原映射保留。方法整体是同步的。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>哈希表的键，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>要关联的值，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回此哈希表中该键之前的旧值；如果之前没有映射，返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 或 `value` 为 `null` | `NullPointerException` |

## 示例

**新增与覆盖时的返回值**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#put-basic -->
```java
Hashtable<String, Integer> table29 = new Hashtable<String, Integer>();
Integer prev1 = table29.put("a", 1);
System.out.println("首次 put 返回值 -> " + prev1);
// => 首次 put 返回值 -> null
Integer prev2 = table29.put("a", 2);
System.out.println("覆盖时返回旧值 -> " + prev2);
// => 覆盖时返回旧值 -> 1
System.out.println("表里新值 -> " + table29.get("a"));
// => 表里新值 -> 2
```
<!-- /doctest -->

**键或值为 null**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#put-null -->
```java
Hashtable<String, Integer> table30 = new Hashtable<String, Integer>();
try {
    table30.put("a", null);
} catch (NullPointerException ex) {
    System.out.println("value 为 null -> " + ex.getClass().getName());
// => value 为 null -> java.lang.NullPointerException
}
try {
    table30.put(null, 1);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getName());
// => key 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#put}}

## 参见

- {{Jref java.util.Hashtable#get}} —— 取回对应的值
- {{Jref java.util.Hashtable#putAll}} —— 批量写入
- {{Jref java.util.Hashtable#containsKey}} —— 判断键是否存在
- {{Jref java.util.Hashtable#putIfAbsent}} —— 键不存在时才写入
- [`Hashtable`](../index.md) —— 这个类型的全部成员
