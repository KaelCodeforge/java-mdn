---
title: intValue()
compat: java.lang.Integer#intValue
---

# intValue()

```java
public int intValue()
```

## 描述

继承自 `Number` 的核心方法：**拆箱**，原样返回被包装的 `int`。自动拆箱（`Integer n; int x = n;`）编译后就调用它，`null` 引用拆箱抛 `NullPointerException`。

## 返回值

被包装的值本身——拆箱就是调它，不会创建新对象。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#intvalue -->
```java
Integer v = Integer.valueOf(-7);
System.out.println("intValue() 原样返回：" + v.intValue());
// => intValue() 原样返回：-7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#intValue}}
