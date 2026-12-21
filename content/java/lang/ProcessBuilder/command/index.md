---
title: command()
compat: java.lang.ProcessBuilder#command
---

# command()

```java
public List<String> command()
public ProcessBuilder command(java.util.List<java.lang.String> command)
public ProcessBuilder command(String[] command)
```

## 描述

读取或设置该 `ProcessBuilder` 的操作系统程序及其参数。无参重载返回内部的命令列表，另外两个重载接收 `List` 和 `String...` 用来替换命令，并返回 builder 本身。

命令是一个字符串列表，第一个元素是外部程序文件，其余元素是它的参数。命令是否合法取决于具体的操作系统，这几个方法都不会去检查：至少要等到 `start()` 时才验证命令是非空且不含 `null` 元素。

注意列表的持有方式：

- 无参 `command()` 返回的**不是副本**，后续对返回列表的修改会反映到 builder 的状态中；
- `command(List)` **不复制**传入的列表，后续对传入列表的修改同样会反映到 builder 中；
- `command(String...)` 是便利形式，把数组中的字符串按原顺序放进 builder 自己的列表，之后修改数组不会影响 builder。

## 参数

<dl class="api-list">
<dt><code>command</code></dt>
<dd>包含程序及其参数的列表（<code>List</code> 重载），或包含程序及其参数的字符串数组（<code>String...</code> 重载）。</dd>
</dl>

## 返回值

方法有三个重载，返回值有两种形态：

- `command()`：返回 `List<String>`，即该 builder 当前的程序和参数列表。返回的是内部列表本身，不是副本。
- `command(List)` 与 `command(String...)`：返回这个 `ProcessBuilder` 对象本身（`this`），便于链式调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `command(List)` 的参数为 `null` | `NullPointerException` |

## 示例

**读取命令列表，修改返回的列表会写回 builder**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#command-get -->
```java
ProcessBuilder commandBuilder = new ProcessBuilder("/bin/echo", "one");
List<String> exposed = commandBuilder.command();
System.out.println("command() -> " + exposed);
// => command() -> [/bin/echo, one]
exposed.add("two");
System.out.println("返回的列表不是副本，修改后 command() 变为 -> " + commandBuilder.command());
// => 返回的列表不是副本，修改后 command() 变为 -> [/bin/echo, one, two]
```
<!-- /doctest -->

**设置命令：List 重载与可变参数重载**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#command-set -->
```java
ProcessBuilder setBuilder = new ProcessBuilder("/bin/echo", "one");
ProcessBuilder returnedBuilder = setBuilder.command(Arrays.asList("/bin/pwd"));
System.out.println("command(List) 返回 builder 本身 -> " + (returnedBuilder == setBuilder));
// => command(List) 返回 builder 本身 -> true
System.out.println("设置后的 command() -> " + setBuilder.command());
// => 设置后的 command() -> [/bin/pwd]
setBuilder.command("echo", "x", "y");
System.out.println("command(String...) 设置后的 command() -> " + setBuilder.command());
// => command(String...) 设置后的 command() -> [echo, x, y]
try {
    setBuilder.command((List<String>) null);
} catch (NullPointerException e) {
    System.out.println("command(List) 传 null -> " + e.getClass().getSimpleName());
// => command(List) 传 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#command, java.lang.ProcessBuilder#command-List, java.lang.ProcessBuilder#command-String}}

## 参见

- [`ProcessBuilder(...)`](../constructors/) —— 在构造时就指定命令
- {{Jref java.lang.ProcessBuilder#directory}} —— 工作目录
- {{Jref java.lang.ProcessBuilder#environment}} —— 进程环境
- {{Jref java.lang.ProcessBuilder#start}} —— 启动进程时才会校验命令
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
