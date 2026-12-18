---
title: containsValue()
compat: java.util.Map#containsValue
---

# containsValue()

```java
public abstract boolean containsValue(Object value)
```

## 描述

`Map` 的 **`containsValue`** 判断这个 map 是否把一个或多个键映射到指定值。形式化地说，当且仅当存在至少一个映射到值 `v` 且满足 `(value==null ? v==null : value.equals(v))` 时返回 `true`。

对大多数 `Map` 实现来说，这个操作的时间复杂度与 map 的大小成线性关系：它必须逐一检查条目的值，因为没有像键那样的哈希索引可用。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检查是否存在于这个 map 中的值。</dd>
</dl>

## 返回值

如果这个 map 把一个或多个键映射到指定值则返回 `true`，否则返回 `false`。放在集合中做相等比较时用 `equals`，`null` 值会与 `null` 值匹配。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 值的类型不适合这个 map（可选） | `ClassCastException` |
| 指定的值为 `null`，且这个 map 不允许 `null` 值（可选） | `NullPointerException` |

## 示例

**按值查找**

<!-- doctest java/util/Map/MapJob044.java#containsValue-basic -->
```java
Map<String, Integer> scoreValues = new HashMap<>();
scoreValues.put("alice", 90);
scoreValues.put("bob", 80);
scoreValues.put("carol", 90);
System.out.println("containsValue(90) -> " + scoreValues.containsValue(90));
// => containsValue(90) -> true
System.out.println("containsValue(100) -> " + scoreValues.containsValue(100));
// => containsValue(100) -> false
System.out.println("空 map containsValue(90) -> " + new HashMap<String, Integer>().containsValue(90));
// => 空 map containsValue(90) -> false
System.out.println("值为 null 的映射 -> " + containsValueNull());
// => 值为 null 的映射 -> true
```
<!-- /doctest -->

**不允许 null 值的 map**

<!-- doctest java/util/Map/MapJob044.java#containsValue-errors -->
```java
Map<String, Integer> cvTable = new Hashtable<>();
cvTable.put("a", 1);
try {
    cvTable.containsValue(null);
} catch (NullPointerException ex) {
    System.out.println("不允许 null 值的 Hashtable containsValue(null) -> " + ex.getClass().getSimpleName());
// => 不允许 null 值的 Hashtable containsValue(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#containsValue}}

## 参见

- {{Jref java.util.Map#containsKey}} —— 只查键，通常快得多
- {{Jref java.util.Map#get}} —— 按键取值
- {{Jref java.util.Map#values}} —— 取得全部值的集合视图
- [`Map`](../index.md) —— 这个接口的全部成员
