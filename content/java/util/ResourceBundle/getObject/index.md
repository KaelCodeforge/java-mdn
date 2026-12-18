---
title: getObject()
compat: java.util.ResourceBundle#getObject
---

# getObject()

```java
public final Object getObject(String key)
```

## 描述

`ResourceBundle` 的 **`getObject`** 方法按键从本资源包或它的祖先资源包中取出对象。它先调用本包的 {{Jref java.util.ResourceBundle#handleGetObject}}，拿不到且存在父包时再递归调用父包的 `getObject`，仍然拿不到就抛出 `MissingResourceException`。

`getObject` 查找时遵循子包优先：只要本包的 `handleGetObject` 返回非 `null`，就不会再去父包找。`MissingResourceException` 携带出错的类名（`getClassName()`）和键（`getKey()`），方便定位是哪个包的哪个键缺失。如果只需要字符串或字符串数组，可以直接用 {{Jref java.util.ResourceBundle#getString}}、{{Jref java.util.ResourceBundle#getStringArray}}。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要获取的对象的键。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `Object`：与键关联的对象。值的实际类型由资源包内容决定，可能是 `String`、`String[]`、整数或任意对象，调用方需要自行强制转换；例如 `int[] myIntegers = (int[]) bundle.getObject("intList");`。能找到时返回值本身（引用），不会复制。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| 本包和所有父包都找不到该键（`handleGetObject` 返回 `null`） | `MissingResourceException` |

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#getObject-basic -->
```java
ResourceBundle frObj = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("自有键 greeting -> " + frObj.getObject("greeting"));
// => 自有键 greeting -> Bonjour
System.out.println("父包键 colors -> " + Arrays.toString((String[]) frObj.getObject("colors")));
// => 父包键 colors -> [red, green, blue]
Object count = frObj.getObject("count");
System.out.println("父包键 count -> " + count + "，类型 " + count.getClass().getSimpleName());
// => 父包键 count -> 3，类型 Integer
try {
    frObj.getObject("missing");
} catch (MissingResourceException ex) {
    System.out.println("缺键 -> " + ex.getClass().getSimpleName() + "，key=" + ex.getKey() + "，bundle=" + ex.getClassName());
// => 缺键 -> MissingResourceException，key=missing，bundle=ResourceBundleBasics$Messages
}
try {
    frObj.getObject(null);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
// => key 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例中 `greeting` 来自法语子包（覆盖了英文原文），`colors` 和 `count` 来自父包 `Messages`，所以拿到了字符串数组和 `Integer`。

## 版本兼容性

{{Compat java.util.ResourceBundle#getObject}}

## 参见

- {{Jref java.util.ResourceBundle#handleGetObject}} —— 子类实现的具体查找
- {{Jref java.util.ResourceBundle#getString}} —— 取出并强转为 `String`
- {{Jref java.util.ResourceBundle#getStringArray}} —— 取出并强转为 `String[]`
- {{Jref java.util.ResourceBundle#containsKey}} —— 先判断键是否存在，避免异常
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
