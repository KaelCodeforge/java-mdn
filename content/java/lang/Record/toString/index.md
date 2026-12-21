---
title: toString()
compat: java.lang.Record#toString
---

# toString()

```java
public abstract String toString()
```

## 描述

`Record` 的抽象方法 `toString` 返回这个 record 的字符串表示。按照 `Object.toString` 的一般契约，它返回一个「在文本上表示」该 record 的字符串：应当简洁而有信息量，便于人阅读。

除一般契约外，record 类还必须满足一条不变量：任意两个相等的 record（按 `Record.equals` 判断）必须产生相等的字符串。只有在极少数情况下，相等组件的值本身无法产生相等字符串时，这条不变量才会被放宽。

隐式实现返回的字符串包含 record 类的名称、各组件名称以及组件值的字符串表示。隐式实现产生的具体格式可能变化，因此应用程序不应解析这个语法来还原组件值，需要组件值时请调用访问器方法。

## 返回值

返回 `String` 类型的字符串表示。由相同组件构造的相等 record 返回相同的字符串；具体格式未作规定，可能变化。

## 示例

**默认的文本格式**

<!-- doctest java/lang/Record/RecordBasics.java#toString-basic -->
```java
System.out.println("Point: " + new Point(3, 4).toString());
// => Point: Point[x=3, y=4]
System.out.println("Box: " + new Box("hello").toString());
// => Box: Box[label=hello]
System.out.println("相等的 record 字符串也相等: "
        + new Point(3, 4).toString().equals(new Point(3, 4).toString()));
// => 相等的 record 字符串也相等: true
```
<!-- /doctest -->

输出形如 `Point[x=3, y=4]`：类名后跟方括号，里面按声明顺序列出组件名与对应值。相等 record 的 `toString` 结果也相等。

## 版本兼容性

{{Compat java.lang.Record#toString}}

## 参见

- {{Jref java.lang.Record#equals}} —— 相等的 record 字符串也相等
- {{Jref java.lang.Record#hashCode}} —— 哈希值
- {{Jref java.lang.Object#toString}} —— 一般的文本表示契约
- [`Record`](../index.md) —— 这个类型的全部成员
