---
title: getLocalizedInputStream()
compat: java.lang.Runtime#getLocalizedInputStream
---

# getLocalizedInputStream()

```java
public InputStream getLocalizedInputStream(java.io.InputStream inputStream)
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Runtime` 的 **`getLocalizedInputStream(InputStream)`** 创建一个本地化的输入流：从流中按本地字符集读取字符时，自动从本地字符集转换为 Unicode。

该方法接受一个 `InputStream`，返回一个除了「本地化」之外与原参数完全等价的 `InputStream`。如果传入的已经是本地化流，则可能直接返回它。

本方法**已废弃**，本质上只是把参数原样返回；如今把本地编码的字节流转成 Unicode 字符流的推荐做法是使用 `InputStreamReader` 和 `BufferedReader`。

## 参数

<dl class="api-list">
<dt><code>inputStream</code></dt>
<dd>要本地化的输入流。</dd>
</dl>

## 返回值

返回一个本地化的输入流。当前实现直接返回传入的 `inputStream` 本身，因此返回对象与参数是同一个实例（`==` 成立）。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#getLocalizedInputStream-basic -->
```java
InputStream originalIn = new ByteArrayInputStream(new byte[] {65, 66, 67});
InputStream localized = Runtime.getRuntime().getLocalizedInputStream(originalIn);
System.out.println("返回的就是原流（身份相同） -> " + (localized == originalIn));
// => 返回的就是原流（身份相同） -> true
System.out.println("读取第一个字节 -> " + (char) localized.read());
// => 读取第一个字节 -> A
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#getLocalizedInputStream}}

## 参见

- {{Jref java.lang.Runtime#getLocalizedOutputStream}}：对应的输出流版本
- `InputStreamReader`：推荐的字节流到字符流转换方式
- [`Runtime`](../index.md)：这个类型的全部成员
