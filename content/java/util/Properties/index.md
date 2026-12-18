---
title: Properties
compat: java.util.Properties
---

# Properties

**`Properties`** 表示一组可持久化的属性：键和值都是字符串，可以从流中加载，也可以保存到流中；它还可以挂一张「默认值表」，本表查不到的键会继续到默认表里找。

```java
public class Properties extends java.util.Hashtable<java.lang.Object, java.lang.Object>
```

## 描述

`Properties` 类表示一组可持久化的属性。`Properties` 可以被保存到流中，也可以从流中加载。属性列表中的每个键及其对应的值都是字符串。

### 默认值表

一个属性列表可以包含另一个属性列表作为它的「默认值」（`defaults`）；如果在原属性列表中找不到某个属性键，就会去第二张属性列表中查找。默认值表本身也可以有自己的默认值表，查找会逐层进行。通过 {{Jref java.util.Properties#Properties-Properties}} 构造器可以设置默认值表。

### 继承自 `Hashtable` 的注意事项

由于 `Properties` 继承自 `Hashtable`，`put` 和 `putAll` 方法也可以用在 `Properties` 对象上。但**强烈不建议**这样做：它们允许调用方插入键或值不是 `String` 的条目，应该改用 {{Jref java.util.Properties#setProperty}} 方法。

如果对一个「被污染（compromised）」的 `Properties` 对象（包含非 `String` 的键或值）调用 `store` 或 `save` 方法，调用会失败。同样，如果对一个包含非 `String` 键的「被污染」对象调用 `propertyNames` 或 `list`，调用也会失败。

### 按行格式的加载与保存

{{Jref java.util.Properties#load-Reader}} / {{Jref java.util.Properties#store-Writer-String}} 方法用下面描述的简单面向行格式，在基于字符的流之间加载和保存属性。

{{Jref java.util.Properties#load-InputStream}} / {{Jref java.util.Properties#store-OutputStream-String}} 方法的工作方式与 `load(Reader)` / `store(Writer, String)` 这一对相同，只是输入/输出流按 ISO 8859-1 字符编码处理。该编码无法直接表示的字符可以使用 Unicode 转义写出（即 `\uXXXX` 形式；转义序列中只允许出现单个 `u` 字符）。`native2ascii` 工具可以在属性文件与其他字符编码之间转换。

### XML 格式的加载与保存

{{Jref java.util.Properties#loadFromXML}} 和 {{Jref java.util.Properties#storeToXML-OutputStream-String-String}} 方法用简单的 XML 格式加载和保存属性。默认使用 UTF-8 字符编码，如有需要也可以指定具体编码。实现必须支持 UTF-8 和 UTF-16，也可以支持其他编码。

XML 属性文档带有如下 DOCTYPE 声明：

```text
<!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">
```

注意，导出或导入属性时**不会**访问这个系统 URI（`http://java.sun.com/dtd/properties.dtd`）；它只是一个用于唯一标识该 DTD 的字符串。该 DTD 如下：

```xml
<?xml version="1.0" encoding="UTF-8"?>

<!-- DTD for properties -->

<!ELEMENT properties ( comment?, entry* ) >

<!ATTLIST properties version CDATA #FIXED "1.0">

<!ELEMENT comment (#PCDATA) >

<!ELEMENT entry (#PCDATA) >

<!ATTLIST entry key CDATA #REQUIRED>
```

### 线程安全

这个类是线程安全的：多个线程可以共享同一个 `Properties` 对象，不需要外部同步。

### 常用操作速览

| 想做的事 | 成员 |
|---|---|
| 创建属性表、指定默认值表 | [`Properties(...)`](../constructors/)、{{Jref java.util.Properties#defaults}} |
| 写入、读取单个属性 | {{Jref java.util.Properties#setProperty}}、{{Jref java.util.Properties#getProperty-String}} |
| 枚举 / 收集全部键 | {{Jref java.util.Properties#propertyNames}}、{{Jref java.util.Properties#stringPropertyNames}} |
| 从字节流 / 字符流加载 | {{Jref java.util.Properties#load-InputStream}}、{{Jref java.util.Properties#load-Reader}} |
| 按行格式保存到字节流 / 字符流 | {{Jref java.util.Properties#store-OutputStream-String}}、{{Jref java.util.Properties#store-Writer-String}} |
| 读取 / 写出 XML | {{Jref java.util.Properties#loadFromXML}}、{{Jref java.util.Properties#storeToXML-OutputStream-String-String}} |
| 调试打印 | {{Jref java.util.Properties#list-PrintStream}} |

## 示例

**属性表与默认值表的基本用法**

<!-- doctest java/util/Properties/PropertiesJob067.java#class-overview -->
```java
Properties app = new Properties();
app.setProperty("app.name", "demo");
app.setProperty("app.version", "1.0");
System.out.println("getProperty(\"app.name\") -> " + app.getProperty("app.name"));
// => getProperty("app.name") -> demo
System.out.println("getProperty(\"missing\") -> " + app.getProperty("missing"));
// => getProperty("missing") -> null
System.out.println("getProperty(\"missing\", \"fallback\") -> " + app.getProperty("missing", "fallback"));
// => getProperty("missing", "fallback") -> fallback
Properties withDefaults = new Properties(app);
System.out.println("有默认值表的子表查 app.name -> " + withDefaults.getProperty("app.name"));
// => 有默认值表的子表查 app.name -> demo
System.out.println("子表自身 size -> " + withDefaults.size() + "，默认值表 size -> " + app.size());
// => 子表自身 size -> 0，默认值表 size -> 2
```
<!-- /doctest -->

{{Members java.util.Properties}}

## 版本兼容性

{{Compat java.util.Properties}}

{{MemberCompat java.util.Properties}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [Hashtable](../Hashtable/index.md) —— `Properties` 的父类
- [Map](../Map/index.md) —— 键值对映射的顶层接口
