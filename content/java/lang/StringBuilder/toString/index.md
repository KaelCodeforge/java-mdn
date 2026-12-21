---
title: toString()
compat: java.lang.StringBuilder#toString
---

# toString()

```java
public String toString()
```

## 描述

`StringBuilder` 的 **`toString`** 返回一个表示当前序列数据的字符串：会分配一个新的 `String` 对象，并用本对象当前表示的字符序列初始化它，然后返回这个 `String`。每次调用都会新建一个 `String` 对象，并把此刻的字符序列复制进去，因此之后对 `StringBuilder` 的修改不会影响已经返回的字符串。

因为 `StringBuilder` 并没有重写 `equals`，它按引用比较；需要按内容比较时，通常先转成 `String` 或与另一方的 `toString()` 结果比较。本方法继承自 `AbstractStringBuilder`，由其子类提供实现。

## 返回值

返回 `String`：内容与调用时构建器中的字符序列相同的新字符串对象，绝不是构建器本身；之后对构建器的追加、删除、替换等操作都不会改变这个字符串。空构建器返回空串 `""`。

## 示例

**返回快照字符串**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#toString-basic -->
```java
{
    StringBuilder sb = new StringBuilder("abc");
    String s = sb.toString();
    System.out.println("toString -> " + s);
// => toString -> abc
    System.out.println("内容相等 -> " + s.equals("abc"));
// => 内容相等 -> true
    sb.append("d");
    System.out.println("之后 sb -> " + sb + ", 字符串 s -> " + s);
// => 之后 sb -> abcd, 字符串 s -> abc
    StringBuilder empty = new StringBuilder();
    System.out.println("空构建器 toString -> [" + empty.toString() + "]");
// => 空构建器 toString -> []
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#toString}}

## 参见

- {{Jref java.lang.StringBuilder#append}}：追加内容
- {{Jref java.lang.StringBuilder#reverse}}：反转序列
- {{Jref java.lang.StringBuilder#delete}}：删除一段区间
- [`StringBuilder`](../index.md)：这个类型的全部成员
