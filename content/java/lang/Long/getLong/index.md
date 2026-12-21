---
title: getLong()
compat: java.lang.Long#getLong
---

# getLong()

```java
public static Long getLong(String propertyName)
public static Long getLong(String propertyName, Long value)
public static Long getLong(String propertyName, long value)
```

## 描述

读取**系统属性**的 `long` 值并包装成 `Long`。第一个参数是系统属性名，通过 `System.getProperty(String)` 取得字符串，再按 `decode` 的语法解释成 `long`。三个重载的区别在于属性缺失或格式不正确时怎么办：返回 `null`、返回 `Long` 默认值，或返回 `long` 默认值。

属性值的解析规则与 `decode` 相同，官方 javadoc 的完整说明如下：

- 如果属性值以两个 ASCII 字符 `0x` 或 ASCII 字符 `#` 开头，且后面没有紧跟负号，则其余部分按十六进制整数解析，规则与以基数 16 调用的 `valueOf(String, int)` 完全一致。
- 如果属性值以 ASCII 字符 `0` 开头且后面还跟着另一个字符，则按八进制整数解析，规则与以基数 8 调用的 `valueOf(String, int)` 完全一致。
- 否则属性值按十进制整数解析，规则与以基数 10 调用的 `valueOf(String, int)` 完全一致。

需要注意，无论哪种情况，属性值末尾都不允许出现 `L`（`'\u004C'`）或 `l`（`'\u006C'`）作为类型指示符，而这种写法在 Java 编程语言源码里是允许的。

对于 `getLong(String, long)` 重载，官方给出的等价写法是 `getLong(propertyName, new Long(value))`；实际实现可以采用类似下面的方式，在不需要默认值时避免分配多余的 `Long` 对象：

```java
Long result = getLong(propertyName, null);
return (result == null) ? new Long(value) : result;
```

## 参数

<dl class="api-list">
<dt><code>propertyName</code></dt>
<dd>系统属性名。属性值为空字符串或 <code>propertyName</code> 为 <code>null</code> 时按「没有这个属性」处理。</dd>
<dt><code>value</code></dt>
<dd>默认值，只在带两个参数的重载中存在。<code>Long</code> 版本可以传 <code>null</code>；<code>long</code> 版本会自动装箱为 <code>Long</code>。</dd>
</dl>

## 返回值

三个重载都返回 `Long`：

- `getLong(String)`：属性存在且能按 `decode` 解析时返回解析出的值，否则返回 `null`（等价于 `getLong(propertyName, null)`）。
- `getLong(String, Long)`：属性不存在、格式不对、名字为空或 `null` 时返回 `value`；否则返回解析出的值。
- `getLong(String, long)`：属性缺失或无效时返回 `Long.valueOf(value)`，否则返回解析出的值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 与 `System.getProperty(String)` 相同的原因（例如安全管理器拒绝访问该属性） | `SecurityException` |

## 示例

**单参数重载：缺失或非法返回 null**

<!-- doctest java/lang/Long/LongJob24.java#getLong-basic -->
```java
System.setProperty("job24.long.hex", "0x20");
System.setProperty("job24.long.dec", "123");
System.setProperty("job24.long.bad", "abc");
System.out.println("getLong(\"job24.long.hex\") = " + Long.getLong("job24.long.hex"));
// => getLong("job24.long.hex") = 32
System.out.println("getLong(\"job24.long.dec\") = " + Long.getLong("job24.long.dec"));
// => getLong("job24.long.dec") = 123
System.out.println("属性不存在: " + Long.getLong("job24.long.missing"));
// => 属性不存在: null
System.out.println("格式不对: " + Long.getLong("job24.long.bad"));
// => 格式不对: null
System.out.println("名字为 null: " + Long.getLong(null));
// => 名字为 null: null
System.clearProperty("job24.long.hex");
System.clearProperty("job24.long.dec");
System.clearProperty("job24.long.bad");
```
<!-- /doctest -->

**带默认值的两个重载**

<!-- doctest java/lang/Long/LongJob24.java#getLong-defaults -->
```java
System.setProperty("job24.long.oct", "017");
System.setProperty("job24.long.bad", "abc");
System.out.println("八进制属性 decode 为: " + Long.getLong("job24.long.oct"));
// => 八进制属性 decode 为: 15
System.out.println("不存在时用 long 默认值: " + Long.getLong("job24.long.missing", 7L));
// => 不存在时用 long 默认值: 7
System.out.println("格式不对时用 long 默认值: " + Long.getLong("job24.long.bad", 9L));
// => 格式不对时用 long 默认值: 9
System.out.println("不存在时用 Long 默认值: " + Long.getLong("job24.long.missing", Long.valueOf(99L)));
// => 不存在时用 Long 默认值: 99
System.out.println("空名字用 long 默认值: " + Long.getLong("", 5L));
// => 空名字用 long 默认值: 5
System.clearProperty("job24.long.oct");
System.clearProperty("job24.long.bad");
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#getLong-String, java.lang.Long#getLong-String-Long, java.lang.Long#getLong-String-long}}

## 参见

- {{Jref java.lang.Long#decode}}：属性值的解析语法
- {{Jref java.lang.Long#parseLong-String}}：自己解析文本
- [`Long`](../index.md)：这个类型的全部成员
