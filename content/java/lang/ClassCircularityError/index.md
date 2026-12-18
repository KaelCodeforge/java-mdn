---
title: ClassCircularityError
compat: java.lang.ClassCircularityError
---

# ClassCircularityError

**`ClassCircularityError`** 在虚拟机加载类时检测到父类层次中出现循环时抛出。

```java
public class ClassCircularityError extends LinkageError
```

## 描述

javadoc 的说明很简短：当 Java 虚拟机检测到正在加载的类在父类层次上存在循环（circularity in the superclass hierarchy）时抛出此错误。

正常情况下，编译器不允许继承关系成环，写 `class A extends B {}` 和 `class B extends A {}` 会在编译阶段直接报错。这个错误出现在类文件不是由编译器正常产出的场景：例如字节码生成工具、代理框架或自定义类加载器拼出了 `A extends B` 且 `B extends A`（或经由更多层间接形成环）的定义，虚拟机在加载、解析父类链时发现绕回了原点，于是中断加载并抛出 `ClassCircularityError`。

它继承自 `LinkageError`，再往上属于 `Error`：

| 层级 | 类型 | 含义 |
|---|---|---|
| 直接父类 | `LinkageError` | 类链接过程中出现的错误 |
| 根 | `Error` | 非受检的严重问题，应用不应捕获 |
| 常见兄弟 | `NoClassDefFoundError`、`UnsupportedClassVersionError` | 同样在加载或链接阶段抛出 |

**非受检。** 它属于 `Error` 分支，不需要也不能靠声明 `throws` 处理；`catch (Exception e)` 接不住它。出现这类错误几乎总意味着生成的字节码或加载的类文件本身有问题，应当检查代码生成工具、依赖版本或类路径，而不是在运行期兜底吞掉。

**构造对象。** 它有两个构造器：无参构造器和带 `String` 消息的 `ClassCircularityError(String)`，详见 [`ClassCircularityError(...)`](constructors/)。实际运行中由虚拟机抛出；手工构造主要用于测试或模拟。

## 示例

**类型层级：是 `LinkageError`，不是 `Exception`**

<!-- doctest java/lang/ClassCircularityError/ClassCircularityErrorBasics.java#hierarchy -->
```java
ClassCircularityError noArg = new ClassCircularityError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("是 LinkageError -> " + (noArg instanceof LinkageError));
// => 是 LinkageError -> true
System.out.println("是 Error -> " + (noArg instanceof Error));
// => 是 Error -> true
Object asObject = noArg;
System.out.println("是 Exception -> " + (asObject instanceof Exception));
// => 是 Exception -> false
```
<!-- /doctest -->

**构造并抛出**

<!-- doctest java/lang/ClassCircularityError/ClassCircularityErrorBasics.java#throw-and-catch -->
```java
try {
    throw new ClassCircularityError("加载类时检测到父类层次出现循环");
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getName());
// => 按 Error 捕获 -> java.lang.ClassCircularityError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 加载类时检测到父类层次出现循环
}
```
<!-- /doctest -->

**`catch (Exception)` 接不住它**

<!-- doctest java/lang/ClassCircularityError/ClassCircularityErrorBasics.java#not-caught-by-exception -->
```java
boolean caughtByException = false;
try {
    try {
        throw new ClassCircularityError("循环继承");
    } catch (Exception e) {
        caughtByException = true;
    }
} catch (ClassCircularityError e) {
    System.out.println("catch (Exception) 接得住吗 -> " + caughtByException);
// => catch (Exception) 接得住吗 -> false
    System.out.println("按 ClassCircularityError 捕获 -> " + e.getClass().getSimpleName());
// => 按 ClassCircularityError 捕获 -> ClassCircularityError
}
```
<!-- /doctest -->

{{Members java.lang.ClassCircularityError}}

## 版本兼容性

{{Compat java.lang.ClassCircularityError}}

{{MemberCompat java.lang.ClassCircularityError}}

## 参见

- [`ClassCircularityError(...)`](constructors/) —— 两个构造器的用法与参数
- [`LinkageError`](../LinkageError/index.md) —— 直接父类
- [`ClassFormatError`](../ClassFormatError/index.md) —— 同样在读取或加载类文件时抛出的链接错误
- [`Error`](../Error/index.md) —— 非受检 `Throwable` 的根
- [`java.lang`](../index.md) —— 本包全部类型
