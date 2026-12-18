---
title: containsValue()
compat: java.util.LinkedHashMap#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

`LinkedHashMap` 的 **`containsValue`** 判断这个 map 是否将一个或多个键映射到指定值：存在至少一个映射的值与参数相等时返回 `true`，否则返回 `false`。

判断按值的 `equals` 比较（`value == null ? v == null : value.equals(v)`）。`LinkedHashMap` 允许 `null` 值，所以传入 `null` 时，只要存在某个键显式映射到 `null` 就返回 `true`。本方法需要按值的遍历顺序（插入顺序或访问顺序）逐个比较，是线性时间操作。它不会访问条目，也不会改变访问顺序 map 的迭代顺序。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检测其是否出现在此 map 中的值；可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：如果此 map 有一个或多个键映射到指定值则返回 `true`，否则返回 `false`。值按 `equals` 相等性判断，不要求是同一个对象。

## 示例

**按值查找（包括 null 值）**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#containsValue-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("a", 1);
    map.put("b", 2);
    map.put("c", 2);
    System.out.println("containsValue(2) -> " + map.containsValue(2));
// => containsValue(2) -> true
    System.out.println("containsValue(1) -> " + map.containsValue(1));
// => containsValue(1) -> true
    System.out.println("containsValue(9) -> " + map.containsValue(9));
// => containsValue(9) -> false
    System.out.println("containsValue(null) -> " + map.containsValue(null));
// => containsValue(null) -> false
    map.put("d", null);
    System.out.println("放入 null 值后 containsValue(null) -> " + map.containsValue(null));
// => 放入 null 值后 containsValue(null) -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#containsValue}}

## 参见

- {{Jref java.util.LinkedHashMap#get}}：按键取值
- {{Jref java.util.LinkedHashMap#values}}：全部值的视图
- {{Jref java.util.LinkedHashMap#entrySet}}：全部键值对视图
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
