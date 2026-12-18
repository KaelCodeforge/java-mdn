---
title: RuntimePermission
compat: java.lang.RuntimePermission
---

# RuntimePermission

**`RuntimePermission`** 表示运行时权限：它包含一个名字（target name）而没有动作列表（actions），要么拥有该名字的权限，要么没有，供安全管理器检查类加载器、线程、系统流、环境变量等运行时操作。

```java
public final class RuntimePermission extends java.security.BasicPermission
```

## 描述

这个类用于运行时权限。一个 `RuntimePermission` 包含一个名字（也称为「目标名」，target name），但**没有动作列表**；你或者拥有这个具名权限，或者没有。

目标名就是运行时权限的名称。命名约定遵循分层的属性命名约定。此外，星号 `*` 可以出现在名字末尾、跟在 `.` 之后，或者单独出现，以表示通配符匹配。例如：`"loadLibrary.*"` 和 `"*"` 表示通配符匹配，而 `"*loadLibrary"` 和 `"a*b"` 不表示通配符匹配。

**通配符规则。** 从 `java.security.BasicPermission` 的语义看：

- `"a.b.*"` 可以蕴含 `"a.b.c"`，但不蕴含 `"a.b"` 本身。
- `"*"` 蕴含任意名字。
- 以 `*` 开头或 `*` 位于中间的名字只是普通字符串，不具通配语义。
- 特殊约定：`"exitVM"` 与 `"exitVM.*"` 等价。

下表列出所有可能的 `RuntimePermission` 目标名，并说明每个权限允许什么，以及把它授予代码时有哪些风险。

| 目标名 | 允许的操作 | 授予该权限的风险 |
|---|---|---|
| `createClassLoader` | 创建类加载器 | 极其危险。恶意应用可以实例化自己的类加载器，把恶意类加载进系统；这些新加载的类可以被放进任意保护域，从而自动获得该域的全部权限。 |
| `getClassLoader` | 获取类加载器（例如调用者所在类的类加载器） | 攻击者可借此拿到某个类的类加载器，进而加载该类加载器能访问的其它类，而这些类通常本不应被其访问。 |
| `setContextClassLoader` | 设置线程使用的上下文类加载器 | 上下文类加载器供系统代码和扩展在系统类加载器找不到资源时使用；获权后可更改某个线程（包括系统线程）使用的上下文类加载器。 |
| `enableContextClassLoaderOverride` | 子类实现线程上下文类加载器相关方法 | 同上；获权后 `Thread` 的子类可以覆写获取或设置线程上下文类加载器的方法。 |
| `closeClassLoader` | 关闭 `ClassLoader` | 获权后可关闭其持有引用的任意 `URLClassLoader`。 |
| `setSecurityManager` | 设置安全管理器（可能替换现有安全管理器） | 安全管理器用于实现安全策略；获权后可安装另一个限制更少的安全管理器，从而绕过原安全管理器本应执行的检查。 |
| `createSecurityManager` | 创建新的安全管理器 | 可获得访问受保护的敏感方法的能力，这些方法可能泄露其它类或执行栈的信息。 |
| `getenv.{variable name}` | 读取指定环境变量的值 | 可读取或判断某个环境变量是否存在；若变量含有机密数据则很危险。 |
| `exitVM.{exit status}` | 以指定退出状态终止虚拟机 | 攻击者可借此发起拒绝服务攻击。注意：应用类路径加载的所有代码默认自动拥有 `exitVM.*` 权限，因此应用可以自行终止；`exitVM` 等价于 `exitVM.*`。 |
| `shutdownHooks` | 注册和取消虚拟机关闭钩子 | 攻击者可注册恶意的关闭钩子，干扰虚拟机的正常关闭。 |
| `setFactory` | 设置 `ServerSocket` 或 `Socket` 使用的套接字工厂，或 `URL` 使用的流处理器工厂 | 可替换套接字、服务器套接字、流处理器或 RMI 套接字工厂的实现，攻击者可设置错误实现来扰乱数据流。 |
| `setIO` | 设置 `System.out`、`System.in` 和 `System.err` | 可更改标准系统流。攻击者可替换 `System.in` 来监听窃取用户输入，或把 `System.err` 设为「null」输出流以隐藏错误信息。 |
| `modifyThread` | 修改线程，例如调用 `Thread` 的 `interrupt`、`stop`、`suspend`、`resume`、`setDaemon`、`setPriority`、`setName` 和 `setUncaughtExceptionHandler` 方法 | 攻击者可修改系统中任意线程的行为。 |
| `stopThread` | 通过 `Thread.stop` 方法停止线程 | 在已获得访问该线程权限的前提下可以停止系统中的任意线程；这会杀死现有线程从而破坏系统。 |
| `modifyThreadGroup` | 修改线程组，例如调用 `ThreadGroup` 的 `destroy`、`getParent`、`resume`、`setDaemon`、`setMaxPriority`、`stop` 和 `suspend` 方法 | 攻击者可创建线程组并设置其运行优先级。 |
| `getProtectionDomain` | 获取类的 `ProtectionDomain` | 可获取某个代码源的策略信息；虽不直接危及系统安全，但会向攻击者泄露本地文件名等额外信息，便于其更精准地攻击。 |
| `getFileSystemAttributes` | 获取文件系统属性 | 可获取磁盘使用量、可用空间等信息；可能泄露系统硬件配置以及调用者的文件写入权限。 |
| `readFileDescriptor` | 读取文件描述符 | 可读取该文件描述符关联的特定文件；若文件含机密数据则危险。 |
| `writeFileDescriptor` | 写入文件描述符 | 可向描述符关联的文件写入；恶意代码可能植入病毒，或至少填满磁盘。 |
| `loadLibrary.{library name}` | 动态链接指定的本地库 | 允许加载本地代码库很危险，因为 Java 安全架构并不设计用来防止本地代码层面的恶意行为。 |
| `accessClassInPackage.{package name}` | 当类加载器调用 `SecurityManager.checkPackageAccess` 时，通过其 `loadClass` 访问指定包 | 可访问通常无权访问的包中的类，恶意代码可能借此破坏系统安全。 |
| `defineClassInPackage.{package name}` | 当类加载器调用 `SecurityManager.checkPackageDefinition` 时，通过其 `defineClass` 在指定包中定义类 | 获权后可在特定包中定义类，恶意代码可能在 `java.security`、`java.lang` 等受信任的包中定义恶意类。 |
| `accessDeclaredMembers` | 访问类中声明的成员 | 可查询类的 public、protected、包访问和 private 字段与／或方法。虽然只能拿到名称，不能读写私有／受保护字段的数据，也不能调用私有方法，但恶意代码可利用这些信息攻击；此外它还能调用公共方法、访问公共字段，如果调用方平时因为无法把对象转成对应类型而做不到，这也会有危险。 |
| `queuePrintJob` | 发起打印作业请求 | 可能把敏感信息打印出来，或只是浪费纸张。 |
| `getStackTrace` | 获取另一个线程的栈轨迹信息 | 可监控线程执行，发现应用中的弱点。 |
| `setDefaultUncaughtExceptionHandler` | 设置线程因未捕获异常突然终止时使用的默认处理器 | 攻击者可注册恶意的未捕获异常处理器，干扰线程终止。 |
| `preferences` | 访问 `java.util.prefs.Preferences` 的用户或系统根实现，进而对首选项持久化存储做读取或更新 | 当运行代码的用户在操作系统层面有足够权限读写该存储时，该权限允许读写首选项存储。实际存储位置取决于平台，可能是传统文件系统目录或注册表。 |
| `usePolicy` | 授予此权限会禁用 Java Plug-In 的默认安全提示行为 | 详见 Java Plug-In 文档中关于 Applet 安全基础和 `usePolicy` 权限的说明。 |

**在代码里使用。** `RuntimePermission` 是不可继承的 `final` 类，继承自 `java.security.BasicPermission`（后者又继承自 `java.security.Permission`）。安全管理器（如 `SecurityManager.checkPermission`）在检查某项运行时操作时，会用相应的目标名构造或匹配 `RuntimePermission`。权限对象之间可以用 `implies` 判断蕴含关系，也可以放进 `PermissionCollection` 统一判断。

**构造对象。** 它有两个构造器：`RuntimePermission(String name)` 和 `RuntimePermission(String name, String actions)`；`actions` 当前未使用，应当传 `null`。`name` 为 `null` 时抛 `NullPointerException`，为空字符串时抛 `IllegalArgumentException`。详见 [`RuntimePermission(...)`](constructors/)。

## 示例

**构造与基本查询**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionBasics.java#construct-and-name -->
```java
RuntimePermission p = new RuntimePermission("exitVM.*");
System.out.println("getName() -> " + p.getName());
// => getName() -> exitVM.*
System.out.println("getActions() -> [" + p.getActions() + "]");
// => getActions() -> []
System.out.println("是 BasicPermission -> " + (p instanceof BasicPermission));
// => 是 BasicPermission -> true
System.out.println("是 Permission -> " + (p instanceof Permission));
// => 是 Permission -> true
System.out.println("implies(exitVM.0) -> " + p.implies(new RuntimePermission("exitVM.0")));
// => implies(exitVM.0) -> true
System.out.println("implies(setSecurityManager) -> "
        + p.implies(new RuntimePermission("setSecurityManager")));
// => implies(setSecurityManager) -> false
```
<!-- /doctest -->

**`exitVM` 与 `exitVM.*` 等价**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionBasics.java#exit-vm-equivalence -->
```java
RuntimePermission exitVM = new RuntimePermission("exitVM");
System.out.println("exitVM.implies(exitVM.1) -> "
        + exitVM.implies(new RuntimePermission("exitVM.1")));
// => exitVM.implies(exitVM.1) -> true
System.out.println("exitVM.implies(exitVM.*) -> "
        + exitVM.implies(new RuntimePermission("exitVM.*")));
// => exitVM.implies(exitVM.*) -> true
System.out.println("exitVM.*.implies(exitVM) -> "
        + new RuntimePermission("exitVM.*").implies(exitVM));
// => exitVM.*.implies(exitVM) -> true
```
<!-- /doctest -->

**通配符匹配规则**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionBasics.java#wildcard-rules -->
```java
RuntimePermission all = new RuntimePermission("*");
System.out.println("* implies setSecurityManager -> "
        + all.implies(new RuntimePermission("setSecurityManager")));
// => * implies setSecurityManager -> true
System.out.println("* implies loadLibrary.* -> "
        + all.implies(new RuntimePermission("loadLibrary.*")));
// => * implies loadLibrary.* -> true
RuntimePermission lib = new RuntimePermission("loadLibrary.*");
System.out.println("loadLibrary.* implies loadLibrary.net -> "
        + lib.implies(new RuntimePermission("loadLibrary.net")));
// => loadLibrary.* implies loadLibrary.net -> true
System.out.println("loadLibrary.* implies loadLibrary -> "
        + lib.implies(new RuntimePermission("loadLibrary")));
// => loadLibrary.* implies loadLibrary -> false
RuntimePermission noLeading = new RuntimePermission("*loadLibrary");
System.out.println("*loadLibrary implies loadLibrary -> "
        + noLeading.implies(new RuntimePermission("loadLibrary")));
// => *loadLibrary implies loadLibrary -> false
```
<!-- /doctest -->

**相等性与哈希**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionBasics.java#equals-and-hash -->
```java
RuntimePermission a = new RuntimePermission("setIO");
RuntimePermission b = new RuntimePermission("setIO", null);
System.out.println("同名 equals -> " + a.equals(b));
// => 同名 equals -> true
System.out.println("哈希相同 -> " + (a.hashCode() == b.hashCode()));
// => 哈希相同 -> true
System.out.println("不同名 equals -> " + a.equals(new RuntimePermission("modifyThread")));
// => 不同名 equals -> false
System.out.println("implies 自身 -> " + a.implies(new RuntimePermission("setIO")));
// => implies 自身 -> true
System.out.println("implies(null) -> " + a.implies(null));
// => implies(null) -> false
```
<!-- /doctest -->

**放入权限集合**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionBasics.java#permission-collection -->
```java
PermissionCollection perms = new Permissions();
perms.add(new RuntimePermission("setFactory"));
perms.add(new RuntimePermission("exitVM.*"));
System.out.println("集合 implies setFactory -> " + perms.implies(new RuntimePermission("setFactory")));
// => 集合 implies setFactory -> true
System.out.println("集合 implies exitVM.0 -> " + perms.implies(new RuntimePermission("exitVM.0")));
// => 集合 implies exitVM.0 -> true
System.out.println("集合 implies setIO -> " + perms.implies(new RuntimePermission("setIO")));
// => 集合 implies setIO -> false
```
<!-- /doctest -->

**非法名字**

<!-- doctest java/lang/RuntimePermission/RuntimePermissionBasics.java#invalid-names -->
```java
try {
    new RuntimePermission(null);
} catch (NullPointerException e) {
    System.out.println("name 为 null -> NullPointerException");
// => name 为 null -> NullPointerException
}
try {
    new RuntimePermission("");
} catch (IllegalArgumentException e) {
    System.out.println("name 为空串 -> IllegalArgumentException");
// => name 为空串 -> IllegalArgumentException
}
```
<!-- /doctest -->

{{Members java.lang.RuntimePermission}}

## 版本兼容性

{{Compat java.lang.RuntimePermission}}

{{MemberCompat java.lang.RuntimePermission}}

## 参见

- [`RuntimePermission(...)`](constructors/) —— 2 个构造器的用法与参数
- [`SecurityManager`](../SecurityManager/index.md) —— 检查权限的安全管理器
- {{Jref java.lang.SecurityManager#checkPermission}} —— 用权限对象做检查
- [`java.lang`](../index.md) —— 本包全部类型
