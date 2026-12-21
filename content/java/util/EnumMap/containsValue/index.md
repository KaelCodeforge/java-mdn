---
title: containsValue()
compat: java.util.EnumMap#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

`EnumMap` 的 **`containsValue`** 判断这张 map 是否把一个或多个键映射到指定值。

判断按 `equals` 比较值，遍历内部数组逐个检查，因此是线性时间。值允许为 `null`，传 `null` 时会检查是否有键显式映射到 `null`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检查是否出现的值；可以为 <code>null</code>，按 <code>equals</code> 与各映射的值比较。</dd>
</dl>

## 返回值

如果至少有一个键映射到该值则返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#containsValue-basic -->
```java
EnumMap<Day, String> cv = new EnumMap<Day, String>(Day.class);
cv.put(Day.MON, "写代码");
cv.put(Day.TUE, null);
System.out.println("包含 写代码 = " + cv.containsValue("写代码"));
// => 包含 写代码 = true
System.out.println("包含 开会 = " + cv.containsValue("开会"));
// => 包含 开会 = false
System.out.println("包含 null = " + cv.containsValue(null));
// => 包含 null = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#containsValue}}

## 参见

- {{Jref java.util.EnumMap#containsKey}} —— 检查键是否存在
- {{Jref java.util.EnumMap#get}} —— 按键取值
- [`EnumMap`](../index.md) —— 这个类型的全部成员
