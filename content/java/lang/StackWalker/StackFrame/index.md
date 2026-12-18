---
title: StackFrame
compat: java.lang.StackWalker#StackFrame
---

# StackFrame

`StackWalker` 里声明的嵌套接口，表示一次方法调用对应的栈帧，也就是 `walk` 和 `forEach` 给出的流里的元素。

## 语法

```java
public static interface StackFrame
```

## 描述

一个 `StackFrame` 能提供哪些信息由创建遍历器时配置的 `Option` 决定：

| 方法 | 返回 | 说明 |
|---|---|---|
| `getClassName()` | `String` | 方法所在声明类的二进制名 |
| `getMethodName()` | `String` | 方法名；配置 `DROP_METHOD_INFO` 时抛 `UnsupportedOperationException` |
| `getDeclaringClass()` | `Class<?>` | 声明该方法的类；未配置 `RETAIN_CLASS_REFERENCE` 时抛 `UnsupportedOperationException` |
| `getMethodType()` | `MethodType` | 方法的参数类型与返回类型；需要同时保留类引用且不丢弃方法信息，否则抛 `UnsupportedOperationException` |
| `getDescriptor()` | `String` | 方法在虚拟机规范里的描述符；配置 `DROP_METHOD_INFO` 时抛 `UnsupportedOperationException` |
| `getByteCodeIndex()` | `int` | 执行点在 `Code` 属性中的字节码索引；native 方法返回负数 |
| `getFileName()` | `String` | 源文件名，不可用时返回 `null` |
| `getLineNumber()` | `int` | 源文件行号，不可用时返回负数 |
| `isNativeMethod()` | `boolean` | 该执行点是否位于 native 方法中 |
| `toStackTraceElement()` | `StackTraceElement` | 转成传统的 `StackTraceElement`；配置 `DROP_METHOD_INFO` 时抛 `UnsupportedOperationException` |

默认配置下可以读取类名、方法名、文件名、行号等，但不能取 `Class` 对象；需要 `Class` 时在 `getInstance` 时传入 `Option.RETAIN_CLASS_REFERENCE`。

## 示例

<!-- doctest java/lang/StackWalker/StackWalkerBasics.java#stack-frame -->
```java
StackFrame frame = StackWalker.getInstance().walk(stream -> stream
        .filter(f -> f.getMethodName().equals("main"))
        .findFirst()
        .orElseThrow(IllegalStateException::new));
System.out.println("类名: " + frame.getClassName());
// => 类名: StackWalkerBasics
System.out.println("方法名: " + frame.getMethodName());
// => 方法名: main
System.out.println("源文件名: " + frame.getFileName());
// => 源文件名: StackWalkerBasics.java
System.out.println("是 native 方法: " + frame.isNativeMethod());
// => 是 native 方法: false
try {
    frame.getDeclaringClass();
} catch (UnsupportedOperationException e) {
    System.out.println("未开 RETAIN_CLASS_REFERENCE 时取声明类: " + e.getClass().getSimpleName());
// => 未开 RETAIN_CLASS_REFERENCE 时取声明类: UnsupportedOperationException
}
StackFrame retained = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).walk(stream -> stream
        .filter(f -> f.getMethodName().equals("main"))
        .findFirst()
        .orElseThrow(IllegalStateException::new));
System.out.println("开选项后的声明类: " + retained.getDeclaringClass().getSimpleName());
// => 开选项后的声明类: StackWalkerBasics
StackTraceElement element = retained.toStackTraceElement();
System.out.println("转 StackTraceElement: " + element.getClassName() + "." + element.getMethodName());
// => 转 StackTraceElement: StackWalkerBasics.main
```
<!-- /doctest -->

代码从当前栈里挑出 `main` 那一帧：默认遍历器可以读出类名、方法名、源文件名与是否 native，但调用 `getDeclaringClass()` 会抛 `UnsupportedOperationException`；同一个位置改用带 `RETAIN_CLASS_REFERENCE` 的遍历器就能取到声明类，并能转换成 `StackTraceElement`。

## 版本兼容性

{{Compat java.lang.StackWalker#StackFrame}}

## 参见

- {{Jref java.lang.StackWalker#walk}} —— 栈帧从这条流里流出
- {{Jref java.lang.StackWalker#forEach}} —— 逐帧执行动作
- [`Option`](../Option/index.md) —— 控制栈帧信息的选项
- [`StackTraceElement`](../../StackTraceElement/index.md) —— 传统的栈帧描述对象
- [`StackWalker`](../index.md) —— 这个类型的全部成员
