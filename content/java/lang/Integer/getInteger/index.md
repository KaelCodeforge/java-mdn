---
title: getInteger()
compat: java.lang.Integer#getInteger
---

# getInteger()

```java
public static Integer getInteger(String name)
public static Integer getInteger(String name, int value)
public static Integer getInteger(String name, Integer value)
```

## 描述

读**系统属性**里的整数值，有三个重载：只有属性名、带 `int` 默认值、带 `Integer` 默认值。属性不存在、属性名为空或为 `null`、或者属性值格式不正确时，按默认值走（无默认版返回 `null`）。

第一个参数被当作系统属性名；系统属性可以通过 `System.getProperty(String)` 访问。属性的字符串值按 {{Jref java.lang.Integer#decode}} 支持的语法解释为整数值，并返回表示该值的 `Integer` 对象。具体规则是：

- 属性值以 `0x` 或 `#` 开头（后面不跟负号）时，其余部分按十六进制整数解析，等同于以基数 16 调用 `valueOf(String, int)`；
- 属性值以 `0` 开头且后面还有另一个字符时，按八进制整数解析，等同于以基数 8 调用 `valueOf(String, int)`；
- 否则按十进制整数解析，等同于以基数 10 调用 `valueOf(String, int)`。

因此十六进制和八进制前缀都会被识别，并不只认十进制。

各重载的细节：

- `getInteger(String propertyName)`：等价于调用 `getInteger(propertyName, null)`。
- `getInteger(String propertyName, int value)`：第二个参数是默认值。没有指定名称的属性、属性值格式不正确，或者属性名为空或 `null` 时，返回表示该默认值的 `Integer` 对象。效果等同于 `getInteger(propertyName, new Integer(value))`，但实现上可以先以 `null` 为默认值读取属性，结果为 `null` 时才创建默认值对象，从而在不需要默认值时避免多余的对象分配。
- `getInteger(String propertyName, Integer value)`：第二个参数是默认值，返回规则与带 `int` 默认值的版本相同；属性无法解析为整数时返回这个默认值（它可以为 `null`）。

## 参数

<dl class="api-list">
<dt><code>propertyName</code></dt>
<dd>系统属性名。为 <code>null</code> 或空字符串时视同没有该属性（返回 <code>null</code> 或默认值）。</dd>
<dt><code>value</code></dt>
<dd>带默认值的两个重载使用的默认值：属性不存在、格式不正确，或属性名为空 / <code>null</code> 时返回它。</dd>
</dl>

## 返回值

- `getInteger(String propertyName)`：返回属性的 `Integer` 值；属性不存在、名称为空或 `null`、或属性值格式不正确时返回 `null`。
- `getInteger(String propertyName, int value)` 与 `getInteger(String propertyName, Integer value)`：返回属性的 `Integer` 值；属性不存在、名称为空或 `null`、或属性值格式不正确时返回传入的默认值 `value`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 与 `System.getProperty(String)` 相同的原因（例如存在安全管理器且拒绝访问该属性） | `SecurityException` |

## 示例

<!-- doctest java/lang/Integer/IntegerParse.java#getinteger -->
```java
System.setProperty("java-mdn.port", "2048");
System.setProperty("java-mdn.bad", "八零端口");
System.out.println("读存在的属性：" + Integer.getInteger("java-mdn.port"));
// => 读存在的属性：2048
System.out.println("读不存在的属性：" + Integer.getInteger("java-mdn.nope"));
// => 读不存在的属性：null
System.out.println("属性不是数字：" + Integer.getInteger("java-mdn.bad"));
// => 属性不是数字：null
System.out.println("不存在时用 int 默认值：" + Integer.getInteger("java-mdn.nope", 80));
// => 不存在时用 int 默认值：80
System.out.println("不是数字时用 Integer 默认值：" + Integer.getInteger("java-mdn.bad", Integer.valueOf(81)));
// => 不是数字时用 Integer 默认值：81
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#getInteger-String, java.lang.Integer#getInteger-String-Integer, java.lang.Integer#getInteger-String-int}}
