---
title: setProperty()
compat: java.lang.System#setProperty
---

# setProperty()

```java
public static String setProperty(String key, String value)
```

## 描述

`System` 的 **`setProperty`** 设置一个系统属性，并返回该属性原来的值。属性名和属性值都不能是 `null`，属性名也不能是空字符串。

它等价于对 `System.getProperties()` 返回的 `Properties` 调用 `setProperty`，但多了两项约束：先校验键，再在安装了安全管理器时以 `PropertyPermission(key, "write")` 检查权限。要删除属性请使用 {{Jref java.lang.System#clearProperty}}。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>系统属性的名称。不能为 <code>null</code>，也不能是空字符串。</dd>
<dt><code>value</code></dt>
<dd>系统属性的值。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回该属性在设置之前的旧值，类型为 `String`；如果之前没有这个属性，则返回 `null`。首次写入时得到 `null`，再次用同一个键写入会得到上一次的值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许 `PropertyPermission(key, "write")` | `SecurityException` |
| `key` 或 `value` 为 `null` | `NullPointerException` |
| `key` 为空字符串 | `IllegalArgumentException` |

## 示例

**写入、覆盖并读取旧值**

<!-- doctest java/lang/System/SystemJob039.java#setProperty-basic -->
```java
String key = "java-mdn.job039.demo";
System.clearProperty(key);
String firstPrevious = System.setProperty(key, "first");
System.out.println("首次写入返回旧值 -> " + firstPrevious);
// => 首次写入返回旧值 -> null
String secondPrevious = System.setProperty(key, "second");
System.out.println("再次写入返回旧值 -> " + secondPrevious);
// => 再次写入返回旧值 -> first
System.out.println("getProperty 读到 -> " + System.getProperty(key));
// => getProperty 读到 -> second
System.clearProperty(key);
System.out.println("清理后 getProperty -> " + System.getProperty(key));
// => 清理后 getProperty -> null
```
<!-- /doctest -->

第一次写入时属性还不存在，所以返回 `null`；第二次写入返回的是第一次写入的 `"first"`。清理后 `getProperty` 又返回 `null`。

**非法参数的异常**

<!-- doctest java/lang/System/SystemJob039.java#setProperty-exception -->
```java
try {
    System.setProperty("java-mdn.job039.demo", null);
} catch (NullPointerException e) {
    System.out.println("value 为 null -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => value 为 null -> NullPointerException: null
}
try {
    System.setProperty(null, "value");
} catch (NullPointerException e) {
    System.out.println("key 为 null -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => key 为 null -> NullPointerException: key can't be null
}
try {
    System.setProperty("", "value");
} catch (IllegalArgumentException e) {
    System.out.println("key 为空串 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => key 为空串 -> IllegalArgumentException: key can't be empty
}
```
<!-- /doctest -->

值为 `null` 时 `Properties.setProperty` 抛出没有消息的 `NullPointerException`；键为 `null` 或空字符串时在键校验阶段就被拒绝，消息分别是 `key can't be null` 和 `key can't be empty`。

## 版本兼容性

{{Compat java.lang.System#setProperty}}

## 参见

- {{Jref java.lang.System#clearProperty}}：删除单个系统属性
- {{Jref java.lang.System#setProperties}}：替换整张系统属性表
- {{Jref java.lang.System#getProperties}}：读取当前系统属性表
- [`System`](../index.md)：这个类型的全部成员
