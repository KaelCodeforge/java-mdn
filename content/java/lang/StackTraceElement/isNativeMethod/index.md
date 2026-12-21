---
title: isNativeMethod()
compat: java.lang.StackTraceElement#isNativeMethod
---

# isNativeMethod()

```java
public boolean isNativeMethod()
```

## 描述

判断该栈帧元素所表示执行点所在的方法是否为 native 方法。

实现上等价于判断 {{Jref java.lang.StackTraceElement#getLineNumber}} 是否等于 `-2`：构造元素时把行号传成 `-2` 就表示它是 native 方法；其它负数（如 `-1`）只表示行号不可用，并不表示 native 方法。

## 返回值

当该执行点所在的方法是 native 方法时返回 `true`，否则返回 `false`。

## 示例

**行号取不同负值时的结果**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#isNativeMethod -->
```java
StackTraceElement nativeEl = new StackTraceElement("java.lang.Object", "hashCode", null, -2);
StackTraceElement javaEl = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("lineNumber == -2 -> " + nativeEl.isNativeMethod());
// => lineNumber == -2 -> true
System.out.println("普通方法 -> " + javaEl.isNativeMethod());
// => 普通方法 -> false
System.out.println("lineNumber == -1 不算 native -> " + new StackTraceElement("com.example.Demo", "run", "Demo.java", -1).isNativeMethod());
// => lineNumber == -1 不算 native -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#isNativeMethod}}

## 参见

- {{Jref java.lang.StackTraceElement#getLineNumber}} —— `-2` 这一约定的来源
- {{Jref java.lang.StackTraceElement#toString}} —— native 方法的特殊输出格式
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
