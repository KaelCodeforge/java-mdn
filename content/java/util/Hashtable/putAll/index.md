---
title: putAll()
compat: java.util.Hashtable#putAll
---

# putAll()

```java
public void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

`Hashtable` 的 **`putAll(Map map)`** 方法把指定映射中的全部映射复制到此哈希表中。如果此哈希表原来已经有这些键的映射，原映射会被指定映射中的值替换。

效果相当于对指定映射中的每个键值对调用一次 `put(k, v)`。由于 `Hashtable` 不接受 `null`，若指定映射包含 `null` 键或 `null` 值，复制时会抛 `NullPointerException`。方法整体是同步的。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制进此哈希表的映射，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `map` 为 `null` | `NullPointerException` |
| `map` 中含有 `null` 键或 `null` 值 | `NullPointerException` |

## 示例

**复制并覆盖已有映射**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#putAll-basic -->
```java
Hashtable<String, Integer> target = new Hashtable<String, Integer>();
target.put("a", 1);
Map<String, Integer> more = new HashMap<String, Integer>();
more.put("a", 100);
more.put("b", 2);
target.putAll(more);
System.out.println("putAll 后排序输出 -> " + new TreeMap<String, Integer>(target));
// => putAll 后排序输出 -> {a=100, b=2}
try {
    target.putAll(null);
} catch (NullPointerException ex) {
    System.out.println("map 为 null -> " + ex.getClass().getName());
// => map 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#putAll}}

## 参见

- {{Jref java.util.Hashtable#put}} —— 写入单个映射
- {{Jref java.util.Hashtable#get}} —— 读取合并后的值
- {{Jref java.util.Hashtable#putIfAbsent}} —— 键不存在时才写入
- [`Hashtable`](../index.md) —— 这个类型的全部成员
