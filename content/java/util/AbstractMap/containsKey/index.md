---
title: containsKey()
compat: java.util.AbstractMap#containsKey
---

# containsKey()

```java
public boolean containsKey(Object key)
```

## 描述

判断 map 中**是否存在指定键的映射**。更正式地说，当且仅当此 map 包含一个键 `k` 的映射，使得 `(key==null ? k==null : key.equals(k))` 成立时返回 `true`（这样的映射至多只有一个）。

`AbstractMap` 的默认实现线性遍历 `entrySet()`，逐个用 `equals` 比较键；如果 map 自己能用哈希或有序结构定位键，应当重写它，因为默认实现的时间复杂度是 O(n)。

默认实现专门处理了 `key == null` 的情况：逐条检查 `getKey() == null`，不会因为调用 `key.equals(...)` 而抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要检查是否存在的键，可以传 <code>null</code>（能否接受 <code>null</code> 键由具体实现决定）。</dd>
</dl>

## 返回值

返回 `boolean`：

- 存在以该键为键的映射时返回 `true`；
- 不存在时返回 `false`；
- 键对应的值为 `null` 时仍返回 `true`，因为判断的是“有没有映射”，而不是“值是不是非空”。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 的类型不被此 map 允许（例如有序 map 收到不可比较的键） | `ClassCastException`（可选） |
| `key` 为 `null` 且此 map 不允许 `null` 键 | `NullPointerException`（可选） |

`AbstractMap` 的默认实现本身不抛这两个异常（它逐条比较并容忍 `null`），异常是 `Map.containsKey` 允许具体实现抛出的。

## 示例

包括普通键、不存在的键以及 `null` 键：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#containsKey -->
```java
ModifiableMap<String, Integer> ck = new ModifiableMap<String, Integer>();
ck.put("a", 1);
ck.put(null, 9);
System.out.println("containsKey(\"a\"): " + ck.containsKey("a"));
// => containsKey("a"): true
System.out.println("containsKey(\"z\"): " + ck.containsKey("z"));
// => containsKey("z"): false
System.out.println("containsKey(null): " + ck.containsKey(null));
// => containsKey(null): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#containsKey}}

## 参见

- {{Jref java.util.AbstractMap#containsValue}} —— 判断值是否存在
- {{Jref java.util.AbstractMap#get}} —— 按键取值
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
