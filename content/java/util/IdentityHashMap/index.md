---
title: IdentityHashMap
compat: java.util.IdentityHashMap
---

# IdentityHashMap

**`IdentityHashMap`** 是用引用相等（`==`）代替对象相等（`equals`）来比较键和值的哈希表 `Map` 实现。

## 描述

在 `IdentityHashMap` 中，两个键 `k1` 和 `k2` 被认为相等，当且仅当 `(k1 == k2)`。普通的 `Map` 实现（如 `HashMap`）判断两个键相等则当且仅当 `(k1 == null ? k2 == null : k1.equals(k2))`。

```java
public class IdentityHashMap<K, V> extends java.util.AbstractMap<K, V> implements java.util.Map<K, V>, java.io.Serializable, Cloneable
```

**这个类不是通用的 `Map` 实现。** 它虽然实现了 `Map` 接口，却有意违反了 `Map` 的通用契约：该契约要求用 `equals` 比较对象。这个类只用于那些确实需要引用相等语义的少数场景。

一个典型用途是**保持拓扑结构的对象图转换**，例如序列化或深拷贝。执行这类转换时，程序需要维护一张「节点表」，记录已经处理过的所有对象引用；这张表不能把两个不同但内容相等的对象当成同一个。另一个典型用途是维护**代理对象**，例如调试工具可能想为被调试程序中的每个对象维持一个代理对象。

这个类提供全部可选的 map 操作，允许 `null` 值和 `null` 键。不保证 map 的顺序，特别地，不保证顺序随时间保持不变。

在系统身份哈希函数（`System.identityHashCode`）能把元素正确分散到桶中的前提下，基本操作（`get` 和 `put`）具有常数时间复杂度。

这个类有一个只影响性能、不影响语义的调优参数：**期望最大容量**（expected maximum size）。它表示 map 预期最多持有的键值映射数量，内部据此决定哈希表初始的桶数（期望最大容量与桶数之间的精确关系未指定）。如果 map 的大小明显超过期望最大容量，桶数会增加，重新哈希（rehashing）的开销可能相当大，因此最好在创建时给出足够大的期望最大容量。另一方面，遍历集合视图所需时间与桶数成正比，如果特别在意迭代性能或内存占用，也不要把期望最大容量设得过高。

**本实现不是同步的。** 如果多个线程并发访问一个 identity hash map，并且至少有一个线程在结构上修改了 map，就必须在外部同步。（结构修改是指添加或删除一个或多个映射；仅仅修改实例已经包含的键关联的值不属于结构修改。）通常通过同步在某个自然封装该 map 的对象上来完成。如果不存在这样的对象，应该在创建时用 `Collections.synchronizedMap` 包装它，防止意外的非同步访问：

```java
Map<?, ?> m = Collections.synchronizedMap(new IdentityHashMap<?, ?>());
```

本类所有「集合视图方法」返回的集合的迭代器都是**快速失败**的：在迭代器创建之后的任何时刻，如果 map 被结构修改（迭代器自身的 `remove` 方法除外），迭代器都会抛出 `ConcurrentModificationException`。这样，面对并发修改，迭代器会迅速、干净地失败，而不是在未来某个不确定的时间冒任意、不确定行为的风险。

需要注意，快速失败行为不能被保证。一般来说，在存在非同步并发修改时不可能做出任何硬性保证。快速失败迭代器只是尽最大努力抛出 `ConcurrentModificationException`。因此，依赖这个异常来保证程序正确性是错误的：**快速失败行为只应用于检测 bug。**

实现说明：这是一个简单的**线性探测**（linear-probe）哈希表。内部数组交替存放键和值（对大表比分开两个数组有更好的局部性）。在许多 JRE 实现和操作组合下，这个类的性能优于使用链地址法的 `HashMap`。本类是 Java Collections Framework 的成员。类型参数 `K` 是键的类型，`V` 是值的类型。

常用成员可以按用途分组来看：

| 想做的事 | 成员 | 要点 |
|---|---|---|
| 创建 map | {{Jref java.util.IdentityHashMap#IdentityHashMap}} | 无参、指定期望最大容量、从已有 `Map` 复制 |
| 存取单个键值 | {{Jref java.util.IdentityHashMap#put}}、{{Jref java.util.IdentityHashMap#get}} | 键按引用相等匹配，`get` 缺失返回 `null` |
| 判断 | {{Jref java.util.IdentityHashMap#containsKey}}、{{Jref java.util.IdentityHashMap#containsValue}}、{{Jref java.util.IdentityHashMap#isEmpty}}、{{Jref java.util.IdentityHashMap#size}} | 键和值的判断都按引用相等 |
| 删除 | {{Jref java.util.IdentityHashMap#remove}}、{{Jref java.util.IdentityHashMap#clear}} | `remove` 返回旧值 |
| 批量 | {{Jref java.util.IdentityHashMap#putAll}}、{{Jref java.util.IdentityHashMap#replaceAll}}、{{Jref java.util.IdentityHashMap#forEach}} | 批量写入、替换与遍历 |
| 视图 | {{Jref java.util.IdentityHashMap#keySet}}、{{Jref java.util.IdentityHashMap#values}}、{{Jref java.util.IdentityHashMap#entrySet}} | 与 map 双向联动，判等同样按引用 |
| 比较与复制 | {{Jref java.util.IdentityHashMap#equals}}、{{Jref java.util.IdentityHashMap#hashCode}}、{{Jref java.util.IdentityHashMap#clone}} | 基于身份哈希码；`clone` 是浅拷贝 |

使用中几个常见的注意点：

- 内容相等但引用不同的键会被当作两个不同的键，这是它与 `HashMap` 最根本的差别。
- 想按引用相等处理键时再选它；需要按键的 `equals` 语义时用 `HashMap`、`TreeMap` 或 `LinkedHashMap`。
- 它的集合视图只支持删除，不支持 `add` / `addAll`，且视图的 `contains` 、`remove` 按引用相等判断。
- 需要线程安全时用 `Collections.synchronizedMap` 包装。

{{Members java.util.IdentityHashMap}}

## 示例

**按键的对象身份存取**

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#class-overview -->
```java
IdentityHashMap<String, Integer> identity = new IdentityHashMap<String, Integer>();
String k1 = new String("a");
String k2 = new String("a");
identity.put(k1, 1);
System.out.println("get(同一引用): " + identity.get(k1));
// => get(同一引用): 1
System.out.println("get(相等但不同引用): " + identity.get(k2));
// => get(相等但不同引用): null
System.out.println("containsKey(相等但不同引用): " + identity.containsKey(k2));
// => containsKey(相等但不同引用): false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap}}

{{MemberCompat java.util.IdentityHashMap}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`HashMap`](../HashMap/index.md)：用 `equals` 比较键的通用哈希表
- [`Map`](../Map/index.md)：本类实现的接口
- [`System.identityHashCode`](../../lang/System/identityHashCode/index.md)：底层使用的身份哈希函数
- [`Collections.synchronizedMap`](../Collections/synchronizedMap/index.md)：包装成同步 map
