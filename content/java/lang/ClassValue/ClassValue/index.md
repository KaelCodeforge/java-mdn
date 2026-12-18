---
title: ClassValue(...)
compat: java.lang.ClassValue#ClassValue
---

# ClassValue(...)

```java
protected ClassValue()
```

## 描述

`ClassValue` 唯一的构造器，声明为 `protected`，只供子类构造器调用（通常是子类构造器里编译器隐式插入的 `super()`）。要使用 `ClassValue`，定义子类并重写 {{Jref java.lang.ClassValue#computeValue}}，再通过子类构造器创建实例。

## 返回值

没有返回值。

## 示例

**定义匿名子类并创建实例**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#constructor-basic -->
```java
ClassValue<String> anonymous = new ClassValue<String>() {
    @Override
    protected String computeValue(Class<?> type) {
        return "value-of-" + type.getSimpleName();
    }
};
System.out.println("匿名子类 get(String): " + anonymous.get(String.class));
// => 匿名子类 get(String): value-of-String
System.out.println("匿名子类 get(Integer): " + anonymous.get(Integer.class));
// => 匿名子类 get(Integer): value-of-Integer
System.out.println("再次取 String: " + anonymous.get(String.class));
// => 再次取 String: value-of-String
```
<!-- /doctest -->

匿名子类调用 `ClassValue` 的受保护构造器，并重写 `computeValue`；创建出的实例对 `String.class` 和 `Integer.class` 分别给出一份计算结果。

## 版本兼容性

{{Compat java.lang.ClassValue#ClassValue}}

## 参见

- {{Jref java.lang.ClassValue#computeValue}} —— 子类必须实现的抽象方法
- {{Jref java.lang.ClassValue#get}} —— 读取值
- {{Jref java.lang.ClassValue#remove}} —— 移除值
- [`ClassValue`](../index.md) —— 这个类型的全部成员
