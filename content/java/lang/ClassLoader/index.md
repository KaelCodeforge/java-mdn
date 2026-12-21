---
title: ClassLoader
compat: java.lang.ClassLoader
---

# ClassLoader

**`ClassLoader`** 是负责加载类的抽象类：给定类的二进制名，它定位或生成构成类定义的数据，再把这些数据转换成 JVM 能使用的 `Class` 对象。

## 描述

类加载器是负责加载类的对象。`ClassLoader` 类是抽象类：给定一个类的**二进制名**（binary name），类加载器应当尝试定位或生成构成该类定义的数据。典型策略是把类的二进制名转换成文件名，再从文件系统读取对应的 `.class` 文件。每个 `Class` 对象都持有指向「定义它的那个类加载器」的引用（见 `Class.getClassLoader()`）。

数组类不是由类加载器创建的，而是由 Java 运行时按需自动创建。数组类的类加载器与它的元素类型的类加载器相同；如果元素类型是基本类型，数组类就没有类加载器。

应用程序通过继承 `ClassLoader` 来扩展 JVM 动态加载类的方式，安全管理器也常用类加载器来标识安全域。

### 委派模型

`ClassLoader` 使用**委派模型**搜索类和资源。每个 `ClassLoader` 实例都关联一个父类加载器：当收到查找类或资源的请求时，实例会先把搜索委派给父加载器，父加载器找不到，才尝试自己查找。虚拟机内置的引导类加载器（bootstrap class loader）没有父加载器，但可以作为其他 `ClassLoader` 实例的父级。

### 并行可加载

支持并发加载类的类加载器称为**并行可加载**（parallel capable），必须在类初始化时调用 `registerAsParallelCapable` 注册自己。`ClassLoader` 类本身默认已注册，但它的子类仍需自行注册才能获得并行能力。在委派模型不是严格层次结构的环境中，类加载器必须并行可加载，否则加载过程期间一直持有加载器锁，可能导致死锁（见 `loadClass`）。

### 类的来源

通常 JVM 按平台相关的方式从本地文件系统加载类，例如在 UNIX 系统上从 `CLASSPATH` 环境变量指定的目录读取。但有些类并不来自文件：它们可能来自网络，也可能由程序动态构造。`defineClass` 方法把一段字节数组转换成 `Class` 实例，新定义的类的实例可以用 `Class.newInstance()` 创建。

类加载器创建的对象，其方法和构造器可能引用其他类。JVM 为了确定这些被引用的类，会调用最初创建该类的那个类加载器的 `loadClass` 方法。

例如，应用可以写一个网络类加载器从服务器下载 class 文件：

```java
ClassLoader loader = new NetworkClassLoader(host, port);
Object main = loader.loadClass("Main", true).newInstance();
```

网络类加载器的子类需要定义 `findClass` 方法和读取类数据的辅助方法：下载到类的字节之后，调用 `defineClass` 创建类。一个示例实现如下：

```java
class NetworkClassLoader extends ClassLoader {
    String host;
    int port;

    public Class findClass(String name) {
        byte[] b = loadClassData(name);
        return defineClass(name, b, 0, b.length);
    }

    private byte[] loadClassData(String name) {
        // 从连接读取类的字节码
    }
}
```

### 二进制名

传给 `ClassLoader` 各方法的类名参数必须是《Java 语言规范》定义的**二进制名**。合法的例子包括：

- `java.lang.String`
- `javax.swing.JSpinner$DefaultEditor`
- `java.security.KeyStore$Builder$FileBuilder$1`
- `java.net.URLClassLoader$3$1`

### 示例

**通过子类构造器创建加载器并查看父加载器**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#constructors-basic -->
```java
DemoLoader withDefaultParent = new DemoLoader();
System.out.println("无参构造器的父加载器是系统加载器："
        + (withDefaultParent.getParent() == ClassLoader.getSystemClassLoader()));
// => 无参构造器的父加载器是系统加载器：true
DemoLoader withNullParent = new DemoLoader(null);
System.out.println("指定 parent 为 null 时 getParent：" + withNullParent.getParent());
// => 指定 parent 为 null 时 getParent：null
DemoLoader withSystemParent = new DemoLoader(ClassLoader.getSystemClassLoader());
System.out.println("指定系统加载器为 parent：" + (withSystemParent.getParent() == ClassLoader.getSystemClassLoader()));
// => 指定系统加载器为 parent：true
```
<!-- /doctest -->

**使用类加载器加载类**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#loadClass-basic -->
```java
DemoLoader plainLoader = new DemoLoader();
Class<?> stringClass = plainLoader.loadClass("java.lang.String");
System.out.println("委派给父加载器加载：" + stringClass.getName() + "，就是 String.class：" + (stringClass == String.class));
// => 委派给父加载器加载：java.lang.String，就是 String.class：true
try {
    plainLoader.loadClass("demo.NoSuchClass");
} catch (ClassNotFoundException e) {
    System.out.println("找不到抛：" + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
// => 找不到抛：ClassNotFoundException，消息：demo.NoSuchClass
}
```
<!-- /doctest -->

{{Members java.lang.ClassLoader}}

## 版本兼容性

下表汇总本类全部成员的兼容情况：

{{Compat java.lang.ClassLoader}}

{{MemberCompat java.lang.ClassLoader}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Class`](../Class/index.md) —— 类加载的产物，可通过 `getClassLoader()` 找到定义它的加载器
- {{Jref java.lang.ClassLoader#loadClass}} —— 双亲委派的加载入口
- {{Jref java.lang.ClassLoader#defineClass}} —— 把字节码定义成类
- {{Jref java.lang.ClassLoader#getResource}} —— 按名字查找资源
