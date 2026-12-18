---
title: setIn()
compat: java.lang.System#setIn
---

# setIn()

```java
public static void setIn(java.io.InputStream inputStream)
```

## 描述

`System` 的 **`setIn`** 把虚拟机的“标准”输入流 `System.in` 替换成指定的 `InputStream`。之后所有从 `System.in` 读取的代码都会改从新流读取，常用于把测试数据喂给依赖标准输入的代码。

重定向是**全局状态**：它改的是 `System.in` 指向的流，进程里任何读取 `System.in` 的代码都会受影响。替换前后最好保存原流，用完及时恢复。如果安装了安全管理器，调用前会先以 `RuntimePermission("setIO")` 检查权限。

## 参数

<dl class="api-list">
<dt><code>inputStream</code></dt>
<dd>新的标准输入流。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许 `RuntimePermission("setIO")` | `SecurityException` |

## 示例

**用字节数组流替换标准输入**

<!-- doctest java/lang/System/SystemJob039.java#setIn-basic -->
```java
InputStream originalIn = System.in;
System.setIn(new ByteArrayInputStream("hello from setIn\nsecond line\n".getBytes("UTF-8")));
BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
String firstLine = reader.readLine();
String secondLine = reader.readLine();
System.setIn(originalIn);
System.out.println("替换输入流读到的第一行 -> " + firstLine);
// => 替换输入流读到的第一行 -> hello from setIn
System.out.println("替换输入流读到的第二行 -> " + secondLine);
// => 替换输入流读到的第二行 -> second line
System.out.println("恢复后 System.in 是原来的流 -> " + (System.in == originalIn));
// => 恢复后 System.in 是原来的流 -> true
```
<!-- /doctest -->

`System.in` 被替换成装有固定文本的 `ByteArrayInputStream`，所以两次 `readLine()` 读到的正是预先写入的两行；恢复后 `System.in` 又是原来的输入流。

## 版本兼容性

{{Compat java.lang.System#setIn}}

## 参见

- {{Jref java.lang.System#in}}：标准输入流本身
- {{Jref java.lang.System#setOut}}：重定向标准输出流
- {{Jref java.lang.System#setErr}}：重定向标准错误输出流
- [`System`](../index.md)：这个类型的全部成员
