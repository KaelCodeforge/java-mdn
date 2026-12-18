---
title: clearProperty()
compat: java.lang.System#clearProperty
---

# clearProperty()

```java
public static String clearProperty(String key)
```

## 描述

`System` 的 **`clearProperty(String key)`** 移除指定键对应的系统属性。如果存在安全管理器，会先以 `PropertyPermission(key, "write")` 调用它的 `checkPermission` 方法，可能抛出 `SecurityException`；没有抛出异常时，指定的属性会被移除。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要移除的系统属性名，不能为 <code>null</code>，也不能是空字符串。</dd>
</dl>

## 返回值

返回该属性被移除之前的字符串值；如果原本就没有这个键对应的属性，返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| `key` 为空字符串 | `IllegalArgumentException` |
| 存在安全管理器，且它不允许写这个系统属性 | `SecurityException` |

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#clearProperty-basic -->
```java
System.setProperty("java-mdn.job038.clear", "old-value");
System.out.println("clearProperty 返回旧值 -> " + System.clearProperty("java-mdn.job038.clear"));
// => clearProperty 返回旧值 -> old-value
System.out.println("属性已不存在 -> " + (System.getProperty("java-mdn.job038.clear") == null));
// => 属性已不存在 -> true
System.out.println("再次清除不存在的属性 -> " + System.clearProperty("java-mdn.job038.clear"));
// => 再次清除不存在的属性 -> null
```
<!-- /doctest -->

<!-- doctest java/lang/System/SystemJob038Examples.java#clearProperty-errors -->
```java
try {
    System.clearProperty(null);
} catch (NullPointerException e) {
    System.out.println("key 为 null -> " + e.getClass().getSimpleName());
// => key 为 null -> NullPointerException
}
try {
    System.clearProperty("");
} catch (IllegalArgumentException e) {
    System.out.println("key 为空字符串 -> " + e.getClass().getSimpleName());
// => key 为空字符串 -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#clearProperty}}

## 参见

- {{Jref java.lang.System#setProperty}}：设置系统属性
- {{Jref java.lang.System#getProperty-String}}：读取系统属性
- {{Jref java.lang.System#getProperties}}：获取完整的系统属性表
- [`System`](../index.md)：这个类型的全部成员
