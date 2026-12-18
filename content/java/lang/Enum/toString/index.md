---
title: toString()
compat: java.lang.Enum#toString
---

# toString()

```java
public String toString()
```

## 描述

`Enum` 的 `toString` 返回枚举常量的名字，默认与 `name()` 相同；枚举类型可以重写它来提供更适合展示的字符串形式。

默认实现返回常量的声明名。javadoc 说明这个方法可以重写，但通常没有必要；当枚举需要一种更「面向程序员/用户友好」的文本形式时，枚举类应当重写 `toString()`。重写只影响 `toString()`，{{Jref java.lang.Enum#name}} 仍然返回精确的声明名。注意 `toString()` 没有声明为 `final`，而 `name()` 是 `final` 的。

## 返回值

返回 `String`，该枚举常量的字符串表示。默认返回声明名；如果枚举类重写了 `toString()`，则返回重写后的结果。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#toString-default-and-override -->
```java
System.out.println("默认 toString() 返回 name() -> " + Color.GREEN.toString() + " / " + Color.GREEN.name());
// => 默认 toString() 返回 name() -> GREEN / GREEN
System.out.println("重写 toString() 后拼接 -> " + ("" + Status.DONE));
// => 重写 toString() 后拼接 -> 已完成
System.out.println("name() 仍是声明名 -> " + Status.DONE.name());
// => name() 仍是声明名 -> DONE
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#toString}}

## 参见

- {{Jref java.lang.Enum#name}} —— 恒定的声明名
- {{Jref java.lang.Enum#valueOf}} —— 按声明名查找常量
- [`Enum`](../index.md) —— 这个类型的全部成员
