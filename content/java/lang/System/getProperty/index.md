---
title: getProperty()
compat: java.lang.System#getProperty
---

# getProperty()

```java
public static String getProperty(String key)
public static String getProperty(String key, String defaultValue)
```

## 描述

`System` 的 **`getProperty`** 获取指定键的系统属性值，有两个重载：单参数版本在属性不存在时返回 `null`，双参数版本在属性不存在时返回给定的默认值。两个重载都会先检查 `key` 是否合法；如果存在安全管理器，还会以 `key` 为参数调用它的 `checkPropertyAccess` 方法，可能抛出 `SecurityException`。如果当前还没有系统属性集合，会先按 `getProperties` 的方式创建并初始化。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>系统属性名，不能为 <code>null</code>，也不能是空字符串。</dd>
<dt><code>defaultValue</code></dt>
<dd>属性不存在时返回的默认值，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `String`：

- `getProperty(String key)`：返回该键对应属性的字符串值；没有这个键时返回 `null`。
- `getProperty(String key, String defaultValue)`：返回该键对应属性的字符串值；没有这个键时返回 `defaultValue`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |
| `key` 为空字符串 | `IllegalArgumentException` |
| 存在安全管理器，且它的 `checkPropertyAccess` 方法不允许访问该属性 | `SecurityException` |

## 示例

**读取已有属性、缺失属性与默认值**

<!-- doctest java/lang/System/SystemJob038Examples.java#getProperty-basic -->
```java
System.setProperty("java-mdn.job038.greet", "hello");
System.out.println("读取已有属性 -> " + System.getProperty("java-mdn.job038.greet"));
// => 读取已有属性 -> hello
System.out.println("读取不存在的属性（无默认值）-> " + System.getProperty("java-mdn.job038.missing"));
// => 读取不存在的属性（无默认值）-> null
System.out.println("读取不存在的属性（带默认值）-> " + System.getProperty("java-mdn.job038.missing", "fallback"));
// => 读取不存在的属性（带默认值）-> fallback
System.out.println("读取已有属性时不使用默认值 -> " + System.getProperty("java-mdn.job038.greet", "fallback"));
// => 读取已有属性时不使用默认值 -> hello
System.clearProperty("java-mdn.job038.greet");
```
<!-- /doctest -->

**非法键**

<!-- doctest java/lang/System/SystemJob038Examples.java#getProperty-errors -->
```java
try {
    System.getProperty(null);
} catch (NullPointerException e) {
    System.out.println("key 为 null -> " + e.getClass().getSimpleName());
// => key 为 null -> NullPointerException
}
try {
    System.getProperty("");
} catch (IllegalArgumentException e) {
    System.out.println("key 为空字符串 -> " + e.getClass().getSimpleName());
// => key 为空字符串 -> IllegalArgumentException
}
try {
    System.getProperty(null, "fallback");
} catch (NullPointerException e) {
    System.out.println("带默认值的重载 key 为 null -> " + e.getClass().getSimpleName());
// => 带默认值的重载 key 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#getProperty-String, java.lang.System#getProperty-String-String}}

## 参见

- {{Jref java.lang.System#setProperty}}：设置系统属性
- {{Jref java.lang.System#clearProperty}}：移除系统属性
- {{Jref java.lang.System#getProperties}}：获取完整的系统属性表
- [`System`](../index.md)：这个类型的全部成员
