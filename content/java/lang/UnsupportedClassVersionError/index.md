---
title: UnsupportedClassVersionError
compat: java.lang.UnsupportedClassVersionError
---

# UnsupportedClassVersionError

**`UnsupportedClassVersionError`** 在 Java 虚拟机读取 class 文件时判定该文件的主、次版本号不被支持时抛出。

```java
public class UnsupportedClassVersionError extends ClassFormatError
```

## 描述

javadoc 的说明是：当 Java 虚拟机尝试读取一个 class 文件，并确定该文件的主版本号（major version）与次版本号（minor version）不受支持时，抛出此错误。

class 文件开头 8 个字节依次是魔数 `0xCAFEBABE`、2 字节次版本号和 2 字节主版本号。主版本号随编译器的发行版本递增，每个虚拟机只接受不超过自身支持上限的 class 文件版本。用较新的编译器编译、却在较旧的虚拟机上运行，加载到这个类时就会抛出该错误，典型消息形如 `Unsupported major.minor version ...`。

**与相邻错误的区别。**

| 类型 | 触发条件 |
|---|---|
| `UnsupportedClassVersionError` | class 文件结构合法，但版本号高于当前虚拟机支持的上限 |
| `ClassFormatError` | 直接父类；class 文件格式畸形或无法解释 |
| `NoClassDefFoundError` | 按名字找到了类，但类文件缺失或加载失败 |

**非受检。** 它继承自 `ClassFormatError`，再往上属于 `LinkageError` 和 `Error`，不是受检异常；`catch (Exception e)` 接不住它。

**怎么处理。** 让编译目标不高于运行时虚拟机支持的版本（例如编译时用 `--release` 指定目标发行版），或者换用支持该 class 文件版本的运行时环境。也要检查构建脚本以及类路径上的第三方 jar 是否由更高版本的编译器产出：这类问题往往要到运行期实际加载那个类时才暴露。

**构造对象。** 它有两个构造器：无参构造器和 `UnsupportedClassVersionError(String)`，详见 [`UnsupportedClassVersionError(...)`](constructors/)。虚拟机会在实际遇到不受支持的 class 文件时抛出它；手工构造主要用于测试或模拟。

## 示例

示例类 `UnsupportedClassVersionErrorJob106` 中的 `RawLoader` 继承 `ClassLoader` 并公开 `defineClass`，`readOwnBytes()` 读取该示例类自身的字节码。把第 6、7 字节（主版本号）改成 100 后再交给 `defineClass`，就会得到虚拟机抛出的 `UnsupportedClassVersionError`。

**定义主版本号过高的 class 文件**

<!-- doctest java/lang/UnsupportedClassVersionError/UnsupportedClassVersionErrorJob106.java#defineClass-newer-major -->
```java
byte[] bytes = readOwnBytes();
bytes[6] = (byte) 0;
bytes[7] = (byte) 100;
try {
    new RawLoader().define("com.example.TooNew", bytes);
} catch (UnsupportedClassVersionError e) {
    System.out.println("class 版本高于当前虚拟机 -> " + e.getClass().getName());
// => class 版本高于当前虚拟机 -> java.lang.UnsupportedClassVersionError
    System.out.println("是 ClassFormatError -> " + (e instanceof ClassFormatError));
// => 是 ClassFormatError -> true
    System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
// => 是 LinkageError -> true
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> com/example/TooNew has been compiled by a more recent version of the Java Runtime (class file version 100.0), this version of the Java Runtime only recognizes class file versions up to 52.0
}
```
<!-- /doctest -->

**类型层级：属于 `Error`，不是 `Exception`**

<!-- doctest java/lang/UnsupportedClassVersionError/UnsupportedClassVersionErrorJob106.java#hierarchy -->
```java
UnsupportedClassVersionError manual = new UnsupportedClassVersionError("类文件版本不受支持");
System.out.println("getMessage() -> " + manual.getMessage());
// => getMessage() -> 类文件版本不受支持
Object asObject = manual;
System.out.println("是 Exception -> " + (asObject instanceof Exception));
// => 是 Exception -> false
System.out.println("是 Error -> " + (manual instanceof Error));
// => 是 Error -> true
```
<!-- /doctest -->

**手工构造并抛出**

<!-- doctest java/lang/UnsupportedClassVersionError/UnsupportedClassVersionErrorJob106.java#throw-and-catch -->
```java
try {
    throw new UnsupportedClassVersionError("无法读取该版本的 class 文件");
} catch (ClassFormatError e) {
    System.out.println("按 ClassFormatError 捕获 -> " + e.getClass().getName());
// => 按 ClassFormatError 捕获 -> java.lang.UnsupportedClassVersionError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 无法读取该版本的 class 文件
}
```
<!-- /doctest -->

{{Members java.lang.UnsupportedClassVersionError}}

## 版本兼容性

{{Compat java.lang.UnsupportedClassVersionError}}

{{MemberCompat java.lang.UnsupportedClassVersionError}}

## 参见

- [`UnsupportedClassVersionError(...)`](constructors/) —— 两个构造器的用法与参数
- [`ClassFormatError`](../ClassFormatError/index.md) —— 直接父类
- [`LinkageError`](../LinkageError/index.md) —— 更上层的父类
- [`ClassLoader`](../ClassLoader/index.md) —— `defineClass` 读取 class 字节的入口
- [`java.lang`](../index.md) —— 本包全部类型
