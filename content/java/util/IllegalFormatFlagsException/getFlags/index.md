---
title: getFlags()
compat: java.util.IllegalFormatFlagsException#getFlags
---

# getFlags()

```java
public String getFlags()
```

## 描述

返回包含非法组合的那组格式标志。

返回值就是构造异常时传入的标志集合字符串，即格式说明符中导致冲突的那些标志字符；例如同时写 `'+'` 与空格得到 `"+ "`，同时写 `'-'` 与 `'0'` 得到 `"-0"`。

## 返回值

返回 `String`，内容为构造时传入的标志集合，不会是 `null`（构造器拒绝 `null`）。返回的是构造器保存的同一个字符串引用，不是副本；如果直接构造时传入空串，则返回空串。

## 示例

<!-- doctest java/util/IllegalFormatFlagsException/IllegalFormatFlagsBasics.java#getFlags -->
```java
String flags = "-0";
IllegalFormatFlagsException flagsEx = new IllegalFormatFlagsException(flags);
System.out.println("new(\"-0\").getFlags(): " + flagsEx.getFlags());
// => new("-0").getFlags(): -0
System.out.println("返回构造时传入的同一个字符串引用: " + (flagsEx.getFlags() == flags));
// => 返回构造时传入的同一个字符串引用: true
try {
    String.format("%-n");
} catch (IllegalFormatFlagsException ex) {
    System.out.println("真实异常的 getFlags(): " + ex.getFlags());
// => 真实异常的 getFlags(): -
}
```
<!-- /doctest -->

直接构造时原样返回传入的字符串（同一引用）；真实异常中，`%-n` 的 `getFlags()` 返回 `-`。

## 版本兼容性

{{Compat java.util.IllegalFormatFlagsException#getFlags}}

## 参见

- {{Jref java.util.IllegalFormatFlagsException#IllegalFormatFlagsException}} —— 标志集合的来源
- {{Jref java.util.IllegalFormatFlagsException#getMessage}} —— 标志集合在诊断消息中的呈现
- [`IllegalFormatFlagsException`](../index.md) —— 这个类型的全部成员
