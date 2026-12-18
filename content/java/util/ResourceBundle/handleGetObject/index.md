---
title: handleGetObject()
compat: java.util.ResourceBundle#handleGetObject
---

# handleGetObject()

`ResourceBundle` 的 **`handleGetObject`** 抽象方法从**本资源包**中按键取出对象，找不到时返回 `null`。它是子类必须实现的两个方法之一（另一个是 {{Jref java.util.ResourceBundle#getKeys}}），由公开的 {{Jref java.util.ResourceBundle#getObject}} 在内部调用。

```java
protected abstract Object handleGetObject(String string)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要查找的键。按规范，为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `Object`：与键关联的对象；如果**本包**不包含该键，返回 `null`。返回 `null` 表示「这里没有」，框架会继续到父包里查找，而不是直接报错。是否返回原对象取决于子类存放值的方式：从内部映射或内容表里取出的就是存放的那个引用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |

## 说明

- 这是 `protected` 方法，只有子类以及同包代码能直接调用；外部调用方走 `getObject` / `getString` / `getStringArray`。
- **不要**在 `handleGetObject` 里自己去查父包：`getObject` 已经实现了「先本包，再父包」的查找链。
- 因为 `getObject` 会把 `null` 当作「找不到」并最终抛出 `MissingResourceException`，资源包里不要靠存 `null` 来表示一个存在的值。
- 现成的 `ListResourceBundle` 已经把它实现为 `final` 方法，从 `getContents()` 返回的内容表里按键取值；`PropertyResourceBundle` 也有自己的实现。只有直接继承 `ResourceBundle` 时才需要自己写。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#handleGetObject-basic -->
```java
MapBundle raw = new MapBundle("a", "1", "n", Integer.valueOf(2), "empty", null);
System.out.println("存在的键 a -> " + raw.handleGetObjectRaw("a"));
// => 存在的键 a -> 1
System.out.println("不存在的键 -> " + raw.handleGetObjectRaw("missing"));
// => 不存在的键 -> null
System.out.println("值为 null 的键仍返回 null -> " + raw.handleGetObjectRaw("empty"));
// => 值为 null 的键仍返回 null -> null
try {
    raw.handleGetObjectRaw(null);
} catch (NullPointerException e) {
    System.out.println("key 为 null -> " + e.getClass().getSimpleName());
// => key 为 null -> NullPointerException
}
try {
    raw.getObject("missing");
} catch (MissingResourceException e) {
    System.out.println("getObject 把 null 变成异常 -> " + e.getClass().getSimpleName() + "，key=" + e.getKey());
// => getObject 把 null 变成异常 -> MissingResourceException，key=missing
}
```
<!-- /doctest -->

示例里的 `MapBundle` 让 `handleGetObject` 直接返回 `null` 表示找不到，同时按规范对 `null` 键抛出 `NullPointerException`；可以看到 `getObject("missing")` 把这个 `null` 转换成了 `MissingResourceException`。

## 版本兼容性

{{Compat java.util.ResourceBundle#handleGetObject}}

## 参见

- {{Jref java.util.ResourceBundle#getObject}} —— 公开查找入口，负责查父包和抛异常
- {{Jref java.util.ResourceBundle#getKeys}} —— 另一个必须实现的方法
- {{Jref java.util.ResourceBundle#handleKeySet}} —— 默认实现会调用 `handleGetObject` 过滤键
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
