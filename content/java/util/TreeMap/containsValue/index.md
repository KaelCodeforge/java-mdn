---
title: containsValue()
compat: java.util.TreeMap#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

`TreeMap` 的 **`containsValue`** 判断这个映射是否把一个或多个键映射到指定值，存在则返回 `true`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检查是否存在的值。</dd>
</dl>

## 返回值

只要映射中存在至少一个满足 `(value == null ? v == null : value.equals(v))` 的映射，就返回 `true`，否则返回 `false`。也就是说比较按 `equals` 进行，`null` 也按规则能匹配到显式映射为 `null` 的值。对大多数实现，这个操作的耗时与映射大小成线性关系。

## 示例

**按相等性查找值**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#containsValue-basic -->
```java
TreeMap<String, Integer> valueMap = new TreeMap<>();
valueMap.put("a", 1);
valueMap.put("b", null);
System.out.println("包含 1 -> " + valueMap.containsValue(1));
// => 包含 1 -> true
System.out.println("包含 2 -> " + valueMap.containsValue(2));
// => 包含 2 -> false
System.out.println("包含 null -> " + valueMap.containsValue(null));
// => 包含 null -> true
TreeMap<String, String> textMap = new TreeMap<>();
textMap.put("k", new String("value"));
System.out.println("按 equals 比较值 -> " + textMap.containsValue("value"));
// => 按 equals 比较值 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#containsValue}}

## 参见

- {{Jref java.util.TreeMap#containsKey}} —— 判断键是否存在
- {{Jref java.util.TreeMap#get}} —— 按键取值
- [`TreeMap`](../index.md) —— 这个类型的全部成员
