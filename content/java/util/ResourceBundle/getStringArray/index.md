---
title: getStringArray()
compat: java.util.ResourceBundle#getStringArray
---

# getStringArray()

```java
public final String[] getStringArray(String key)
```

## 描述

`ResourceBundle` 的 **`getStringArray`** 方法按键从本资源包或其父包中取出一个 `String[]`，等价于 `(String[]) getObject(key)`。它用于存放多段文本（如列表项、按钮文案组）的资源：先查本包，找不到时沿父链查找。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要获取的字符串数组对应的键。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `String[]`：与键关联的字符串数组，是资源包里存放的那个数组对象本身（引用，不复制内容）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| 本包和所有父包都找不到该键 | `MissingResourceException` |
| 找到的值不是 `String[]`（例如是普通字符串或整数） | `ClassCastException` |

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#getStringArray-basic -->
```java
ResourceBundle frArr = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
String[] colors = frArr.getStringArray("colors");
System.out.println("父包键 colors -> " + Arrays.toString(colors) + "，长度 " + colors.length);
// => 父包键 colors -> [red, green, blue]，长度 3
try {
    frArr.getStringArray("greeting");
} catch (ClassCastException ex) {
    System.out.println("值不是字符串数组 -> " + ex.getClass().getSimpleName());
// => 值不是字符串数组 -> ClassCastException
}
try {
    frArr.getStringArray("missing");
} catch (MissingResourceException ex) {
    System.out.println("缺键 -> " + ex.getClass().getSimpleName() + "，key=" + ex.getKey());
// => 缺键 -> MissingResourceException，key=missing
}
try {
    frArr.getStringArray(null);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getSimpleName());
// => key 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例里的 `colors` 定义在父包 `Messages` 中，法语子包没有覆盖它，所以 `getStringArray("colors")` 从父包取得 `["red", "green", "blue"]`。

## 版本兼容性

{{Compat java.util.ResourceBundle#getStringArray}}

## 参见

- {{Jref java.util.ResourceBundle#getObject}} —— 通用的取值方法，`getStringArray` 等价于对它做强制转换
- {{Jref java.util.ResourceBundle#getString}} —— 取出 `String`
- {{Jref java.util.ResourceBundle#containsKey}} —— 判断键是否存在
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
