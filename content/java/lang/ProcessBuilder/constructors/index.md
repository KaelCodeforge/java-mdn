---
title: ProcessBuilder(...)
compat: java.lang.ProcessBuilder#constructors
---

# ProcessBuilder(...)

```java
public ProcessBuilder(java.util.List<java.lang.String> command)
public ProcessBuilder(String[] command)
```

## 描述

用指定的操作系统程序及其参数构造一个 `ProcessBuilder`。两个重载分别接收 `List<String>` 和可变参数 `String...`（签名块里写作 `String[]`），构造时都不会检查 `command` 是否是合法的操作系统命令。

两个重载的差异在于列表的持有方式：`List` 构造器**不复制**传入的列表，构造之后对该列表的修改会直接反映到 builder 的状态里；`String...` 构造器是便利形式，把数组里的字符串按原顺序逐个放进 builder 自己的列表中，因此后续修改原数组不会影响 builder。

## 参数

<dl class="api-list">
<dt><code>command</code></dt>
<dd>包含程序及其参数的列表（<code>List</code> 重载），或包含程序及其参数的字符串数组（<code>String...</code> 重载）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `List` 重载的参数为 `null`（`String...` 重载传入 `null` 数组同样抛出） | `NullPointerException` |

## 示例

**List 构造器共享传入列表**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#constructors-list -->
```java
List<String> commandList = new ArrayList<String>(Arrays.asList("/bin/echo", "first"));
ProcessBuilder listBuilder = new ProcessBuilder(commandList);
commandList.set(1, "second");
System.out.println("List 构造器不复制列表 -> " + listBuilder.command());
// => List 构造器不复制列表 -> [/bin/echo, second]
try {
    new ProcessBuilder((List<String>) null);
} catch (NullPointerException e) {
    System.out.println("List 构造器传 null -> " + e.getClass().getSimpleName());
// => List 构造器传 null -> NullPointerException
}
```
<!-- /doctest -->

**String... 构造器复制数组中的字符串**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#constructors-varargs -->
```java
String[] parts = {"/bin/echo", "alpha"};
ProcessBuilder varargsBuilder = new ProcessBuilder(parts);
parts[1] = "beta";
System.out.println("String... 构造器复制数组元素 -> " + varargsBuilder.command());
// => String... 构造器复制数组元素 -> [/bin/echo, alpha]
try {
    new ProcessBuilder((String[]) null);
} catch (NullPointerException e) {
    System.out.println("String... 构造器传 null 数组 -> " + e.getClass().getSimpleName());
// => String... 构造器传 null 数组 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#ProcessBuilder-List, java.lang.ProcessBuilder#ProcessBuilder-String}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 读取或替换命令列表
- {{Jref java.lang.ProcessBuilder#directory}} —— 设置工作目录
- {{Jref java.lang.ProcessBuilder#start}} —— 按这些属性启动进程
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
