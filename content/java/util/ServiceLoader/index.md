---
title: ServiceLoader
compat: java.util.ServiceLoader
---

# ServiceLoader

**`ServiceLoader`** 是简单的服务提供者加载设施：给定一个服务类型（通常是接口或抽象类），按 `META-INF/services` 下的声明文件找到并实例化它的实现类。

## 描述

**服务**（service）是一组众所周知的接口和（通常是抽象的）类组成的集合；**服务提供者**（service provider）是某个服务的具体实现，其中的类通常实现服务定义的接口、继承服务定义的类。提供者可以以扩展的形式安装到 Java 平台实现中（放在常规扩展目录里的 jar 文件），也可以加入应用的类路径，或通过其他平台相关的方式提供。

为了加载，一个服务由**单个类型**表示，也就是一个接口或抽象类（具体类也能用，但不推荐）。某个服务的提供者包含一个或多个继承该服务类型的具体类；提供者一般并不只是实现了接口的类本身，而是一个知道「自己能否满足某个请求」以及「如何按需创建真正实现」的代理。提供者类的细节高度依赖具体服务，没有统一的类型可以概括，因此这里不定义这样的类型。本设施强制的要求只有一条：**提供者类必须有无参构造器**，以便在加载时被实例化。

### 提供者声明文件

提供者通过在资源目录 `META-INF/services` 下放置**提供者配置文件**来声明：

- 文件名是服务类型的全限定**二进制名**（例如 `com.example.CodecSet`）；
- 文件内容每行一个具体提供者类的全限定二进制名；
- 类名两边的空格和制表符以及空行都会被忽略；
- 注释字符是 `#`，每行第一个 `#` 之后的全部内容都会被忽略；
- 文件必须使用 UTF-8 编码。

如果某个具体提供者类在多个配置文件中出现，或在同一个配置文件里出现多次，重复项会被忽略。声明某个提供者的配置文件不必与提供者本身位于同一个 jar 或其他分发单元中；但提供者必须对**最初用来定位配置文件的类加载器**可见（注意这不一定是真正加载该文件的类加载器）。

### 懒加载与缓存

提供者是按需懒加载和实例化的。`ServiceLoader` 维护一个缓存，保存至今已加载的提供者。每次调用 {{Jref java.util.ServiceLoader#iterator}} 返回的迭代器会先按实例化顺序产出缓存里的全部元素，再懒加载并实例化剩余的提供者，逐个加入缓存。缓存可以通过 {{Jref java.util.ServiceLoader#reload}} 清空。

服务加载器始终在调用方的安全上下文中执行；受信任的系统代码通常应在特权安全上下文中调用本类的方法及其返回的迭代器的方法。`ServiceLoader` 的实例**不是线程安全**的，不能被多个并发线程共享。除非另有说明，向本类任何方法传入 `null` 参数都会抛出 `NullPointerException`。

### 示例：编解码器服务

假设有一个服务类型 `com.example.CodecSet`，代表某种协议的编码器/解码器对集合，它是一个带两个抽象方法的抽象类：

```java
public abstract Encoder getEncoder(String encodingName);
public abstract Decoder getDecoder(String encodingName);
```

每个方法要么返回合适的对象，要么在提供者不支持给定编码时返回 `null`。如果 `com.example.impl.StandardCodecs` 是 `CodecSet` 服务的一个实现，那么它的 jar 文件里还包含一个名为 `META-INF/services/com.example.CodecSet` 的文件，文件内容为一行：

```
com.example.impl.StandardCodecs    # Standard codecs
```

`CodecSet` 类在初始化时创建并保存一个服务实例：

```java
private static ServiceLoader<CodecSet> codecSetLoader = ServiceLoader.load(CodecSet.class);
```

要按编码名查找编码器，可以定义静态工厂方法遍历已知且可用的提供者，找到合适的编码器就返回，否则在提供者用尽时返回 `null`：

```java
public static Encoder getEncoder(String encodingName) {
    for (CodecSet cp : codecSetLoader) {
        Encoder enc = cp.getEncoder(encodingName);
        if (enc != null)
            return enc;
    }
    return null;
}
```

`getDecoder` 的写法类似。

### 使用提示

如果用于加载提供者的类加载器，其类路径中包含远程网络 URL，那么在搜索提供者配置文件的过程中会去访问这些 URL。这是正常行为，但可能在 Web 服务器日志里留下令人费解的记录。如果 Web 服务器配置不当，还可能让提供者加载算法莫名其妙地失败：请求的资源不存在时服务器本应返回 HTTP 404；有些服务器会错误地返回 HTTP 200 并附带一个 HTML 错误页，此时 `ServiceLoader` 尝试把这个 HTML 页面当作配置文件解析，就会抛出 `ServiceConfigurationError`。最好的解决办法是修正服务器配置，让它返回正确的 404 状态码。

**类型参数**：`S` —— 由此加载器加载的服务类型。

## 示例

<!-- doctest java/util/ServiceLoader/ServiceLoaderBasics.java#class-demo -->
```java
ServiceLoader<Greeter> demo = ServiceLoader.load(Greeter.class, providerLoader());
Greeter first = demo.iterator().next();
System.out.println("找到的服务提供者 -> " + first.greet());
// => 找到的服务提供者 -> hello
System.out.println("提供者类名 -> " + first.getClass().getName());
// => 提供者类名 -> ServiceLoaderBasics$EnglishGreeter
```
<!-- /doctest -->

## 成员一览

{{Members java.util.ServiceLoader}}

## 版本兼容性

{{Compat java.util.ServiceLoader}}

{{MemberCompat java.util.ServiceLoader}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`ServiceConfigurationError`](../ServiceConfigurationError/index.md) —— 解析配置或实例化提供者失败时抛出的错误
- [`ClassLoader`](../../lang/ClassLoader/index.md) —— 负责查找 `META-INF/services` 资源
- [`ResourceBundle`](../ResourceBundle/index.md) —— 另一个按名称加载资源的机制
