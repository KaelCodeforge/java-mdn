---
title: InvalidPropertiesFormatException
compat: java.util.InvalidPropertiesFormatException
---

# InvalidPropertiesFormatException

**`InvalidPropertiesFormatException`** 表示输入不满足 `Properties` 规范所要求的 XML 文档类型、导致操作无法完成时抛出的受检异常。

```java
public class InvalidPropertiesFormatException extends java.io.IOException
```

## 描述

当输入无法完成操作，因为它不符合 `Properties` 规范对属性集合的 XML 文档类型要求时，抛出本异常（官方 `@see` 指向 `Properties`）。`Properties.loadFromXML` 要求输入是带有 `<!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">` 声明的合法属性 XML 文档；输入不是这样的文档时，`loadFromXML` 会抛出 `InvalidPropertiesFormatException`，并附带解析失败的原因。

**受检异常。** 它继承自 `java.io.IOException`，属于受检异常：调用 `Properties.loadFromXML` 时必须捕获它或在方法签名里声明抛出。相比笼统的 `IOException`，它更精确地表示「读取过程本身没有出问题，但内容不是合法的属性 XML」，便于调用方把格式错误与其他 I/O 错误区分处理。

**不打算被序列化。** 官方文档特别说明：尽管 `InvalidPropertiesFormatException` 通过 `Exception` 继承了 `Serializable` 接口，它并不打算支持序列化；类中实现了专门的序列化方法，直接抛出 `NotSerializableException`（消息为 `Not serializable.`）。

**构造对象。** 它有两个构造器：`InvalidPropertiesFormatException(String message)` 保存详细消息，`InvalidPropertiesFormatException(Throwable cause)` 记录原始原因并把 `cause.toString()` 作为详细消息，详见 [`InvalidPropertiesFormatException(...)`](constructors/index.md)。

## 示例

**缺少 DOCTYPE 时 `loadFromXML` 抛出本异常**

<!-- doctest java/util/InvalidPropertiesFormatException/InvalidPropertiesFormatExceptionDemo.java#class-overview -->
```java
String badXml = "<properties><entry key=\"a\">1</entry></properties>";
Properties props = new Properties();
try {
    props.loadFromXML(new ByteArrayInputStream(badXml.getBytes("UTF-8")));
} catch (InvalidPropertiesFormatException e) {
    System.out.println("loadFromXML 缺少 DOCTYPE -> " + e.getClass().getName());
// => loadFromXML 缺少 DOCTYPE -> java.util.InvalidPropertiesFormatException
    System.out.println("是 IOException 的子类 -> " + (e instanceof IOException));
// => 是 IOException 的子类 -> true
    System.out.println("getCause() 是否为非 null -> " + (e.getCause() != null));
// => getCause() 是否为非 null -> true
}
```
<!-- /doctest -->

**合法的属性 XML 正常读取**

<!-- doctest java/util/InvalidPropertiesFormatException/InvalidPropertiesFormatExceptionDemo.java#load-from-xml-ok -->
```java
String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
        + "<!DOCTYPE properties SYSTEM \"http://java.sun.com/dtd/properties.dtd\">\n"
        + "<properties><entry key=\"name\">java-mdn</entry></properties>";
Properties ok = new Properties();
ok.loadFromXML(new ByteArrayInputStream(xml.getBytes("UTF-8")));
System.out.println("合法 XML 读取到 -> " + ok.getProperty("name"));
// => 合法 XML 读取到 -> java-mdn
```
<!-- /doctest -->

**本类不支持序列化**

<!-- doctest java/util/InvalidPropertiesFormatException/InvalidPropertiesFormatExceptionDemo.java#not-serializable -->
```java
try {
    ObjectOutputStream out = new ObjectOutputStream(new ByteArrayOutputStream());
    out.writeObject(new InvalidPropertiesFormatException("不可序列化"));
    out.close();
} catch (NotSerializableException e) {
    System.out.println("序列化抛出 -> " + e.getClass().getName());
// => 序列化抛出 -> java.io.NotSerializableException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> Not serializable.
}
```
<!-- /doctest -->

{{Members java.util.InvalidPropertiesFormatException}}

## 版本兼容性

{{Compat java.util.InvalidPropertiesFormatException}}

{{MemberCompat java.util.InvalidPropertiesFormatException}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- {{Jref java.util.Properties#loadFromXML}}：输入不是合法属性 XML 时抛出本异常
- [`Properties`](../Properties/index.md)：属性集合类
- [`InvalidPropertiesFormatException(...)`](constructors/index.md)：本类的两个构造器
