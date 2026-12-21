---
title: directory()
compat: java.lang.ProcessBuilder#directory
---

# directory()

```java
public File directory()
public ProcessBuilder directory(java.io.File directory)
```

## 描述

读取或设置该 `ProcessBuilder` 的工作目录。之后通过这个对象的 `start()` 启动的子进程会把它作为工作目录。

工作目录可以是 `null`，表示使用**当前 Java 进程**的工作目录作为子进程的工作目录，通常就是系统属性 `user.dir` 指定的目录。新建的 builder 其工作目录初始值正是 `null`；调用 `directory(null)` 可以恢复为这个默认行为。

## 参数

<dl class="api-list">
<dt><code>directory</code></dt>
<dd>新的工作目录。可以为 <code>null</code>，表示使用当前进程的工作目录。</dd>
</dl>

## 返回值

- `directory()`：返回 `File`，即该 builder 当前的工作目录；可能为 `null`，表示使用当前进程的工作目录。
- `directory(File)`：返回这个 `ProcessBuilder` 对象本身（`this`）。

## 异常

工作目录是否存在等问题要等到 `start()` 时才检查，此时设置一个不存在的目录不会抛异常；启动时找不到该目录会抛 `IOException`（或其子类），详见 {{Jref java.lang.ProcessBuilder#start}}。

## 示例

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#directory-basic -->
```java
ProcessBuilder dirBuilder = new ProcessBuilder("/bin/pwd");
System.out.println("初始 directory() 为 null -> " + (dirBuilder.directory() == null));
// => 初始 directory() 为 null -> true
File root = new File("/");
ProcessBuilder dirReturned = dirBuilder.directory(root);
System.out.println("directory(File) 返回 builder 本身 -> " + (dirReturned == dirBuilder));
// => directory(File) 返回 builder 本身 -> true
System.out.println("directory() 返回传入的 File 本身 -> " + (dirBuilder.directory() == root));
// => directory() 返回传入的 File 本身 -> true
Process pwdProcess = dirBuilder.start();
System.out.println("子进程工作目录 -> " + readOutput(pwdProcess));
// => 子进程工作目录 -> /
System.out.println("退出码 -> " + pwdProcess.waitFor());
// => 退出码 -> 0
dirBuilder.directory(null);
System.out.println("传 null 恢复为当前进程工作目录 -> " + (dirBuilder.directory() == null));
// => 传 null 恢复为当前进程工作目录 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#directory, java.lang.ProcessBuilder#directory-File}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 要执行的程序与参数
- {{Jref java.lang.ProcessBuilder#start}} —— 启动子进程并应用此工作目录
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
