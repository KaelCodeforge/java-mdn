---
title: getBoolean()
compat: java.lang.Boolean#getBoolean
---

# getBoolean()

```java
public static boolean getBoolean(String name)
```

## 描述

`getBoolean(String)` 读取名为 `name` 的**系统属性**，当且仅当该属性存在且值（不区分大小写）等于 `"true"` 时返回 `true`。系统属性通过 `System.getProperty` 访问。注意它读的是系统属性，而不是把任意字符串解析成布尔值；字符串解析请用 `parseBoolean`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>系统属性名，例如通过 <code>-D</code> 参数或 <code>System.setProperty</code> 设置的名称。</dd>
</dl>

## 返回值

返回 `boolean`：属性存在且值忽略大小写等于 `"true"` 时返回 `true`；其余情况都返回 `false`，包括属性不存在、属性值是 `"yes"`、`name` 为 `null` 或空串。属性值的比较不区分大小写，`"TRUE"`、`"True"` 也算 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 与 `System.getProperty(String)` 相同的原因（安全管理器拒绝访问该属性） | `SecurityException` |

## 示例

**设置为 "true" 的属性**

<!-- doctest java/lang/Boolean/BooleanJob060.java#getBoolean-set -->
```java
System.setProperty("job060.verbose", "true");
System.setProperty("job060.upper", "TRUE");
System.setProperty("job060.other", "yes");
System.out.println("属性为 \"true\": " + Boolean.getBoolean("job060.verbose"));
// => 属性为 "true": true
System.out.println("属性为 \"TRUE\": " + Boolean.getBoolean("job060.upper"));
// => 属性为 "TRUE": true
System.out.println("属性为 \"yes\":  " + Boolean.getBoolean("job060.other"));
// => 属性为 "yes":  false
```
<!-- /doctest -->

**属性不存在或名称为空**

<!-- doctest java/lang/Boolean/BooleanJob060.java#getBoolean-unset -->
```java
System.out.println("不存在的属性: " + Boolean.getBoolean("job060.missing"));
// => 不存在的属性: false
System.out.println("name 为 null: " + Boolean.getBoolean(null));
// => name 为 null: false
System.out.println("name 为空串:  " + Boolean.getBoolean(""));
// => name 为空串:  false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#getBoolean}}

## 参见

- {{Jref java.lang.Boolean#parseBoolean}}: 把任意字符串按 `"true"` 规则解析成 `boolean`
- {{Jref java.lang.System#getProperty}}: 本方法内部读取系统属性所用的方法
- [`Boolean`](../index.md): 这个类型的全部成员
