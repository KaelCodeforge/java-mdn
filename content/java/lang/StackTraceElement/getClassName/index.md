---
title: getClassName()
compat: java.lang.StackTraceElement#getClassName
---

# getClassName()

```java
public String getClassName()
```

## 描述

返回包含该栈帧元素所表示执行点的类的全限定名。

## 返回值

包含该执行点的类的全限定名，类型为 `String`。构造器要求类名非 `null`，因此正常构造出的元素不会返回 `null`。

## 示例

**手工构造的元素与真实异常栈帧**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#getClassName -->
```java
StackTraceElement classEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("getClassName() -> " + classEl.getClassName());
// => getClassName() -> com.example.Demo
StackTraceElement realEl = new RuntimeException("x").getStackTrace()[0];
System.out.println("真实栈帧类名 -> " + realEl.getClassName());
// => 真实栈帧类名 -> StackTraceElementJob073
System.out.println("是 Throwable.getStackTrace() 的首元素 -> " + (realEl instanceof StackTraceElement));
// => 是 Throwable.getStackTrace() 的首元素 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#getClassName}}

## 参见

- {{Jref java.lang.StackTraceElement#getMethodName}} —— 同一执行点的方法名
- {{Jref java.lang.StackTraceElement#getFileName}} —— 源文件名
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
