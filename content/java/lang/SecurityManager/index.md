---
title: SecurityManager
compat: java.lang.SecurityManager
---

# SecurityManager

**`SecurityManager`** 是 Java 平台早期的全局安全策略入口：它让应用在执行可能有风险或敏感的操作之前，判断当前操作是什么、发起操作的安全上下文是否允许它，从而决定放行还是拒绝。现代 JDK 已把这个类型标记为废弃，新代码不应再依赖全局安全管理器来做安全隔离。

## 描述

安全管理器是一个允许应用实现安全策略的类。它让应用在执行某个可能不安全或敏感的操作之前，判断这个操作是什么，以及尝试执行它的安全上下文是否允许执行该操作；应用可以允许或拒绝该操作。

`SecurityManager` 里有一大批名字以 `check` 开头的方法。Java 类库在执行某些可能敏感的操作前会调用它们，典型写法是：

```java
SecurityManager security = System.getSecurityManager();
if (security != null) {
    security.checkXXX(argument, ...);
}
```

安全管理器借此有机会通过抛异常阻止操作完成：允许操作时 `check` 方法静默返回，不允许时抛出 `SecurityException`。唯一的例外是 `checkTopLevelWindow`，它返回 `boolean` 而不是抛异常。

当前安装的安全管理器由 `System.setSecurityManager` 设置，通过 `System.getSecurityManager` 获取。特殊方法 `checkPermission(Permission)` 决定某个权限请求应被授予还是拒绝，默认实现调用：

```java
AccessController.checkPermission(perm);
```

请求被允许时 `checkPermission` 静默返回，被拒绝时抛出 `SecurityException`。除它之外，其余各个 `check` 方法的默认实现都是构造对应的权限对象，再调用 `checkPermission` 来判断调用线程是否有权执行该操作。

```java
public class SecurityManager
```

### 当前线程与指定的安全上下文

单参数的 `checkPermission(Permission)` 始终在当前执行线程的上下文中做安全检查。有时检查需要基于**另一个**上下文的视角来做（例如从工作线程里检查某个已保存的上下文）：`getSecurityContext()` 返回当前调用上下文的「快照」（默认实现返回一个 `AccessControlContext` 对象），再把快照传给带 `context` 参数的 `checkPermission(Permission, Object)`，即可按该上下文而不是当前线程做判定，例如：

```java
Object context = sm.getSecurityContext();
sm.checkPermission(permission, context);
```

带上下文的检查要求 `context` 确实是 `AccessControlContext` 的实例，否则直接抛出 `SecurityException`。`checkConnect(String, int, Object)` 与 `checkRead(String, Object)` 也遵循同一约定。

### 权限的分类与命名

权限分为这些类别：File、Socket、Net、Security、Runtime、Property、AWT、Reflect 与 Serializable，对应管理它们的类分别是 `java.io.FilePermission`、`java.net.SocketPermission`、`java.net.NetPermission`、`java.security.SecurityPermission`、`java.lang.RuntimePermission`、`java.util.PropertyPermission`、`java.awt.AWTPermission`、`java.lang.reflect.ReflectPermission` 和 `java.io.SerializablePermission`。

除前两个（`FilePermission` 与 `SocketPermission`）之外，其余都是 `java.security.BasicPermission` 的子类，而 `BasicPermission` 本身是权限顶层抽象类 `java.security.Permission` 的子类。`BasicPermission` 定义了所有「用名字表达」的权限所需的功能，名字遵循层级属性命名约定（例如 `"exitVM"`、`"setFactory"`、`"queuePrintJob"`）；名字末尾可以跟一个 `*`（在 `.` 之后或单独出现）表示通配匹配，例如 `"a.*"` 或 `"*"` 合法，`"*a"` 或 `"a*b"` 不合法。

`FilePermission` 和 `SocketPermission` 的名字语法比 `BasicPermission` 更复杂，因此直接继承 `Permission`：例如 `FilePermission` 的名字是文件（或目录）的路径名。某些权限类还带有「动作列表」，说明对目标允许动作集合，例如 `FilePermission` 的动作列表（如 `"read, write"`）指定对指定文件（或目录中的文件）授予哪些动作。另一些权限是「具名权限」：只有名字、没有动作列表，要么拥有这个名字的权限，要么没有。

此外还有 `java.security.AllPermission`，它蕴含所有权限，用于简化系统管理员需要执行多种（甚至全部）任务时的工作。

`SecurityManager` 的文档里还提供了两张有用的表：一张列出各个 `check` 方法及其默认实现要求的权限，另一张列出所有需要权限的方法各自要求什么权限；具体迁移指导见 Java 平台的安全文档。

### 编写自定义安全管理器的约定

绝大多数 `check*` 方法的文档都给出了同样的覆写约定：如果覆写了某个方法，应在原本要抛异常的位置调用 `super.checkXxx(...)`，让默认的权限检查仍然生效。有几个例外值得注意：

- `checkAccess(Thread)` 与 `checkAccess(ThreadGroup)` 的覆写方法还应额外检查调用线程是否拥有 `RuntimePermission("modifyThread")` / `RuntimePermission("modifyThreadGroup")`，若有则静默返回，以保证平台自身能操作任意线程；同时应在覆写方法的第一条语句调用 `super.checkAccess`。
- `checkPackageAccess` 与 `checkPackageDefinition` 的覆写方法应在第一行调用对应的 `super` 方法。
- `checkMemberAccess` 则**不能**调用 `super.checkMemberAccess`：默认实现依赖「被检查的调用方位于栈深度 4」这一约定，覆写时应直接调用 `checkPermission`。

在实际使用中，现代 JDK 已废弃 `SecurityManager`，部分版本中安装它会被直接拒绝；需要隔离不可信代码时，应优先使用进程隔离、模块或容器等机制，而不是依赖全局安全管理器。

## 示例

继承 `SecurityManager` 并覆写 `checkPermission` 实现自定义策略：允许读取文件，拒绝删除文件。

<!-- doctest java/lang/SecurityManager/SecurityManagerBasics.java#class-custom-policy -->
```java
SecurityManager policy = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        if (permission instanceof FilePermission && permission.getActions().contains("delete")) {
            throw new SecurityException("禁止删除：" + permission.getName());
        }
        System.out.println("允许 -> " + permission);
// => 允许 -> ("java.io.FilePermission" "notes.txt" "read")
    }
};
policy.checkRead("notes.txt");
try {
    policy.checkDelete("notes.txt");
} catch (SecurityException ex) {
    System.out.println("被拒绝 -> " + ex.getMessage());
// => 被拒绝 -> 禁止删除：notes.txt
}
System.out.println("当前线程所属线程组 -> " + policy.getThreadGroup().getName());
// => 当前线程所属线程组 -> main
System.out.println("getSecurityContext() -> " + policy.getSecurityContext().getClass().getName());
// => getSecurityContext() -> java.security.AccessControlContext
System.out.println("当前安装的 SecurityManager -> " + System.getSecurityManager());
// => 当前安装的 SecurityManager -> null
```
<!-- /doctest -->

{{Members java.lang.SecurityManager}}

## 版本兼容性

{{Compat java.lang.SecurityManager}}

{{MemberCompat java.lang.SecurityManager}}

## 参见

- [`java.lang`](../index.md)：本包全部类型
- {{Jref java.lang.System#getSecurityManager}}：获取当前安装的安全管理器
- {{Jref java.lang.System#setSecurityManager}}：安装或卸载安全管理器
- [`SecurityException`](../SecurityException/index.md)：拒绝操作时抛出的异常
- [`ThreadGroup`](../ThreadGroup/index.md)：其方法会通过 `checkAccess` 请求线程组修改权限
