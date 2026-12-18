---
title: getLocalizedOutputStream()
compat: java.lang.Runtime#getLocalizedOutputStream
---

# getLocalizedOutputStream()

```java
public OutputStream getLocalizedOutputStream(java.io.OutputStream outputStream)
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Runtime` 的 **`getLocalizedOutputStream(OutputStream)`** 创建一个本地化的输出流：把 Unicode 字符写入流时，自动转换为本地字符集。

该方法接受一个 `OutputStream`，返回一个除了「本地化」之外与原参数完全等价的 `OutputStream`。如果传入的已经是本地化流，则可能直接返回它。

本方法**已废弃**，本质上只是把参数原样返回；如今把 Unicode 字符流转成本地编码的字节流的推荐做法是使用 `OutputStreamWriter`、`BufferedWriter` 和 `PrintWriter`。

## 参数

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>要本地化的输出流。</dd>
</dl>

## 返回值

返回一个本地化的输出流。当前实现直接返回传入的 `outputStream` 本身，因此返回对象与参数是同一个实例（`==` 成立）。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#getLocalizedOutputStream-basic -->
```java
OutputStream originalOut = new ByteArrayOutputStream();
OutputStream localizedOut = Runtime.getRuntime().getLocalizedOutputStream(originalOut);
System.out.println("返回的就是原流（身份相同） -> " + (localizedOut == originalOut));
// => 返回的就是原流（身份相同） -> true
localizedOut.write('A');
System.out.println("写入后原缓冲区内容 -> " + originalOut.toString());
// => 写入后原缓冲区内容 -> A
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#getLocalizedOutputStream}}

## 参见

- {{Jref java.lang.Runtime#getLocalizedInputStream}}：对应的输入流版本
- `OutputStreamWriter`：推荐的字符流到字节流转换方式
- [`Runtime`](../index.md)：这个类型的全部成员
