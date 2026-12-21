---
title: get()
compat: java.util.Hashtable#get
---

# get()

```java
public V get(Object key)
```

## 描述

`Hashtable` 的 **`get(Object key)`** 方法返回指定键映射到的值，如果此映射不包含该键的映射则返回 `null`。

更形式化地说，如果此映射包含从键 `k` 到值 `v` 的映射满足 `key.equals(k)`，则返回 `v`，否则返回 `null`。这样的映射最多只有一个。由于 `Hashtable` 不允许 `null` 值，返回 `null` 可以放心地理解为“键不存在”。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要返回其关联值的键，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回指定键映射到的值；如果此映射不包含该键的映射，返回 `null`。返回的是表中保存的值对象本身（引用），修改可变值对象的内部状态会反映到表中。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |

## 示例

**读取值与键不存在**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#get-basic -->
```java
Hashtable<String, String> table19 = new Hashtable<String, String>();
table19.put("a", "apple");
System.out.println("get(\"a\") -> " + table19.get("a"));
// => get("a") -> apple
System.out.println("get(\"missing\") -> " + table19.get("missing"));
// => get("missing") -> null
try {
    table19.get(null);
} catch (NullPointerException ex) {
    System.out.println("get(null) -> " + ex.getClass().getName());
// => get(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#get}}

## 参见

- {{Jref java.util.Hashtable#put}} —— 放入或覆盖映射
- {{Jref java.util.Hashtable#containsKey}} —— 先判断键是否存在
- {{Jref java.util.Hashtable#getOrDefault}} —— 键不存在时返回默认值
- [`Hashtable`](../index.md) —— 这个类型的全部成员
