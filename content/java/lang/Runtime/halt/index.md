---
title: halt()
compat: java.lang.Runtime#halt
---

# halt()

```java
public void halt(int status)
```

## 描述

`Runtime` 的 **`halt(int)`** 强行终止当前运行的 Java 虚拟机，**永远不会正常返回**。

这个方法必须极其谨慎地使用。与 {{Jref java.lang.Runtime#exit}} 不同，`halt` **不会启动关闭钩子**，也**不会运行**尚未执行的 finalizer（即使启用了退出时终结）。如果关闭序列已经开始，`halt` 也不会等待正在运行的钩子或 finalizer 完成。

## 参数

<dl class="api-list">
<dt><code>status</code></dt>
<dd>终止状态码。按约定，非零状态码表示异常终止。如果已经调用过 <code>exit</code>（或 <code>System.exit</code>），这个状态码会覆盖传给 <code>exit</code> 的状态码。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkExit` 方法不允许以指定状态码退出 | `SecurityException` |

## 示例

**在子进程中观察 halt 跳过关闭钩子**

子进程先注册了关闭钩子，再调用 `halt(5)`。与 `exit` 的示例对照：输出里**没有**钩子打印的那一行，进程退出码是 `5`。

<!-- doctest java/lang/Runtime/RuntimeJob056.java#halt-child -->
```java
Process haltChild = new ProcessBuilder(
        System.getProperty("java.home") + "/bin/java",
        "-Dfile.encoding=UTF-8",
        "-cp", System.getProperty("java.class.path"),
        "RuntimeJob056$HaltChild", "5")
        .redirectErrorStream(true).start();
printChild(haltChild);

// => 子进程输出 -> 即将调用 halt(5)
// => 子进程退出码 -> 5
```
<!-- /doctest -->

**安全管理器拒绝停机**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#halt-security -->
```java
Runtime haltRuntime = Runtime.getRuntime();
BlockingSecurityManager haltManager = new BlockingSecurityManager();
System.setSecurityManager(haltManager);
try {
    haltRuntime.halt(9);
} catch (SecurityException e) {
    System.out.println("安全管理器拒绝 halt(9) -> " + e.getMessage());
// => 安全管理器拒绝 halt(9) -> checkExit 拒绝退出: 9
} finally {
    System.setSecurityManager(null);
}
System.out.println("checkExit 收到的状态码 -> " + haltManager.lastExitStatus);
// => checkExit 收到的状态码 -> 9
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#halt}}

## 参见

- {{Jref java.lang.Runtime#exit}}：启动关闭序列并执行钩子
- {{Jref java.lang.Runtime#addShutdownHook}}：注册关闭钩子
- {{Jref java.lang.Runtime#removeShutdownHook}}：注销关闭钩子
