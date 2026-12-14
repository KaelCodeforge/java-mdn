---
title: java
---

# java

**`java`** 是 JDK 自带基础库的命名空间：标准库的公开 API 都住在这层目录下，按功能分成几十个包。`java.lang` 是其中唯一默认导入的包，其余都要 `import`。

## 描述

包名就是目录名，层级用点分隔：`java.util.concurrent.atomic` 对应 `java/util/concurrent/atomic/`。JDK 9 模块化之后，这些包被划进 `java.base`、`java.desktop`、`java.sql` 等模块，但包名没变——`import` 语句写的仍然是包名。

本页按功能域列出**全部 `java.*` 包**：JDK 8 基线 65 个（其中 `java.rmi.activation`、`java.security.acl` 已在 JDK 17 移除，所以下表是 63 个），JDK 9 之后新增 9 个。带链接的包在本站已有页面。

不在本页范围的：`javax.*`（扩展 API，如 `javax.crypto`、`javax.xml`）、`jdk.*`（JDK 工具）、`sun.*` 与 `com.sun.*`（内部实现，不保证兼容）。

## 包清单

### 语言与运行时

| 包 | 内容 |
|---|---|
| [`java.lang`](./lang/index.md) | 语言核心：`Object`、`String`、包装类、异常、线程 |
| `java.lang.annotation` | 注解类型本身：`@Retention`、`@Target`、`@Inherited` |
| `java.lang.reflect` | 反射：`Method`、`Field`、`Constructor`、`Array` |
| `java.lang.invoke` | 方法句柄，`invokedynamic` 的运行时支撑 |
| `java.lang.ref` | 四类引用：`SoftReference`、`WeakReference`、`PhantomReference`、`ReferenceQueue` |
| `java.lang.management` | JMX 视角的 JVM：内存池、线程、GC、类加载统计 |
| `java.lang.instrument` | Java agent 的插桩入口 `Instrumentation` |

### 集合、函数式与并发

| 包 | 内容 |
|---|---|
| [`java.util`](./util/index.md) | 集合框架、`Scanner`、`Random`、旧的 `Date`/`Calendar`、[`Arrays`](./util/Arrays/index.md)/`Collections` |
| `java.util.function` | 函数式接口：`Function`、`Supplier`、`Consumer`、`Predicate`（JDK 8） |
| `java.util.stream` | 流：`Stream`、`Collectors`、`IntStream`（JDK 8） |
| `java.util.concurrent` | 线程池、`Future`、并发容器、`CountDownLatch` 等同步器 |
| `java.util.concurrent.atomic` | 原子变量与 `LongAdder`，CAS 的落脚点 |
| `java.util.concurrent.locks` | `Lock`、`ReadWriteLock`、`Condition`、`StampedLock` |
| `java.util.regex` | 正则：`Pattern`、`Matcher` |
| `java.util.zip` | zip、gzip 的压缩与解压 |
| `java.util.jar` | jar 文件：`JarFile`、`Manifest`、`JarInputStream` |
| `java.util.logging` | JDK 自带日志：`Logger`、`Handler`、`Level` |
| `java.util.prefs` | 用户/系统级偏好设置 |
| `java.util.spi` | 上面这些工具的服务提供者接口 |

### IO 与文件

| 包 | 内容 |
|---|---|
| `java.io` | 字节流、字符流、`File`、序列化 |
| `java.nio` | 缓冲区体系：`ByteBuffer`、`CharBuffer`、`MappedByteBuffer` |
| `java.nio.charset` | 字符集编解码：`Charset`、`StandardCharsets` |
| `java.nio.charset.spi` | 自定义字符集的服务接口 |
| `java.nio.channels` | `Channel`、`Selector`、`FileChannel`、`SocketChannel` |
| `java.nio.channels.spi` | 通道与选择器的提供者接口 |
| `java.nio.file` | `Path`、`Files`、`FileSystem`（JDK 7） |
| `java.nio.file.attribute` | 文件属性：权限、所有者、时间戳、ACL |
| `java.nio.file.spi` | 文件系统提供者接口 |

### 日期时间与文本

| 包 | 内容 |
|---|---|
| `java.time` | 新日期时间 API：`LocalDate`、`Instant`、`Duration`、`ZoneId`（JDK 8） |
| `java.time.chrono` | 非 ISO 历法：`JapaneseDate`、`HijrahDate`、`ThaiBuddhistDate` |
| `java.time.format` | 日期时间的解析与格式化：`DateTimeFormatter` |
| `java.time.temporal` | 时间字段与调节器：`ChronoUnit`、`TemporalAdjusters` |
| `java.time.zone` | 时区规则：`ZoneRules`、`ZoneRulesProvider` |
| `java.text` | 格式化：`DateFormat`、`NumberFormat`、`MessageFormat`、`Collator` |
| `java.text.spi` | 格式化类的服务提供者接口 |

### 数学与网络

| 包 | 内容 |
|---|---|
| `java.math` | `BigDecimal`、`BigInteger`、`MathContext`、`RoundingMode` |
| `java.net` | `URL`、`URI`、`Socket`、`ServerSocket`、`InetAddress`、`URLConnection` |

### 安全

| 包 | 内容 |
|---|---|
| `java.security` | 摘要、签名、密钥、`SecureRandom`、`Provider` |
| `java.security.cert` | X.509 证书与证书路径校验 |
| `java.security.interfaces` | RSA、DSA、EC 密钥的接口 |
| `java.security.spec` | 密钥与算法参数的规格类 |

### 数据库与远程调用

| 包 | 内容 |
|---|---|
| `java.sql` | JDBC：`Connection`、`Statement`、`ResultSet` |
| `java.rmi` | 远程方法调用：`Remote`、`Naming` |
| `java.rmi.registry` | RMI 注册表：`Registry`、`LocateRegistry` |
| `java.rmi.server` | RMI 服务端实现：`UnicastRemoteObject`、`RemoteObject` |
| `java.rmi.dgc` | 分布式垃圾回收：`VMID`、`Lease` |

### 图形界面与 JavaBeans

| 包 | 内容 |
|---|---|
| `java.awt` | 抽象窗口工具包：`Component`、`Frame`、`Graphics`、`Desktop` |
| `java.awt.color` | 色彩空间与颜色配置文件 |
| `java.awt.datatransfer` | 剪贴板与数据传输：`Clipboard`、`Transferable` |
| `java.awt.dnd` | 拖放：`DragSource`、`DropTarget`、`TransferHandler` |
| `java.awt.dnd.peer` | 拖放的本地对等体接口 |
| `java.awt.event` | 事件与监听器：`ActionEvent`、`MouseEvent`、`KeyListener` |
| `java.awt.font` | 字体与文字排版：`FontRenderContext`、`TextLayout` |
| `java.awt.geom` | 二维几何：`Point2D`、`Rectangle2D`、`Path2D`、`AffineTransform` |
| `java.awt.im` | 输入法框架 |
| `java.awt.im.spi` | 输入法提供者接口 |
| `java.awt.image` | 图像与 `BufferedImage`、`ImageIO` 的读写层 |
| `java.awt.image.renderable` | 参数化的可渲染图像模型 |
| `java.awt.peer` | 组件与本地实现之间的对等体接口 |
| `java.awt.print` | 打印：`PrinterJob`、`Printable` |
| `java.applet` | 已废弃的 Applet，新代码不要用 |
| `java.beans` | JavaBeans：`PropertyDescriptor`、`Introspector` |
| `java.beans.beancontext` | Bean 容器与上下文 |

## JDK 8 之后的变化

新增的包：

| 包 | JDK | 内容 |
|---|---|---|
| `java.net.http` | 11 | 新一代 HTTP 客户端：`HttpClient`、`HttpRequest`、`HttpResponse` |
| `java.lang.module` | 9 | 模块描述与解析：`ModuleDescriptor`、`Configuration`、`Resolver` |
| `java.lang.constant` | 12 | 常量描述符：`MethodTypeDesc`、`ClassDesc`、`DynamicConstantDesc` |
| `java.lang.runtime` | 16 | `record` 的运行期支撑：`ObjectMethods` |
| `java.util.random` | 17 | 可插拔随机数生成器：`RandomGenerator`、`RandomGeneratorFactory` |
| `java.net.spi` | 18 | 网络服务提供者接口：地址解析器 |
| `java.lang.foreign` | 22 | 外部函数与内存 API：`MemorySegment`、`Arena`、`Linker` |
| `java.lang.classfile` | 24 | 读写 class 文件：`ClassFile`、`CodeBuilder` |
| `java.awt.desktop` | 9 | 桌面集成事件：`AppForegroundListener`、`SystemSleepListener` |

移除的包：`java.rmi.activation`（JDK 17 移除）、`java.security.acl`（JDK 17 移除）。

## 示例

### 包名就是目录，`import` 写的是包名

`java.lang` 不用写，其余包要么 `import`、要么写全限定名。

<!-- doctest java/lang/LangPackage.java#not-in-lang -->
```java
// java.util 的类不 import 就得写全限定名
System.out.println(java.util.Arrays.toString(new int[] {1, 2}));
// => [1, 2]
System.out.println(new java.util.ArrayList<String>());
// => []
```
<!-- /doctest -->

### 从类反查它属于哪个包

`getPackage().getName()` 拿到运行时实际的包名，比人肉数点是第几层可靠。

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

## 参见

- [`java.lang`](./lang/index.md) —— 语言核心包，本站目前唯一开写的包
- `javax.*` 与 `jdk.*` 不在本站范围：前者是扩展 API，后者是 JDK 工具
