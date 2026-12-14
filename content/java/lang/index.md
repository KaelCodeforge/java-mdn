---
title: java.lang
---

# java.lang

**`java.lang`** 是 Java 的语言核心包：语言本身绕不开的类型——`Object`、`String`、包装类、异常、线程——都在这里。它也是唯一**不用 `import`** 的包，编译器默认替你导入了 `java.lang.*`。

## 描述

`String s = "abc";`、`System.out.println(...)`、`Math.abs(-7)` 这些不写 import 就能编译，原因就在这里。JDK 9 起模块化，`java.lang` 属于 `java.base` 模块，任何 Java 程序都隐式依赖它。

本页列出**直接位于 `java.lang` 下的全部公开类型**：JDK 8 基线 97 个，加上 JDK 9 之后新增的 10 个，一共 107 个。每个类型名都链到自己的类页，页面骨架一致——不做"挑几个代表"式的介绍。

范围说明：`java.lang.annotation`、`java.lang.reflect`、`java.lang.invoke`、`java.lang.ref`、`java.lang.management`、`java.lang.constant`、`java.lang.foreign`、`java.lang.runtime` 都是 `java.lang` 的**子包**，各算一个包，不在本页范围内。

一个常见的误会：`StringBuilder`、`StringBuffer` 在 `java.lang` 里，不在 `java.util`；而 `Arrays`、`Collections`、`Objects` 这些"工具类"反而在 `java.util`。包的划分看"谁用它"而不是"它做什么"——`StringBuilder` 是字符串类型的一员，`Arrays` 是集合工具箱的一格。

## 类型清单

### 根基：对象、类型与元信息

| 类型 | 说明 |
|---|---|
| [`Object`](./Object/index.md) | 所有类的根，定义 `equals`、`hashCode`、`toString`、`getClass`、`clone` |
| [`Class`](./Class/index.md) | 运行期的类型对象，反射的入口：`getName`、`getMethods`、`getConstructor` |
| [`Package`](./Package/index.md) | 包的元信息：名称、版本、是否密封 |
| [`Enum`](./Enum/index.md) | 所有枚举的父类，提供 `name`、`ordinal`、`compareTo` |
| [`Void`](./Void/index.md) | "无返回值"的占位类型，`Void.TYPE == void.class` |
| [`ClassLoader`](./ClassLoader/index.md) | 类加载器，双亲委派模型的实现者 |
| [`ClassValue`](./ClassValue/index.md) | 按 `Class` 缓存一份计算值的弱引用映射，给框架做元数据缓存 |

### 字符串与字符序列

| 类型 | 说明 |
|---|---|
| [`String`](./String/index.md) | 不可变字符序列，所有字符串字面量的类型 |
| [`StringBuilder`](./StringBuilder/index.md) | 可变字符序列，非线程安全，拼接的首选 |
| [`StringBuffer`](./StringBuffer/index.md) | 可变字符序列，方法带 `synchronized`，老代码用得多 |
| [`CharSequence`](./CharSequence/index.md) | 字符序列的只读接口，`String`、`StringBuilder`、`CharBuffer` 都实现它 |
| [`Appendable`](./Appendable/index.md) | 能往里追加字符的接口，`StringBuilder`、`Writer` 实现它 |
| [`Readable`](./Readable/index.md) | 能往外读字符的接口，`read(CharBuffer)`，`Reader`、`Scanner` 实现它 |

### 基本类型的包装类

| 类型 | 说明 |
|---|---|
| [`Number`](./Number/index.md) | 数值包装类的父类，提供 `intValue`、`longValue`、`doubleValue` |
| [`Boolean`](./Boolean/index.md) | `boolean` 的包装类，`TRUE`/`FALSE` 常量与 `parseBoolean` |
| [`Byte`](./Byte/index.md) | `byte` 的包装类，`MIN_VALUE`/`MAX_VALUE` 与 `parseByte` |
| [`Short`](./Short/index.md) | `short` 的包装类，提供与 `Integer` 同构的解析和转换方法 |
| [`Character`](./Character/index.md) | `char` 的包装类，`isDigit`、`isLetter`、`toUpperCase` 等字符判定 |
| [`Integer`](./Integer/index.md) | `int` 的包装类，`parseInt`、`toBinaryString`，缓存 `-128~127` |
| [`Long`](./Long/index.md) | `long` 的包装类，`parseLong`、`toHexString`、`compare` |
| [`Float`](./Float/index.md) | `float` 的包装类，`parseFloat` 与 `isNaN`、`isInfinite` |
| [`Double`](./Double/index.md) | `double` 的包装类，字符串转小数的主力 `parseDouble` |

### 数学

| 类型 | 说明 |
|---|---|
| [`Math`](./Math/index.md) | 静态数学函数与常量，`abs`、`max`、`pow`、`sqrt`、`round`、`random` |
| [`StrictMath`](./StrictMath/index.md) | 接口与 `Math` 相同，但用 fdlibm 保证跨平台逐位一致 |

### 运行时、线程与系统

| 类型 | 说明 |
|---|---|
| [`System`](./System/index.md) | 标准输入输出、系统属性、`arraycopy`、`nanoTime`、`exit` |
| [`Runtime`](./Runtime/index.md) | 当前 JVM 的句柄：内存、GC、退出、执行外部命令 |
| [`RuntimePermission`](./RuntimePermission/index.md) | 安全管理器检查的运行时权限，如 `exitVM`、`setSecurityManager` |
| [`SecurityManager`](./SecurityManager/index.md) | 沙箱入口，JDK 17 起废弃，新代码不应再依赖 |
| [`Process`](./Process/index.md) | 外部进程的句柄，`waitFor`、`getInputStream`、`destroy` |
| [`ProcessBuilder`](./ProcessBuilder/index.md) | 启动外部进程，可改环境变量、工作目录、错误重定向 |
| [`Thread`](./Thread/index.md) | 线程本体，`start`、`join`、`interrupt`、状态机与优先级 |
| [`ThreadGroup`](./ThreadGroup/index.md) | 线程分组，已不再推荐使用 |
| [`ThreadLocal`](./ThreadLocal/index.md) | 每线程独立的变量副本，连接池、格式化器常用 |
| [`InheritableThreadLocal`](./InheritableThreadLocal/index.md) | 可被子线程继承初值的 `ThreadLocal` |
| [`StackTraceElement`](./StackTraceElement/index.md) | 一个栈帧：类名、方法名、文件名、行号 |
| [`Compiler`](./Compiler/index.md) | 早期预留的 JIT 钩子，一直没有实现，已废弃 |

### 接口与标记：语言特性靠它们落地

| 类型 | 说明 |
|---|---|
| [`AutoCloseable`](./AutoCloseable/index.md) | try-with-resources 的协议，实现 `close()` 即可自动关闭 |
| [`Cloneable`](./Cloneable/index.md) | 标记接口，不实现它调 `Object.clone` 会抛 `CloneNotSupportedException` |
| [`Comparable`](./Comparable/index.md) | 自然顺序：`compareTo`，`Arrays.sort`、`TreeMap` 的默认依据 |
| [`Iterable`](./Iterable/index.md) | for-each 的来源，提供 `iterator()` |
| [`Runnable`](./Runnable/index.md) | 无返回值任务，`run()`，`Thread` 和线程池都接收它 |

### 错误与异常

#### Throwable 的四个主干

| 类型 | 说明 |
|---|---|
| [`Throwable`](./Throwable/index.md) | 所有可抛出对象的根：`getMessage`、`getCause`、`printStackTrace` |
| [`Error`](./Error/index.md) | 程序不该去捕获的严重问题，通常意味着环境已经坏了 |
| [`Exception`](./Exception/index.md) | 受检异常的根，`catch` 之外必须声明 `throws` |
| [`RuntimeException`](./RuntimeException/index.md) | 运行时异常的根，编译器不强制处理 |

#### Error：虚拟机、链接与断言

| 类型 | 说明 |
|---|---|
| [`VirtualMachineError`](./VirtualMachineError/index.md) | JVM 自身出问题的父类（下面四个都继承它） |
| [`OutOfMemoryError`](./OutOfMemoryError/index.md) | 内存耗尽，`-Xmx` 撞顶或内存泄漏 |
| [`StackOverflowError`](./StackOverflowError/index.md) | 栈深度超限，递归没收住 |
| [`InternalError`](./InternalError/index.md) | JVM 内部断言失败，基本只在 JVM bug 里见到 |
| [`UnknownError`](./UnknownError/index.md) | 虚拟机抛出了无法映射的异常 |
| [`LinkageError`](./LinkageError/index.md) | 类链接失败的父类（下面十四个都继承它） |
| [`BootstrapMethodError`](./BootstrapMethodError/index.md) | `invokedynamic` 的启动方法解析或执行失败 |
| [`ClassCircularityError`](./ClassCircularityError/index.md) | 类继承或接口实现出现循环 |
| [`ClassFormatError`](./ClassFormatError/index.md) | class 文件格式非法 |
| [`UnsupportedClassVersionError`](./UnsupportedClassVersionError/index.md) | class 文件版本高于当前 JVM，最常见的是 JDK 版本不匹配 |
| [`ExceptionInInitializerError`](./ExceptionInInitializerError/index.md) | 静态初始化块抛了异常 |
| [`NoClassDefFoundError`](./NoClassDefFoundError/index.md) | 编译时有、运行时找不到（常常是初始化失败留下的） |
| [`IncompatibleClassChangeError`](./IncompatibleClassChangeError/index.md) | 编译后类的结构变了（父类换、静态变实例等） |
| [`AbstractMethodError`](./AbstractMethodError/index.md) | 调到了没有实现的抽象方法，接口升级后老实现类常踩 |
| [`IllegalAccessError`](./IllegalAccessError/index.md) | 访问了不该访问的成员：`private`、包私有跨包 |
| [`InstantiationError`](./InstantiationError/index.md) | 试图实例化抽象类或接口 |
| [`NoSuchFieldError`](./NoSuchFieldError/index.md) | 字段在运行期不存在 |
| [`NoSuchMethodError`](./NoSuchMethodError/index.md) | 方法签名在运行期不存在，依赖冲突的头号报错 |
| [`VerifyError`](./VerifyError/index.md) | 字节码校验失败 |
| [`UnsatisfiedLinkError`](./UnsatisfiedLinkError/index.md) | `native` 方法找不到本地实现，`.so`/`.dll` 没加载上 |
| [`AssertionError`](./AssertionError/index.md) | `assert` 断言为假时抛出 |
| [`ThreadDeath`](./ThreadDeath/index.md) | 被 `Thread.stop` 强行终止时抛出，`stop` 已废弃，正常代码碰不到 |

#### Exception：受检异常

| 类型 | 说明 |
|---|---|
| [`ReflectiveOperationException`](./ReflectiveOperationException/index.md) | 反射相关异常的父类（下面五个都继承它） |
| [`ClassNotFoundException`](./ClassNotFoundException/index.md) | `Class.forName` 找不到类 |
| [`IllegalAccessException`](./IllegalAccessException/index.md) | 反射访问权限不足 |
| [`InstantiationException`](./InstantiationException/index.md) | 反射实例化失败，如抽象类、没有无参构造 |
| [`NoSuchFieldException`](./NoSuchFieldException/index.md) | 反射找不到字段 |
| [`NoSuchMethodException`](./NoSuchMethodException/index.md) | 反射找不到方法 |
| [`CloneNotSupportedException`](./CloneNotSupportedException/index.md) | 没实现 `Cloneable` 就调 `clone` |
| [`InterruptedException`](./InterruptedException/index.md) | 线程在 `sleep`、`wait`、`join` 时被打断，处理中断状态是必修课 |

#### RuntimeException：运行时异常

| 类型 | 说明 |
|---|---|
| [`ArithmeticException`](./ArithmeticException/index.md) | 算术错误，典型是整数除零 |
| [`ArrayStoreException`](./ArrayStoreException/index.md) | 往数组里塞了类型不匹配的元素 |
| [`ClassCastException`](./ClassCastException/index.md) | 强转失败，泛型擦除后常在这里爆 |
| [`NegativeArraySizeException`](./NegativeArraySizeException/index.md) | 用负数创建数组 |
| [`NullPointerException`](./NullPointerException/index.md) | 空引用，JDK 14 起帮助信息会指出具体是谁为 null |
| [`IndexOutOfBoundsException`](./IndexOutOfBoundsException/index.md) | 下标越界的父类 |
| [`ArrayIndexOutOfBoundsException`](./ArrayIndexOutOfBoundsException/index.md) | 数组下标越界 |
| [`StringIndexOutOfBoundsException`](./StringIndexOutOfBoundsException/index.md) | `charAt`、`substring` 的边界越界 |
| [`IllegalArgumentException`](./IllegalArgumentException/index.md) | 参数不合法，最该用来做入参校验 |
| [`NumberFormatException`](./NumberFormatException/index.md) | `parseInt` 等解析失败，是 `IllegalArgumentException` 的子类 |
| [`IllegalStateException`](./IllegalStateException/index.md) | 对象状态不允许当前操作，如流已关闭 |
| [`IllegalThreadStateException`](./IllegalThreadStateException/index.md) | 线程状态不允许当前操作，如重复 `start` |
| [`IllegalMonitorStateException`](./IllegalMonitorStateException/index.md) | 没拿到锁就 `wait`/`notify` |
| [`SecurityException`](./SecurityException/index.md) | 安全管理器拒绝操作 |
| [`UnsupportedOperationException`](./UnsupportedOperationException/index.md) | 实现不支持该操作，如不可变集合的 `add` |
| [`EnumConstantNotPresentException`](./EnumConstantNotPresentException/index.md) | 按名字取枚举常量时不存在 |
| [`TypeNotPresentException`](./TypeNotPresentException/index.md) | 注解里的类型找不到 |

### 注解类型

| 类型 | 说明 |
|---|---|
| [`Override`](./Override/index.md) | 声明"这是重写"，写错签名编译器直接报错 |
| [`Deprecated`](./Deprecated/index.md) | 标记已废弃，工具会给出告警 |
| [`SuppressWarnings`](./SuppressWarnings/index.md) | 压制指定的编译告警 |
| [`SafeVarargs`](./SafeVarargs/index.md) | 声明泛型可变参数方法是安全的，消除调用点告警 |
| [`FunctionalInterface`](./FunctionalInterface/index.md) | 声明"这是函数式接口"，多于一个抽象方法就报错 |

### JDK 9 之后新增的类型

| 类型 | JDK | 说明 |
|---|---|---|
| [`Module`](./Module/index.md) | 9 | 模块本身：名称、依赖、导出的包 |
| [`ModuleLayer`](./ModuleLayer/index.md) | 9 | 模块层，多个模块的配置与加载边界 |
| [`LayerInstantiationException`](./LayerInstantiationException/index.md) | 9 | 模块层创建失败 |
| [`ProcessHandle`](./ProcessHandle/index.md) | 9 | 进程句柄：`pid`、`onExit`、`children`、`descendants` |
| [`StackWalker`](./StackWalker/index.md) | 9 | 按需遍历栈帧，可只取前 N 层，比 `getStackTrace` 省 |
| [`IllegalCallerException`](./IllegalCallerException/index.md) | 9 | 反射或底层 API 的调用者身份检查失败 |
| [`WrongThreadException`](./WrongThreadException/index.md) | 14 | 在不允许的线程里访问对象，如受限的作用域值 |
| [`Record`](./Record/index.md) | 16 | 所有 `record` 的父类，`equals`/`hashCode`/`toString` 由它派生 |
| [`MatchException`](./MatchException/index.md) | 21 | `switch` 的模式分支一个都没匹配上 |
| [`ScopedValue`](./ScopedValue/index.md) | 25 | 作用域内的不可变值，用来替代 `ThreadLocal`（21–24 为预览） |

## 本包已收录

- **107 个类型全部有页面**，菜单结构一致：概述 + 字段 / 构造函数 / 实例方法 / 嵌套类型
- [`String`](./String/index.md) —— 唯一写全了正文的类页：1 个字段、15 个构造重载、80 个方法重载全在这一页里（57 个成员小节，同名重载共用一个）；旧成员页地址会跳回页内锚点
- 其余 106 个是骨架页：类型声明、成员清单、版本兼容表都是从 JDK 反射出来的真数据，用法与示例待补（页内「描述」小节写明了这一点）

## 示例

### 不用 import 就能用

<!-- doctest java/lang/LangPackage.java#no-import -->
```java
// String / System / Integer / Math 都在 java.lang，一个字都不用 import
System.out.println(String.class.getName());
// => java.lang.String
System.out.println(String.class.getPackage().getName());
// => java.lang
System.out.println(Integer.MAX_VALUE);
// => 2147483647
System.out.println(Math.abs(-7));
// => 7
```
<!-- /doctest -->

### 不在 java.lang 的类要写全名或 import

`java.util.Arrays` 不写 import 时只能用全限定名；日常代码里 import 之后写 `Arrays` 即可。

<!-- doctest java/lang/LangPackage.java#not-in-lang -->
```java
// java.util 的类不 import 就得写全限定名
System.out.println(java.util.Arrays.toString(new int[] {1, 2}));
// => [1, 2]
System.out.println(new java.util.ArrayList<String>());
// => []
```
<!-- /doctest -->

## 参见

- {{Jref java.lang.String#length}} —— 本包最常用的类：`String`
- 本包 107 个类型都有页面，`String` 之外是骨架页；[`java.util`](../util/index.md) 已开写：[`Arrays`](../util/Arrays/index.md)（数组工具箱）
