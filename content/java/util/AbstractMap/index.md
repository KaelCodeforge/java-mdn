---
title: AbstractMap
compat: java.util.AbstractMap
---

# AbstractMap

**`AbstractMap`** 是 `Map` 接口的**骨架实现**：它把除 `entrySet()` 之外的通用方法都写好了，自定义 map 只需继承它并实现 `entrySet()`，就能得到一个可用的 `Map`。

## 描述

它存在的意义是把实现 `Map` 接口需要的样板代码降到最少。按你要实现的是不可修改 map 还是可修改 map，需要做的工作分两档：

| 想实现的 map | 子类必须做的事 |
|---|---|
| 不可修改的 map | 继承 `AbstractMap`，实现 {{Jref java.util.AbstractMap#entrySet}}，返回映射的集合视图。返回的集合通常再基于 `AbstractSet` 实现；该集合不应支持 `add` 和 `remove`，其迭代器也不应支持 `remove` |
| 可修改的 map | 在上面基础上额外重写 {{Jref java.util.AbstractMap#put}}（默认实现总是抛 `UnsupportedOperationException`），并且 `entrySet().iterator()` 返回的迭代器还要实现 `remove()` |

按照 `Map` 接口规范的建议，实现类通常应当提供一个无参构造器和一个接收 `Map` 参数的构造器；`AbstractMap` 提供了一个 `protected` 无参构造器 {{Jref java.util.AbstractMap#AbstractMap}} 供子类调用，自身不做任何初始化。

类中每个**非抽象方法**的文档都详细描述了它的默认实现，而且几乎全部建立在 {{Jref java.util.AbstractMap#entrySet}} 之上：

- 查询：{{Jref java.util.AbstractMap#size}} 返回 `entrySet().size()`；{{Jref java.util.AbstractMap#isEmpty}} 返回 `size() == 0`；{{Jref java.util.AbstractMap#containsKey}}、{{Jref java.util.AbstractMap#containsValue}} 和 {{Jref java.util.AbstractMap#get}} 都线性遍历 `entrySet()` 逐个比较，因此开销与 map 大小成正比。
- 修改：{{Jref java.util.AbstractMap#put}} 永远抛 `UnsupportedOperationException`；{{Jref java.util.AbstractMap#remove}} 找到条目后调用迭代器的 `remove()`；{{Jref java.util.AbstractMap#putAll}} 逐个调用 `put`；{{Jref java.util.AbstractMap#clear}} 调用 `entrySet().clear()`。
- 视图：{{Jref java.util.AbstractMap#keySet}} 返回一个基于 `AbstractSet` 的键集合视图，{{Jref java.util.AbstractMap#values}} 返回一个基于 `AbstractCollection` 的值集合视图；两者都只创建一次并缓存，之后重复调用返回同一个实例（没有同步，多线程下不保证总是同一个）。视图的迭代器包装了 `entrySet()` 的迭代器，修改会写回 map。
- 比较与哈希：{{Jref java.util.AbstractMap#equals}} 先比较引用和大小，再逐条检查对方 map 是否包含相同的映射；{{Jref java.util.AbstractMap#hashCode}} 把所有条目的 `hashCode` 相加；{{Jref java.util.AbstractMap#toString}} 按 `entrySet()` 的迭代顺序输出 `{k=v, ...}`，键或值是 map 自身时输出 `(this Map)`。
- 克隆：{{Jref java.util.AbstractMap#clone}} 返回一份浅拷贝：键和值对象本身不被克隆，同时清空拷贝上的视图缓存。

如果具体 map 的内部结构能把这些操作做得更高效（例如 `HashMap` 用哈希表查键），**都可以重写**。

类里还提供两个现成的 `Map.Entry` 实现，方便编写自定义 map 或在需要传递键值对时复用：可变的 {{Jref java.util.AbstractMap#SimpleEntry}} 和不可变的 {{Jref java.util.AbstractMap#SimpleImmutableEntry}}。

`AbstractMap` 是 Java Collections Framework 的一员；`HashMap`、`TreeMap`、`WeakHashMap` 等常用实现都继承自它。

**类型参数**

- `K`：这个 map 维护的键的类型。
- `V`：这个 map 映射的值的类型。

```java
public abstract class AbstractMap<K, V> implements java.util.Map<K, V>
```

## 示例

下面的 `SimpleMap` 只实现了 `entrySet()`：它自动拥有了 `get`、`containsKey`、`remove`、`toString` 等默认实现，但 `put` 仍然抛异常。`ModifiableMap` 再重写一个 `put`，就成了可修改的 map：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#AbstractMap-subclass -->
```java
SimpleMap<String, Integer> base = new SimpleMap<String, Integer>();
base.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
System.out.println("只实现 entrySet 的只读 map: " + base);
// => 只实现 entrySet 的只读 map: {a=1}
try {
    base.put("b", 2);
} catch (UnsupportedOperationException e) {
    System.out.println("默认 put 抛: " + e.getClass().getSimpleName());
// => 默认 put 抛: UnsupportedOperationException
}
ModifiableMap<String, Integer> mod = new ModifiableMap<String, Integer>();
mod.put("a", 1);
mod.put("b", 2);
System.out.println("重写 put 后可修改: " + mod + "，containsKey(b): " + mod.containsKey("b"));
// => 重写 put 后可修改: {a=1, b=2}，containsKey(b): true
```
<!-- /doctest -->

## 成员一览

{{Members java.util.AbstractMap}}

## 版本兼容性

{{Compat java.util.AbstractMap}}

{{MemberCompat java.util.AbstractMap}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Map`](../Map/index.md) —— `AbstractMap` 实现的接口
- [`AbstractCollection`](../AbstractCollection/index.md) —— 集合侧的同类骨架实现
- [`AbstractSet`](../AbstractSet/index.md) —— `entrySet()` 返回的集合通常基于它实现
