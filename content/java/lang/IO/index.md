---
title: IO
compat: java.lang.IO
---

# IO

**`IO`** 是一组静态方法，为面向行的标准输入输出提供对 `System.in` 与 `System.out` 的便捷访问。

## 描述

`IO` 把最常用的控制台交互收进了一个最终类：`print` / `println` 向标准输出打印，效果等同于调用 `System.out` 上对应的方法；`readln` 从标准输入读一行文本并返回。

```java
public final class IO
```

### 输出

- {{Jref java.lang.IO#print}} 写入对象的字符串表示，不换行。
- {{Jref java.lang.IO#println}} 的两个重载分别写入一个换行符、或写入对象的字符串表示后换行。

这三个方法都等价于对 `System.out` 调用同名方法，遵循 `System.out` 的字符编码与缓冲行为。

### 输入

{{Jref java.lang.IO#readln}} 的两个重载按 `BufferedReader.readLine()` 的语义从标准输入读**一行**文本并返回，结果不包含行分隔符；读到流末尾且没有读到任何字符时返回 `null`。带参数的 `readln(String)` 会先打印提示字符串（可以为 `null`，此时什么也不打印），再读一行。

解码所用的字符集由系统属性 `stdin.encoding` 指定；该属性不存在或所指定的字符集无法加载时使用 UTF-8。无法映射或格式错误的字节序列会被替换为字符集的默认替换字符串。字符集解码在第一次调用任意 `readln` 方法时建立，可能把超出已返回字符的字节预先缓冲起来；**第一次调用 `readln` 之后**再直接使用 `System.in`，行为是未指定的。

### 使用建议

`IO` 的预期用法是：需要读标准输入的程序只通过 `readln` 读取，不要把它与直接操作 `System.in` 的其他方式混用。发生 I/O 错误时 `readln` 抛出 `IOError`。

## 示例

```java
System.out.println("请输入名字：");
String name = IO.readln("名字：");
IO.println("你好，" + name);
```

**本类没有公开的构造器**，全部成员见下方一览。

{{Members java.lang.IO}}

## 版本兼容性

{{Compat java.lang.IO}}

{{MemberCompat java.lang.IO}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`System`](../System/index.md) —— `in` / `out` / `err` 标准流
- `PrintStream` —— `System.out` 的实际类型（`java.io` 包的页面还没写）
