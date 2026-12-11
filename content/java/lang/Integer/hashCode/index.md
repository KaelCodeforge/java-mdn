---
title: hashCode()
compat: java.lang.Integer#hashCode
---

# hashCode()

两个重载：实例版返回**被包装的值本身**（`42` 的 `hashCode` 就是 42）；静态版（JDK 1.8 起）是同一规则对裸 `int` 的提取，写 `hash(Object)` 时用得上。

```java
public int hashCode()
public static int hashCode(int value)
```

## 返回值

实例版返回被包装的值本身（`42` 的 `hashCode` 是 42）；静态版对裸 `int` 是同一规则。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#hashcode -->
```java
Integer y = Integer.valueOf(42);
System.out.println("hashCode() 直接就是值：" + y.hashCode());
// => hashCode() 直接就是值：42
System.out.println("静态 hashCode(int) 一样：" + Integer.hashCode(42));
// => 静态 hashCode(int) 一样：42
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#hashCode, java.lang.Integer#hashCode-int}}
