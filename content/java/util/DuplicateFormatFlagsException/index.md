---
title: DuplicateFormatFlagsException
compat: java.util.DuplicateFormatFlagsException
---

# DuplicateFormatFlagsException

**`DuplicateFormatFlagsException`** 是格式说明符中出现重复标志时抛出的非受检异常：同一个标志字符在格式说明符里写了不止一次。

## 描述

当格式说明符中提供了重复的标志时，抛出这个非受检（unchecked）异常。例如 `String.format("%--5d", 7)` 的标志部分连续写了两个 `-`，`Formatter` 解析格式说明符时就会抛出它。

```java
public class DuplicateFormatFlagsException extends java.util.IllegalFormatException
```

它继承自 `IllegalFormatException`，后者又继承 `IllegalArgumentException`（最终继承 `RuntimeException`），所以属于非受检异常，调用方不需要强制捕获或声明。它通常由 `Formatter` 在解析格式字符串时抛出，而不是由业务代码主动创建。需要区分不同的格式错误时，可以用 `catch (DuplicateFormatFlagsException e)` 精确捕获；想把格式化参数错误统一接住时，可以用 `IllegalFormatException` 或 `IllegalArgumentException`。

**标志集合。** 异常的构造器接收一个标志集合字符串，并通过 {{Jref java.util.DuplicateFormatFlagsException#getFlags}} 暴露它。`Formatter` 检测到重复时，传入的是重复的那个标志字符：例如连续写两个 `-` 时 `getFlags()` 得到 `"-"`，连续写两个 `0` 时得到 `"0"`。直接构造异常时可以传入任意非 `null` 字符串作为标志集合。

**null 参数。** 除非另有说明，向本类的任何方法或构造器传入 `null` 参数都会导致抛出 `NullPointerException`；具体到本类，构造器会拒绝 `null` 标志集合，而 `getFlags`、`getMessage` 不接收参数。

### 成员职责

- 构造：`DuplicateFormatFlagsException(...)` 保存包含重复标志的集合，传入 `null` 时抛 `NullPointerException`。
- 读取标志：{{Jref java.util.DuplicateFormatFlagsException#getFlags}} 返回保存的标志集合。
- 异常消息：{{Jref java.util.DuplicateFormatFlagsException#getMessage}} 返回形如 `Flags = '<flags>'` 的说明文本。

## 示例

**Formatter 遇到重复标志时抛出**

<!-- doctest java/util/DuplicateFormatFlagsException/DuplicateFormatFlagsExceptionJob092.java#DuplicateFormatFlagsException-class-overview -->
```java
try {
    String.format("%--5d", 7);
} catch (DuplicateFormatFlagsException e) {
    System.out.println("异常类型: " + e.getClass().getName());
// => 异常类型: java.util.DuplicateFormatFlagsException
    System.out.println("getFlags() = " + e.getFlags());
// => getFlags() = -
    System.out.println("getMessage() = " + e.getMessage());
// => getMessage() = Flags = '-'
    System.out.println("是 IllegalFormatException: " + (e instanceof IllegalFormatException));
// => 是 IllegalFormatException: true
    System.out.println("是 IllegalArgumentException: " + (e instanceof IllegalArgumentException));
// => 是 IllegalArgumentException: true
}
```
<!-- /doctest -->

{{Members java.util.DuplicateFormatFlagsException}}

## 版本兼容性

{{Compat java.util.DuplicateFormatFlagsException}}

{{MemberCompat java.util.DuplicateFormatFlagsException}}

## 参见

- {{Jref java.util.DuplicateFormatFlagsException#DuplicateFormatFlagsException}}：构造器
- {{Jref java.util.DuplicateFormatFlagsException#getFlags}}：读取包含重复标志的集合
- {{Jref java.util.DuplicateFormatFlagsException#getMessage}}：异常的说明消息
- [`Formatter`](../Formatter/index.md)：解析格式说明符并抛出本异常
- [`IllegalFormatException`](../IllegalFormatException/index.md)：本异常的父类
- [`java.util`](../index.md)：本包全部类型
