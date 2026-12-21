---
title: reload()
compat: java.util.ServiceLoader#reload
---

# reload()

```java
public void reload()
```

## 描述

`reload` 清空这个加载器的提供者缓存，使所有提供者都会被重新加载。

调用本方法之后，再次调用 `iterator` 方法会从头懒加载并实例化提供者，就像刚创建的新加载器一样。这个方法适用于运行中的 Java 虚拟机里可能新安装了提供者的场景：清空缓存后，先前缓存中的实例不再复用，迭代时重新解析配置文件并创建新实例。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/ServiceLoader/ServiceLoaderBasics.java#reload-basic -->
```java
ServiceLoader<Greeter> reloaded = ServiceLoader.load(Greeter.class, providerLoader());
Iterator<Greeter> firstIt = reloaded.iterator();
Greeter a = firstIt.next();
Greeter b = firstIt.next();
System.out.println("加载顺序 -> " + a.greet() + "、" + b.greet());
// => 加载顺序 -> hello、bonjour
System.out.println("reload 前再次遍历命中缓存 -> " + (reloaded.iterator().next() == a));
// => reload 前再次遍历命中缓存 -> true
reloaded.reload();
Iterator<Greeter> secondIt = reloaded.iterator();
Greeter c = secondIt.next();
Greeter d = secondIt.next();
System.out.println("reload 后重新实例化 -> " + (c != a) + "，" + (d != b));
// => reload 后重新实例化 -> true，true
System.out.println("重新加载的内容不变 -> " + c.greet() + "、" + d.greet());
// => 重新加载的内容不变 -> hello、bonjour
```
<!-- /doctest -->

`reload()` 本身不立刻实例化任何提供者，它只清除缓存并把查找迭代器重置为初始状态。

## 版本兼容性

{{Compat java.util.ServiceLoader#reload}}

## 参见

- {{Jref java.util.ServiceLoader#iterator}} —— 从缓存或重新加载提供者
- {{Jref java.util.ServiceLoader#load-Class}} —— 创建新的服务加载器
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员
