---
title: handleGetObject()
compat: java.util.PropertyResourceBundle#handleGetObject
---

# handleGetObject()

```java
public Object handleGetObject(String key)
```

## 描述

在**本资源包**里查找指定键对应的对象：找到就返回该对象，找不到返回 `null`。它不沿父资源包链查找，父子合并的逻辑由 `ResourceBundle` 的取值方法（如 `getString`、`getObject`）负责。

它实现了 `ResourceBundle` 的抽象方法 `handleGetObject`。属性文件里的值在加载后都以字符串形式保存，所以这里取到的对象通常是 `String`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要找的键。键区分大小写。不能为 <code>null</code>。</dd>
</dl>

## 返回值

键对应的对象；如果这个资源包里没有该键，返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/PropertyResourceBundle/PropertyResourceBundleBasics.java#handle-get-object -->
```java
PropertyResourceBundle objBundle = new PropertyResourceBundle(new StringReader("k1=v1\nk2=42\n"));
System.out.println("存在的键 k1 -> " + objBundle.handleGetObject("k1"));
// => 存在的键 k1 -> v1
System.out.println("存在的键 k2 -> " + objBundle.handleGetObject("k2"));
// => 存在的键 k2 -> 42
System.out.println("不存在的键 -> " + objBundle.handleGetObject("nope"));
// => 不存在的键 -> null
try {
    objBundle.handleGetObject(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
```
<!-- /doctest -->

存在的键返回对应的值，不存在的键返回 `null`，传入 `null` 键抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.util.PropertyResourceBundle#handleGetObject}}

## 参见

- {{Jref java.util.PropertyResourceBundle#getKeys}} —— 枚举资源包及父包的键
- {{Jref java.util.PropertyResourceBundle#handleKeySet}} —— 只返回本资源包自己的键
- [`PropertyResourceBundle`](../index.md) —— 这个类型的全部成员
- [`ResourceBundle.getString`](../../ResourceBundle/) —— 带回退到父包与类型检查的取值方式
