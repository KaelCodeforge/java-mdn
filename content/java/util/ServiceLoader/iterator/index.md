---
title: iterator()
compat: java.util.ServiceLoader#iterator
---

# iterator()

```java
public Iterator<S> iterator()
```

## 描述

`iterator` 返回一个迭代器，懒加载这个加载器所对应服务的可用提供者。

为了实现懒加载，解析配置文件和实例化提供者的实际工作由迭代器本身完成，因此迭代器的 `hasNext` 和 `next` 可能抛出 `ServiceConfigurationError`：配置文件格式非法、指名的提供者类找不到、不能实例化、实例化结果不是服务类型的子类型，或者定位并提供者时抛出了其他异常或错误。使用服务迭代器时，只需捕获 `ServiceConfigurationError` 就能写出健壮的代码。

这类错误抛出后，迭代器后续调用会尽力查找并实例化下一个可用提供者，但通常无法保证恢复成功。之所以在这种情况抛 `Error` 而不是尝试恢复或静默失败，是因为格式错误的配置文件就像格式错误的 class 文件一样，说明虚拟机配置或使用方式出了严重问题。

迭代器不支持删除，调用 `remove()` 会抛 `UnsupportedOperationException`。向缓存添加提供者时，迭代器按照 `ClassLoader.getResources(String)` 找到服务配置文件的顺序处理资源。

## 返回值

返回 `Iterator<S>`：先按实例化顺序产出提供者缓存中的全部元素，再懒加载并实例化剩余的提供者，每实例化一个就加入缓存。再次调用 `iterator()` 时，已经加载过的提供者直接从缓存返回同一批实例。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `hasNext` / `next` 遇到格式错误、找不到或无法实例化、不是服务子类型的提供者 | `ServiceConfigurationError` |
| 调用迭代器的 `remove()` | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/ServiceLoader/ServiceLoaderBasics.java#iterator-basic -->
```java
ServiceLoader<Greeter> loader = ServiceLoader.load(Greeter.class, providerLoader());
System.out.println("第一次遍历 -> " + greetings(loader));
// => 第一次遍历 -> [hello, bonjour]
System.out.println("第二次遍历（从缓存取）-> " + greetings(loader));
// => 第二次遍历（从缓存取）-> [hello, bonjour]
List<Greeter> instances = new ArrayList<Greeter>();
for (Greeter g : loader) {
    instances.add(g);
}
List<Greeter> again = new ArrayList<Greeter>();
for (Greeter g : loader) {
    again.add(g);
}
System.out.println("两次迭代返回同一批实例 -> " + (instances.get(0) == again.get(0)));
// => 两次迭代返回同一批实例 -> true
Iterator<Greeter> it = loader.iterator();
it.next();
try {
    it.remove();
} catch (UnsupportedOperationException ex) {
    System.out.println("迭代器不支持 remove -> " + ex.getClass().getSimpleName());
// => 迭代器不支持 remove -> UnsupportedOperationException
}
ServiceLoader<Runnable> none = ServiceLoader.load(Runnable.class, providerLoader());
System.out.println("没有声明文件的服务，迭代为空 -> " + !none.iterator().hasNext());
// => 没有声明文件的服务，迭代为空 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ServiceLoader#iterator}}

## 参见

- {{Jref java.util.ServiceLoader#load-Class}} —— 创建服务加载器
- {{Jref java.util.ServiceLoader#reload}} —— 清空缓存后重新加载
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员
