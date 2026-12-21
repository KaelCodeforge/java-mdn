---
title: exit()
compat: java.lang.Runtime#exit
---

# exit()

```java
public void exit(int status)
```

## 描述

`Runtime` 的 **`exit(int)`** 通过启动关闭序列来终止当前运行的 Java 虚拟机，**永远不会正常返回**。

参数 `status` 是状态码，按约定非零表示异常终止。虚拟机的关闭序列分两个阶段：

1. 第一阶段：按不确定的顺序启动所有已注册的关闭钩子（见 {{Jref java.lang.Runtime#addShutdownHook}}），让它们并发执行直到全部结束；
2. 第二阶段：如果启用了退出时终结，则运行所有尚未执行的 finalizer。

之后虚拟机调用 {{Jref java.lang.Runtime#halt}} 停机。如果在已经进入关闭序列之后再次调用本方法：正在运行钩子时会无限期阻塞；钩子已运行结束且启用了退出时终结时，若状态码非零则用该状态码停机，否则同样无限期阻塞。

`System.exit(int)` 是调用本方法的常规便捷方式。

## 参数

<dl class="api-list">
<dt><code>status</code></dt>
<dd>终止状态码。按约定，非零状态码表示异常终止。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkExit` 方法不允许以指定状态码退出 | `SecurityException` |

## 示例

**在子进程中观察关闭钩子与状态码**

`exit` 会真的结束 JVM，所以这里用子进程演示：子进程先注册关闭钩子，再调用 `exit(3)`。可以看到钩子被执行，并且进程退出码就是 `3`。

<!-- doctest java/lang/Runtime/RuntimeJob056.java#exit-child -->
```java
Process exitChild = new ProcessBuilder(
        System.getProperty("java.home") + "/bin/java",
        "-Dfile.encoding=UTF-8",
        "-cp", System.getProperty("java.class.path"),
        "RuntimeJob056$ExitChild", "3")
        .redirectErrorStream(true).start();
printChild(exitChild);

// => 子进程输出 -> 即将调用 exit(3) | shutdown hook 已执行
// => 子进程退出码 -> 3
```
<!-- /doctest -->

**安全管理器拒绝退出**

在当前进程里安装一个拒绝 `checkExit` 的安全管理器，`exit(0)` 就会被拦截并抛出 `SecurityException`，进程得以继续运行。

<!-- doctest java/lang/Runtime/RuntimeJob056.java#exit-security -->
```java
Runtime exitRuntime = Runtime.getRuntime();
BlockingSecurityManager exitManager = new BlockingSecurityManager();
System.setSecurityManager(exitManager);
try {
    exitRuntime.exit(0);
} catch (SecurityException e) {
    System.out.println("安全管理器拒绝 exit(0) -> " + e.getMessage());
// => 安全管理器拒绝 exit(0) -> checkExit 拒绝退出: 0
} finally {
    System.setSecurityManager(null);
}
System.out.println("checkExit 收到的状态码 -> " + exitManager.lastExitStatus);
// => checkExit 收到的状态码 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#exit}}

## 参见

- {{Jref java.lang.Runtime#halt}}：强行停机，不执行关闭钩子
- {{Jref java.lang.Runtime#addShutdownHook}}：注册退出前要执行的钩子
- {{Jref java.lang.Runtime#runFinalizersOnExit}}：已废弃，调用总是抛出 `UnsupportedOperationException`
