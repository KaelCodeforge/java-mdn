---
title: constantName()
compat: java.lang.EnumConstantNotPresentException#constantName
---

# constantName()

`constantName()` 返回缺失的枚举常量的名字，也就是构造这个异常时传入的字符串。

```java
public String constantName()
```

## 返回值

返回缺失常量的名字，类型是 `String`。返回的是构造时传入的字符串本身；构造器只是原样保存，不做大小写转换或其它处理，正常构造的实例不会返回 `null`。

## 说明

- 这个名字可以直接与枚举常量的 `name()` 比较，或者用 `Enum.valueOf` 之外的方式检查枚举类型里是否存在同名常量。
- 与 `enumType()` 的区别：常量名只包含标识符本身（例如 `"BLUE"`），不带枚举类型前缀；完整定位一个常量需要把 `enumType()` 和 `constantName()` 合起来看。
- 异常消息 `getMessage()` 是 `enumType().getName() + "." + constantName()`，从消息里也能看到这个名字。

## 示例

**返回构造时传入的常量名**

<!-- doctest java/lang/EnumConstantNotPresentException/EnumConstantNotPresentExceptionBasics.java#constantName -->
```java
System.out.println("constantName(): " + e.constantName());
// => constantName(): BLUE
System.out.println("constantName() 大小写敏感: " + new EnumConstantNotPresentException(Color.class, "red").constantName());
// => constantName() 大小写敏感: red
System.out.println("other.constantName(): " + other.constantName());
// => other.constantName(): URGENT
```
<!-- /doctest -->

**用 `constantName()` 判断常量是否存在于枚举中**

<!-- doctest java/lang/EnumConstantNotPresentException/EnumConstantNotPresentExceptionBasics.java#existing-constant-check -->
```java
boolean exists = false;
for (Color c : Color.values()) {
    if (c.name().equals(e.constantName())) {
        exists = true;
    }
}
System.out.println("枚举中是否存在 " + e.constantName() + ": " + exists);
// => 枚举中是否存在 BLUE: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.EnumConstantNotPresentException#constantName}}

## 参见

- {{Jref java.lang.EnumConstantNotPresentException#enumType}} —— 缺失常量所属的枚举类型
- [`EnumConstantNotPresentException`](../index.md) —— 这个类型的全部成员
