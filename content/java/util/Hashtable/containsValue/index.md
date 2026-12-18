---
title: containsValue()
compat: java.util.Hashtable#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

`Hashtable` 的 **`containsValue(Object value)`** 方法返回此哈希表是否把一个或多个键映射到指定值。它的功能与 {{Jref java.util.Hashtable#contains}} 完全相同，后者早于 `Map` 接口出现；`containsValue` 本身直接委托给 `contains`。

判断值是否相等使用值对象的 `equals` 方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要测试是否存在于表中的值，不能为 <code>null</code>。</dd>
</dl>

## 返回值

如果此表把一个或多个键映射到指定值，返回 `true`；否则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value` 为 `null` | `NullPointerException` |

## 示例

**按值查找**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#containsValue-basic -->
```java
Hashtable<String, Integer> table14 = new Hashtable<String, Integer>();
table14.put("a", 1);
table14.put("b", 1);
table14.put("c", 2);
System.out.println("containsValue(2) -> " + table14.containsValue(2));
// => containsValue(2) -> true
System.out.println("containsValue(3) -> " + table14.containsValue(3));
// => containsValue(3) -> false
try {
    table14.containsValue(null);
} catch (NullPointerException ex) {
    System.out.println("containsValue(null) -> " + ex.getClass().getName());
// => containsValue(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#containsValue}}

## 参见

- {{Jref java.util.Hashtable#contains}} —— 功能相同的遗留方法
- {{Jref java.util.Hashtable#containsKey}} —— 按键查找
- {{Jref java.util.Hashtable#entrySet}} —— 遍历全部键值对
- [`Hashtable`](../index.md) —— 这个类型的全部成员
