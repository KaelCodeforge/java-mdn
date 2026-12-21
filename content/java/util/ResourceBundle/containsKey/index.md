---
title: containsKey()
compat: java.util.ResourceBundle#containsKey
---

# containsKey()

```java
public boolean containsKey(String key)
```

## 描述

`ResourceBundle` 的 **`containsKey`** 方法判断给定的键是否存在于**本资源包或它的父包**中。它只看键是否存在，不会像 {{Jref java.util.ResourceBundle#getObject}} 那样把值取出来，也不会因为值找不到而抛 `MissingResourceException`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找的资源键。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `boolean`：如果键存在于本资源包或任意一层父包中返回 `true`，否则返回 `false`。内部会从当前包开始沿 `parent` 链逐层用 `handleKeySet()` 检查键是否存在。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#containsKey-basic -->
```java
ResourceBundle frKey = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("自有键 greeting -> " + frKey.containsKey("greeting"));
// => 自有键 greeting -> true
System.out.println("父包键 colors -> " + frKey.containsKey("colors"));
// => 父包键 colors -> true
System.out.println("不存在的键 -> " + frKey.containsKey("missing"));
// => 不存在的键 -> false
try {
    frKey.containsKey(null);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
// => key 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例里的法语资源包 `Messages_fr` 只定义了自己的 `greeting` 和 `ok`；`colors` 只在父包 `Messages` 里，`containsKey("colors")` 依然返回 `true`。

## 版本兼容性

{{Compat java.util.ResourceBundle#containsKey}}

## 参见

- {{Jref java.util.ResourceBundle#keySet}} —— 一次取出本包与父包的全部键
- {{Jref java.util.ResourceBundle#handleKeySet}} —— 只返回本包包含的键
- {{Jref java.util.ResourceBundle#getObject}} —— 按键取值，找不到会抛异常
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
