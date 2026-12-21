---
title: Compiler
compat: java.lang.Compiler
---

# Compiler

**`Compiler`** 是为“把 Java 代码编译为本地机器代码”的编译器及相关服务预留的占位类；按设计它本身什么都不做，只提供一组静态钩子。

```java
public final class Compiler
```

## 描述

> **已删除**：`Compiler` 类已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Compiler` 类用于支持面向本地代码的编译器及相关服务。按设计，这个类自身不执行任何实际操作，它只是为 JIT 编译器实现预留的位置。

虚拟机首次启动时，会检查系统属性 `java.compiler` 是否存在（系统属性可通过 `System.getProperty(String)` 和 `System.getProperty(String, String)` 访问）。如果存在，就把它的值当作一个库的名字（库的具体位置和类型取决于平台），并调用 `System.loadLibrary` 加载该库。如果加载成功，再调用这个库中名为 `java_lang_Compiler_start()` 的函数。

如果没有可用的编译器，这个类中的方法什么都不做。成员如下：

| 成员 | 作用 | 没有可用编译器时 |
|---|---|---|
| {{Jref java.lang.Compiler#compileClass}} | 编译指定的类 | 返回 `false` |
| {{Jref java.lang.Compiler#compileClasses}} | 编译名称匹配指定字符串的所有类 | 返回 `false` |
| {{Jref java.lang.Compiler#command}} | 检查参数类型及其字段并执行某种编译器相关的操作 | 返回 `null` |
| {{Jref java.lang.Compiler#enable}} | 让编译器恢复工作 | 无操作 |
| {{Jref java.lang.Compiler#disable}} | 让编译器停止工作 | 无操作 |

`Compiler` 是 `final` 类且构造器私有，不能实例化，全部方法都是静态方法。在没有加载外部编译器实现的虚拟机里，本章节各方法的返回值都是固定的 `false` / `null`。

## 示例

**没有可用编译器时各静态方法的表现**

<!-- doctest java/lang/Compiler/CompilerJob084.java#class-basic -->
```java
System.out.println("compileClass -> " + Compiler.compileClass(CompilerJob084.class));
// => compileClass -> false
System.out.println("compileClasses -> " + Compiler.compileClasses("CompilerJob084"));
// => compileClasses -> false
System.out.println("command -> " + Compiler.command(CompilerJob084.class));
// => command -> null
Compiler.enable();
Compiler.disable();
System.out.println("enable/disable 已调用");
// => enable/disable 已调用
```
<!-- /doctest -->

## 成员一览

{{Members java.lang.Compiler}}

## 版本兼容性

{{Compat java.lang.Compiler}}

{{MemberCompat java.lang.Compiler}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`System`](../System/index.md) —— `System.loadLibrary` 与系统属性读取
