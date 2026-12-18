---
title: containsKey()
compat: java.util.Map#containsKey
---

# containsKey()

```java
public abstract boolean containsKey(Object key)
```

## 描述

`Map` 的 **`containsKey`** 判断这个 map 是否包含指定键的映射。形式化地说，当且仅当存在一个键 `k` 满足 `(key==null ? k==null : key.equals(k))` 的映射时返回 `true`。

它只查键，通常比 {{Jref java.util.Map#containsValue}} 快得多，后者在多数实现中需要线性扫描整个 map。注意 `get(key)` 返回 `null` 既可能是没有映射，也可能是映射到 `null`，用 `containsKey` 可以把这两种情况区分开。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要检查是否存在于这个 map 中的键。</dd>
</dl>

## 返回值

如果这个 map 包含指定键的映射则返回 `true`，否则返回 `false`。最多只会存在一个这样的映射。若键映射到 `null`，只要键本身在 map 中，仍然返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 键的类型不适合这个 map（可选） | `ClassCastException` |
| 指定的键为 `null`，且这个 map 不允许 `null` 键（可选） | `NullPointerException` |

## 示例

**存在性判断与 null 值**

<!-- doctest java/util/Map/MapJob044.java#containsKey-basic -->
```java
Map<String, String> dict = new HashMap<>();
dict.put("apple", "苹果");
dict.put("nullValue", null);
System.out.println("containsKey(\"apple\") -> " + dict.containsKey("apple"));
// => containsKey("apple") -> true
System.out.println("containsKey(\"pear\") -> " + dict.containsKey("pear"));
// => containsKey("pear") -> false
System.out.println("键映射到 null 时 containsKey 仍为 true -> " + dict.containsKey("nullValue"));
// => 键映射到 null 时 containsKey 仍为 true -> true
System.out.println("get 该键 -> " + dict.get("nullValue"));
// => get 该键 -> null
```
<!-- /doctest -->

**不允许 null 键的 map**

<!-- doctest java/util/Map/MapJob044.java#containsKey-errors -->
```java
Map<String, String> ckTree = new TreeMap<>();
ckTree.put("a", "1");
try {
    ckTree.containsKey(null);
} catch (NullPointerException ex) {
    System.out.println("自然顺序 TreeMap 查 null 键 -> " + ex.getClass().getSimpleName());
// => 自然顺序 TreeMap 查 null 键 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#containsKey}}

## 参见

- {{Jref java.util.Map#containsValue}} —— 查找值而不查键，代价通常更高
- {{Jref java.util.Map#get}} —— 取出键对应的值
- {{Jref java.util.Map#put}} —— 写入键值对
- [`Map`](../index.md) —— 这个接口的全部成员
