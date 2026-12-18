---
title: UnsatisfiedLinkError
compat: java.lang.UnsatisfiedLinkError
---

# UnsatisfiedLinkError

**`UnsatisfiedLinkError`** 在 Java 虚拟机找不到声明为 `native` 的方法所对应的本地语言实现时抛出。

```java
public class UnsatisfiedLinkError extends LinkageError
```

## 描述

javadoc 的说明是：当 Java 虚拟机无法找到某个声明为 `native` 的方法的适当本地语言（native-language）定义时，抛出此错误。

`native` 方法只有 Java 侧的声明，没有方法体，实现位于本地动态库中（通常是用 C 或 C++ 通过 JNI 提供的函数）。虚拟机调用这类方法时，必须先在已加载的本地库中找到按 JNI 规则命名的导出符号（例如 `Java_包名_类名_方法名`）；如果找不到，就在调用点抛出 `UnsatisfiedLinkError`。使用 `System.loadLibrary` 或 `System.load` 加载库时，如果库文件本身找不到或无法加载，同样会抛出这个错误。

常见触发情形：

| 情形 | 说明 |
|---|---|
| 本地库没有加载 | 忘记调用 `System.load` 或 `System.loadLibrary`，或库文件不在 `java.library.path` 指定的目录中 |
| 库中没有对应符号 | 导出的函数名与 JNI 命名规则不一致，例如漏了包名前缀，或重载方法缺少参数签名后缀 |
| 库的依赖缺失 | 本地库存在，但它依赖的其它动态库找不到，导致加载失败 |
| 类加载器问题 | 同一个本地库被不同的类加载器加载，而虚拟机只允许一个类加载器加载它 |

**与相邻错误的关系。**

| 类型 | 含义 |
|---|---|
| `UnsatisfiedLinkError` | 本地方法找不到实现，或本地库加载失败 |
| `LinkageError` | 直接父类，类链接阶段各类不兼容问题的总类 |
| `NoClassDefFoundError` | 找不到类的定义 |
| `ExceptionInInitializerError` | 静态初始化块抛出异常，导致类初始化失败 |

**非受检。** 它继承自 `LinkageError`，属于 `Error` 分支，不需要在方法签名里声明 `throws`；`catch (Exception e)` 接不住它，需要按 `UnsatisfiedLinkError`、`LinkageError` 或 `Error` 捕获。

**怎么排查。** 先确认库名与搜索路径：`System.loadLibrary("foo")` 会在 `java.library.path` 中查找当前平台对应的文件名，也可以改用 `System.load` 传绝对路径。再用 `nm -D`（Linux/macOS）或 `dumpbin /exports`（Windows）检查库中是否导出了符合 JNI 命名规则的符号。如果本地库只是可选能力，可以捕获 `UnsatisfiedLinkError` 后降级到纯 Java 实现。

**构造对象。** 它有两个构造器：无参构造器和 `UnsatisfiedLinkError(String)`，详见 [`UnsatisfiedLinkError(...)`](constructors/)。实际运行中由虚拟机抛出；手工构造主要用于测试或模拟。

## 示例

示例类里声明了一个没有对应本地实现的 `static native void missingNativeMethod();`，直接调用它就会触发错误。

**调用未实现的 `native` 方法**

<!-- doctest java/lang/UnsatisfiedLinkError/UnsatisfiedLinkErrorJob106.java#missing-native-method -->
```java
try {
    missingNativeMethod();
} catch (UnsatisfiedLinkError e) {
    System.out.println("调用未实现的 native 方法 -> " + e.getClass().getName());
// => 调用未实现的 native 方法 -> java.lang.UnsatisfiedLinkError
    System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
// => 是 LinkageError -> true
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> UnsatisfiedLinkErrorJob106.missingNativeMethod()V
}
```
<!-- /doctest -->

**加载不存在的本地库**

<!-- doctest java/lang/UnsatisfiedLinkError/UnsatisfiedLinkErrorJob106.java#load-library-missing -->
```java
try {
    System.loadLibrary("no_such_native_library_106");
} catch (UnsatisfiedLinkError e) {
    System.out.println("加载不存在的本地库 -> " + e.getClass().getSimpleName());
// => 加载不存在的本地库 -> UnsatisfiedLinkError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> no no_such_native_library_106 in java.library.path
}
```
<!-- /doctest -->

**手工构造并抛出**

<!-- doctest java/lang/UnsatisfiedLinkError/UnsatisfiedLinkErrorJob106.java#throw-and-catch -->
```java
try {
    throw new UnsatisfiedLinkError("本地库缺少符号");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.UnsatisfiedLinkError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 本地库缺少符号
}
```
<!-- /doctest -->

{{Members java.lang.UnsatisfiedLinkError}}

## 版本兼容性

{{Compat java.lang.UnsatisfiedLinkError}}

{{MemberCompat java.lang.UnsatisfiedLinkError}}

## 参见

- [`UnsatisfiedLinkError(...)`](constructors/) —— 两个构造器的用法与参数
- [`LinkageError`](../LinkageError/index.md) —— 直接父类
- [`Error`](../Error/index.md) —— 更上层的父类
- [`ClassLoader`](../ClassLoader/index.md) —— 类加载与本地库加载相关的入口
- [`java.lang`](../index.md) —— 本包全部类型
