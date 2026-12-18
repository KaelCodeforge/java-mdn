---
title: getMethodName()
compat: java.lang.StackTraceElement#getMethodName
---

# getMethodName()

```java
public String getMethodName()
```

## 描述

返回包含该栈帧元素所表示执行点的方法名。如果执行点位于实例初始化器或类初始化器内，则返回相应的特殊方法名 `<init>` 或 `<clinit>`（见《Java Virtual Machine Specification》3.9 节）。

## 返回值

包含该执行点的方法名，类型为 `String`。构造器要求方法名非 `null`，因此正常构造出的元素不会返回 `null`。构造器和静态初始化块对应的栈帧分别返回 `<init>` 与 `<clinit>`。

## 示例

**普通方法、构造器与手工构造的栈帧**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#getMethodName -->
```java
StackTraceElement methodEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("getMethodName() -> " + methodEl.getMethodName());
// => getMethodName() -> run
try {
    new Boom();
} catch (IllegalStateException ex) {
    System.out.println("构造器栈帧的方法名 -> " + ex.getStackTrace()[0].getMethodName());
// => 构造器栈帧的方法名 -> <init>
}
try {
    helper();
} catch (RuntimeException ex) {
    System.out.println("普通方法栈帧的方法名 -> " + ex.getStackTrace()[0].getMethodName());
// => 普通方法栈帧的方法名 -> helper
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#getMethodName}}

## 参见

- {{Jref java.lang.StackTraceElement#getClassName}} —— 同一执行点的类名
- {{Jref java.lang.StackTraceElement#getFileName}} —— 源文件名
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
