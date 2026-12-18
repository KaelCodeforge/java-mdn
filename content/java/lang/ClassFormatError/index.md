---
title: ClassFormatError
compat: java.lang.ClassFormatError
---

# ClassFormatError

**`ClassFormatError`** 在 Java 虚拟机尝试读取 class 文件、并判定该文件格式畸形或无法被解释为 class 文件时抛出。

```java
public class ClassFormatError extends LinkageError
```

## 描述

javadoc 的说明是：当 Java 虚拟机尝试读取一个 class 文件并确定该文件格式错误（malformed），或者无法以 class 文件的方式解释它时，抛出 `ClassFormatError`。

class 文件有严格的二进制格式：开头必须是 `0xCAFEBABE` 魔数，随后是版本号、常量池、访问标志、字段与方法表等结构。任何一项不满足规范，虚拟机在 `ClassLoader.defineClass` 或加载类时就会抛出本错误。常见情形包括：

| 情形 | 说明 |
|---|---|
| 文件被截断或损坏 | 下载不完整、磁盘损坏、jar 包传输出错 |
| 魔数不对 | 传入的数据根本不是 class 文件 |
| 结构非法 | 常量池索引越界、属性长度不一致、字段或方法描述符非法 |
| 版本过高 | 由更高版本的编译器生成，低版本虚拟机无法识别；这种情况抛出的是其子类 `UnsupportedClassVersionError` |

**与 `ClassNotFoundException` 的区别。** 两者都发生在“加载类”的时候，但含义完全不同：

| 对比 | `ClassNotFoundException` | `ClassFormatError` |
|---|---|---|
| 类型 | 受检异常（`Exception` 分支） | 错误（`Error` 分支） |
| 含义 | 按名字找不到类 | 找到了数据，但不是合法的 class 文件 |
| 能否捕获恢复 | 可以捕获并降级 | 通常不应捕获，属于链接期错误 |

**非受检。** `ClassFormatError` 直接继承 `LinkageError`，属于 `Error` 分支，不需要在 `throws` 中声明；`catch (Exception e)` 接不住它。遇到它应当检查打包构建流程、依赖是否被替换或损坏、编译器与运行时版本是否匹配。

**构造对象。** 它有两个构造器：无参构造器和 `ClassFormatError(String)`，详见 [`ClassFormatError(...)`](constructors/)。

## 示例

**魔数错误的数据传给 `defineClass`**

<!-- doctest java/lang/ClassFormatError/ClassFormatErrorBasics.java#defineClass-bad-magic -->
```java
try {
    new BrokenLoader().define("com.example.Broken", new byte[] {1, 2, 3, 4});
} catch (ClassFormatError e) {
    System.out.println("非法字节进入 defineClass -> " + e.getClass().getName());
// => 非法字节进入 defineClass -> java.lang.ClassFormatError
    System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
// => 是 LinkageError -> true
}
```
<!-- /doctest -->

**只有魔数、内容被截断**

<!-- doctest java/lang/ClassFormatError/ClassFormatErrorBasics.java#defineClass-truncated -->
```java
try {
    new BrokenLoader().define("com.example.Truncated",
            new byte[] {(byte) 0xCA, (byte) 0xFE, (byte) 0xBA, (byte) 0xBE});
} catch (ClassFormatError e) {
    System.out.println("只有魔数 -> " + e.getClass().getSimpleName());
// => 只有魔数 -> ClassFormatError
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
}
```
<!-- /doctest -->

**构造并抛出**

<!-- doctest java/lang/ClassFormatError/ClassFormatErrorBasics.java#throw-and-catch -->
```java
try {
    throw new ClassFormatError("class 文件格式非法");
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getName());
// => 按 Error 捕获 -> java.lang.ClassFormatError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> class 文件格式非法
}
```
<!-- /doctest -->

{{Members java.lang.ClassFormatError}}

## 版本兼容性

{{Compat java.lang.ClassFormatError}}

{{MemberCompat java.lang.ClassFormatError}}

## 参见

- [`ClassFormatError(...)`](constructors/) —— 两个构造器的用法与参数
- [`LinkageError`](../LinkageError/index.md) —— 直接父类
- [`UnsupportedClassVersionError`](../UnsupportedClassVersionError/index.md) —— class 文件版本不被当前虚拟机支持时的子类
- [`ClassLoader`](../ClassLoader/index.md) —— `defineClass` 读取 class 字节的入口
- [`ClassNotFoundException`](../ClassNotFoundException/index.md) —— 找不到类时的受检异常
- [`java.lang`](../index.md) —— 本包全部类型
