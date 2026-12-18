---
title: toString()
compat: java.lang.StackTraceElement#toString
---

# toString()

```java
public String toString()
```

## 描述

返回该栈帧元素的字符串表示，通常显示为 `类名.方法名(文件名:行号)` 的形式。

## 返回值

返回 `String`。具体格式取决于实现，但通常按以下规则拼装：

| 情况 | 典型输出 |
|---|---|
| 文件名与非负行号都可用 | `MyClass.mash(MyClass.java:9)` |
| 文件名为 `null`、行号不可用 | `MyClass.mash(Unknown Source)` |
| 文件名为 `null` 且行号为 `-2`（native 方法） | `MyClass.mash(Native Method)` |
| 文件名可用、行号不可用（负数但不是 `-2`） | `MyClass.mash(MyClass.java)` |

其中 `MyClass` 是类的全限定名，`mash` 是方法名，`MyClass.java` 是源文件名，`9` 是源行号。注意：native 判断优先于文件名和行号；行号负值但非 `-2` 时，只要文件名非空就只打印文件名。

## 示例

**四种典型格式**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#toString -->
```java
System.out.println(new StackTraceElement("MyClass", "mash", "MyClass.java", 9));
// => MyClass.mash(MyClass.java:9)
System.out.println(new StackTraceElement("MyClass", "mash", "MyClass.java", -1));
// => MyClass.mash(MyClass.java)
System.out.println(new StackTraceElement("MyClass", "mash", null, -1));
// => MyClass.mash(Unknown Source)
System.out.println(new StackTraceElement("MyClass", "mash", null, -2));
// => MyClass.mash(Native Method)
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#toString}}

## 参见

- {{Jref java.lang.StackTraceElement#getFileName}} —— 文件名来源
- {{Jref java.lang.StackTraceElement#getLineNumber}} —— 行号来源
- {{Jref java.lang.StackTraceElement#isNativeMethod}} —— 决定是否输出 `(Native Method)`
- {{Jref java.lang.Throwable#printStackTrace}} —— 把整组栈帧逐行打印到错误输出
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
