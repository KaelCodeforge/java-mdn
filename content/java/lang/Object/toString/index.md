---
title: toString()
compat: java.lang.Object#toString
---

# toString()

```java
public String toString()
```

## 描述

返回对象的字符串表示。`Object` 的默认格式是 `类名@身份哈希的十六进制`，如 `java.lang.Object@1b6d3586`；覆写它主要是给人看日志、调试器、错误消息。

`println` 与字符串拼接遇到对象会自动调它，所以覆写一次到处受益：

## 返回值

非 `null` 的字符串，默认格式是 `类名@十六进制身份哈希`；原始 `Object.toString()` 从不抛异常。

## 示例

<!-- doctest java/lang/Object/ObjectBasics.java#tostring -->
```java
Point t = new Point(3, 4);
System.out.println(t);
// => Point(3, 4)
System.out.println("拼接 \"值是 \" + t -> " + ("值是 " + t));
// => 拼接 "值是 " + t -> 值是 Point(3, 4)
Object plain = new Object();
String s = plain.toString();
System.out.println("默认 toString 是 类名@十六进制 的形式：" + s.startsWith("java.lang.Object@"));
// => 默认 toString 是 类名@十六进制 的形式：true
```
<!-- /doctest -->

没覆写 `toString` 的类，日志里就是 `java.lang.Object@1b6d3586` 这种没法排查的形式；` getClass().getName() + '@' + Integer.toHexString(hashCode())` 就是默认实现的全部。

## 版本兼容性

{{Compat java.lang.Object#toString}}

## 参见

- [getClass](../getClass/) —— 默认实现里类名的来源
- {{Jref java.lang.String#concat}} —— 拼接内部就是 `String` 的 concat / `StringBuilder`
