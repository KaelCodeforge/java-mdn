---
title: getString()
compat: java.util.ResourceBundle#getString
---

# getString()

```java
public final String getString(String key)
```

## 描述

`ResourceBundle` 的 **`getString`** 方法按键从本资源包或其父包中取出一个字符串，等价于 `(String) getObject(key)`。它是读取字符串资源最常用的入口：先查本包，找不到时沿父链查找。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要获取的字符串对应的键。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `String`：与键关联的字符串。如果对应的值本身就是那个字符串对象，会原样返回；如果是 `null` 或其他类型，不会在这里转换。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| 本包和所有父包都找不到该键 | `MissingResourceException` |
| 找到的值不是 `String`（例如是 `String[]` 或整数） | `ClassCastException` |

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#getString-basic -->
```java
ResourceBundle frStr = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("greeting -> " + frStr.getString("greeting"));
// => greeting -> Bonjour
System.out.println("ok -> " + frStr.getString("ok"));
// => ok -> D'accord
try {
    frStr.getString("colors");
} catch (ClassCastException ex) {
    System.out.println("值不是字符串 -> " + ex.getClass().getSimpleName());
// => 值不是字符串 -> ClassCastException
}
try {
    frStr.getString("missing");
} catch (MissingResourceException ex) {
    System.out.println("缺键 -> " + ex.getClass().getSimpleName() + "，key=" + ex.getKey());
// => 缺键 -> MissingResourceException，key=missing
}
try {
    frStr.getString(null);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
// => key 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例里 `colors` 对应的是父包里的 `String[]`，用 `getString` 读取会抛出 `ClassCastException`；这种情况应该改用 {{Jref java.util.ResourceBundle#getStringArray}} 或 {{Jref java.util.ResourceBundle#getObject}}。

## 版本兼容性

{{Compat java.util.ResourceBundle#getString}}

## 参见

- {{Jref java.util.ResourceBundle#getObject}} —— 通用的取值方法，`getString` 等价于对它做强制转换
- {{Jref java.util.ResourceBundle#getStringArray}} —— 取出 `String[]`
- {{Jref java.util.ResourceBundle#containsKey}} —— 判断键是否存在
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
