---
title: handleGetObject()
compat: java.util.ListResourceBundle#handleGetObject
---

# handleGetObject()

```java
public final Object handleGetObject(String key)
```

## 描述

`handleGetObject` 是 `ListResourceBundle` 对 `ResourceBundle.handleGetObject` 的最终实现：按给定的键在本包的键值对里查找并返回值，找不到返回 `null`。

本方法只查本包自己的内容，不会沿父链查找，父包的自动查找由 `ResourceBundle.getObject` 等上层方法完成。

首次调用会先通过 `getContents()` 建立查找表；如果 `getContents()` 返回的数对里键或值为 `null`，会抛 `NullPointerException`。

因为这个方法是 `final` 的，子类不能重写它，只能通过 `getContents()` 提供数据。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找的键。键为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回该键关联的值，类型是 `Object`（不限于字符串）；键不存在时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| 首次加载时 `getContents()` 中有 `null` 键或 `null` 值 | `NullPointerException` |

## 示例

<!-- doctest java/util/ListResourceBundle/ListResourceBundleBasics.java#handleGetObject-basic -->
```java
Messages raw = new Messages();
System.out.println("存在的键 greeting -> " + raw.handleGetObject("greeting"));
// => 存在的键 greeting -> Hello
System.out.println("非字符串值 answer -> " + raw.handleGetObject("answer"));
// => 非字符串值 answer -> 42
System.out.println("不存在的键 -> " + raw.handleGetObject("missing"));
// => 不存在的键 -> null
try {
    raw.handleGetObject(null);
} catch (NullPointerException ex) {
    System.out.println("键为 null -> " + ex.getClass().getSimpleName());
// => 键为 null -> NullPointerException
}
try {
    new NullValueBundle().getString("bad");
} catch (NullPointerException ex) {
    System.out.println("contents 里有 null 值 -> " + ex.getClass().getSimpleName());
// => contents 里有 null 值 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListResourceBundle#handleGetObject}}

## 参见

- {{Jref java.util.ListResourceBundle#getContents}} —— 键值对的数据来源
- {{Jref java.util.ListResourceBundle#getKeys}} —— 枚举全部键
- [`ListResourceBundle`](../index.md) —— 这个类型的全部成员
