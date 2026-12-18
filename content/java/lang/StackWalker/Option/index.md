---
title: Option
compat: java.lang.StackWalker#Option
---

# Option

`StackWalker` 里声明的嵌套枚举，用来配置遍历器能获取到哪些栈帧信息。创建遍历器时通过 `getInstance(Option)` 或 `getInstance(Set<Option>)` 传入。

## 语法

```java
public static final enum Option
```

## 描述

枚举常量：

| 常量 | 含义 |
|---|---|
| `RETAIN_CLASS_REFERENCE` | 在遍历得到的栈帧里保留 `Class` 对象；只有带上它，`StackWalker.getCallerClass()` 和 `StackFrame.getDeclaringClass()` 才能使用。 |
| `DROP_METHOD_INFO` | 丢弃栈帧的方法信息：方法名、方法类型、行号、字节码索引、源文件名以及是否 native 方法都不再收集。此后在栈帧上调用这些方法会抛出 `UnsupportedOperationException`。适合只关心「哪一层是哪个类」时减少开销。 |
| `SHOW_REFLECT_FRAMES` | 显示所有反射帧，包括 `java.lang.reflect.Method.invoke`、`java.lang.reflect.Constructor.newInstance(Object...)` 及其反射实现类的帧。默认情况下这些帧被隐藏。注意：与 `Method.invoke` / `Constructor.newInstance` 等价的工具方法（如 `Class.newInstance`）不受任何遍历选项控制，不会被这个选项显示或过滤。 |
| `SHOW_HIDDEN_FRAMES` | 显示所有隐藏帧：包括反射帧，以及在虚拟机实现中额外隐藏的实现相关帧。 |

默认（不传任何选项）时，遍历器收集类名与方法信息，但不保留 `Class` 引用，并隐藏反射帧与实现类帧。

## 示例

<!-- doctest java/lang/StackWalker/StackWalkerBasics.java#option -->
```java
System.out.println("全部选项: " + Arrays.toString(Option.values()));
// => 全部选项: [RETAIN_CLASS_REFERENCE, SHOW_REFLECT_FRAMES, SHOW_HIDDEN_FRAMES]
try {
    Method defaultWalk = StackWalkerBasics.class.getDeclaredMethod("reflectionFrames", boolean.class);
    Object hiddenByDefault = defaultWalk.invoke(null, false);
    Object shownByOption = defaultWalk.invoke(null, true);
    System.out.println("默认不显示反射帧: " + !Boolean.TRUE.equals(hiddenByDefault));
// => 默认不显示反射帧: true
    System.out.println("SHOW_REFLECT_FRAMES 显示反射帧: " + Boolean.TRUE.equals(shownByOption));
// => SHOW_REFLECT_FRAMES 显示反射帧: true
} catch (ReflectiveOperationException e) {
    throw new RuntimeException(e);
}
```
<!-- /doctest -->

`Option.values()` 列出了全部枚举常量；通过反射调用一个静态方法，默认遍历器看不到反射帧，而带 `SHOW_REFLECT_FRAMES` 的遍历器能看到 `reflect` 相关的帧。

## 版本兼容性

{{Compat java.lang.StackWalker#Option}}

## 参见

- {{Jref java.lang.StackWalker#getInstance}} —— 传入这些选项创建遍历器
- [`StackFrame`](../StackFrame/index.md) —— 受选项影响的栈帧接口
- [`StackWalker`](../index.md) —— 这个类型的全部成员
