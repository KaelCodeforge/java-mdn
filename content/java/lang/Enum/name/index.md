---
title: name()
compat: java.lang.Enum#name
---

# name()

```java
public final String name()
```

## 描述

`Enum` 的 `name` 返回枚举常量在声明中的名字，即声明时使用的标识符原样，不受 `toString` 是否被重写的影响。

名字就是源码里声明常量时写的标识符，一个字符都不会变。`name()` 被声明为 `final`，不能被重写。大多数情况下更推荐使用 `toString()`，因为它可能被枚举类重写成更适合展示的文本；但如果你需要的是**精确、稳定**的声明名（例如做持久化编码、按名查找常量），就要用 `name()`，因为重写 `toString()` 不会改变它。`Enum.valueOf` 按名称查找常量时匹配的也正是这个名字。

## 返回值

返回 `String`，该枚举常量在枚举声明中的精确名称。与 `toString()` 不同，返回值不随枚举类重写 `toString` 而改变。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#name-declared -->
```java
System.out.println("name() 返回声明标识符 -> " + Status.TODO.name());
// => name() 返回声明标识符 -> TODO
System.out.println("重写 toString() 后返回 -> " + Status.TODO.toString());
// => 重写 toString() 后返回 -> 待办
System.out.println("重写 toString() 不影响 name() -> " + (Status.TODO.name().equals("TODO")));
// => 重写 toString() 不影响 name() -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#name}}

## 参见

- {{Jref java.lang.Enum#toString}} —— 默认为名字，但可被重写成更友好的文本
- {{Jref java.lang.Enum#valueOf}} —— 按名称查找枚举常量
- {{Jref java.lang.Enum#ordinal}} —— 常量的声明序号
- [`Enum`](../index.md) —— 这个类型的全部成员
