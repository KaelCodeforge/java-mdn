---
title: put()
compat: java.util.HashMap#put
---

# put()

```java
public V put(K key, V value)
```

## 描述

`HashMap` 的 **`put`** 把指定的值与指定的键关联起来存入 map；如果 map 中原本就有这个键的映射，则用新值替换旧值。

键是否「相同」按 `equals` 判断（`null` 键与 `null` 视为相等）。`HashMap` 允许 `null` 键和 `null` 值，`put(null, ...)` 或 `put(key, null)` 都是合法的。添加新键时会触发必要的扩容：当条目数超过「容量 × 负载因子」时，哈希表会重新哈希，桶的数量大约翻倍。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与指定值关联的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
<dt><code>value</code></dt>
<dd>要与指定键关联的值；可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回该键之前关联的值；如果之前没有该键的映射，返回 `null`。返回 `null` 也可能是之前该键就映射到了 `null`，此时无法仅凭返回值区分「新增」与「替换为 null 的旧值」，需要时可在 `put` 前用 {{Jref java.util.HashMap#containsKey}} 判断。

## 示例

**新增、覆盖与 null 键值**

<!-- doctest java/util/HashMap/HashMapJob047.java#put-basic -->
```java
HashMap<String, Integer> pt = new HashMap<String, Integer>();
System.out.println("首次 put 返回 null -> " + pt.put("a", 1));
// => 首次 put 返回 null -> null
System.out.println("覆盖 put 返回旧值 -> " + pt.put("a", 2));
// => 覆盖 put 返回旧值 -> 1
System.out.println("a 的当前值 -> " + pt.get("a"));
// => a 的当前值 -> 2
pt.put("nullVal", null);
System.out.println("覆盖 null 值返回旧值 -> " + pt.put("nullVal", 5));
// => 覆盖 null 值返回旧值 -> null
System.out.println("对映射为 null 的键 put 也返回 null -> " + pt.put("nullVal", null));
// => 对映射为 null 的键 put 也返回 null -> 5
System.out.println("null 键可 put -> " + pt.put(null, 9));
// => null 键可 put -> null
System.out.println("size -> " + pt.size());
// => size -> 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#put}}

## 参见

- {{Jref java.util.HashMap#get}} —— 按键取值
- {{Jref java.util.HashMap#putIfAbsent}} —— 仅在缺失或映射为 `null` 时放入
- {{Jref java.util.HashMap#putAll}} —— 批量放入另一张 map 的映射
- {{Jref java.util.HashMap#remove}} —— 删除指定键的映射
- {{Jref java.util.HashMap#replace}} —— 仅在特定条件下替换值
- [`HashMap`](../index.md) —— 这个类型的全部成员
