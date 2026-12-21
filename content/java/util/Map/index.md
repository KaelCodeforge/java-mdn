---
title: Map
compat: java.util.Map
---

# Map

**`Map`** 是键值对映射的容器接口：一个 map 不能包含重复的键，每个键最多映射到一个值。

## 语法

```java
public interface Map<K, V>
```

## 描述

`Map` 是把键映射到值的对象：一个 map 不能包含重复的键，每个键最多只能映射到一个值。它用来取代早期的 `Dictionary` 类，后者是一个完全抽象类而不是接口。

`Map` 接口提供三种**集合视图**，让读者把 map 的内容分别看成键的集合、值的集合或键值对映射的集合：

| 视图 | 成员 | 元素类型 | 用途 |
|---|---|---|---|
| 键集合 | {{Jref java.util.Map#keySet}} | `Set<K>` | 只需要键，或按键遍历、删除 |
| 值集合 | {{Jref java.util.Map#values}} | `Collection<V>` | 只关心值 |
| 键值对集合 | {{Jref java.util.Map#entrySet}} | `Set<Map.Entry<K, V>>` | 同时需要键和值 |

map 的**顺序**定义为它的集合视图的迭代器返回元素的顺序。有些实现（如 [`TreeMap`](../TreeMap/index.md)）对顺序作出明确保证；另一些实现（如 [`HashMap`](../HashMap/index.md)）则不作保证。

### 可变对象作为键

把可变对象用作 map 的键时必须格外小心：如果对象在作为键存在期间被修改，且修改影响了 `equals` 比较，map 的行为是未定义的。这条禁令的一个特例是：**不允许 map 把自己作为键**。map 把自己作为值虽然允许，但应当极度谨慎，因为此时 `equals` 和 `hashCode` 方法不再有良好的定义。

### 构造器约定

所有通用 map 实现类都应当提供两个“标准”构造器：一个无参构造器用于创建空 map；另一个接收单个 `Map` 类型参数的构造器，用于创建与参数具有相同键值映射的新 map。后者实际上允许用户复制任意 map，得到目标类别的等价 map。接口无法包含构造器，所以这条建议无法强制，但 JDK 中所有通用 map 实现都遵守它。

### 可选操作与限制

接口中修改 map 的“破坏性”方法规定：如果这个 map 不支持该操作，应当抛出 `UnsupportedOperationException`。在这种情况下，如果调用对 map 不会产生任何效果，这些方法**可以**（但不是必须）抛出该异常。例如，对不可修改的 map 调用 `putAll`，即使要“叠加”的 map 是空的，也可能抛出异常，也可能不抛。

有些 map 实现对可以包含的键和值有限制。例如，某些实现禁止 `null` 键和 `null` 值，某些对键的类型有限制。尝试插入不合法的键或值会抛出未受检异常，通常是 `NullPointerException` 或 `ClassCastException`。尝试查询不合法的键或值是否存在，可能抛出异常，也可能简单地返回 `false`；有些实现选择前者，有些选择后者。更一般地说，对一个不合法的键或值执行某个操作，如果操作完成也不会导致不合法的元素被插入 map，那么该操作可能抛出异常，也可能成功，由实现自行决定。这类异常在接口规范中被标记为“可选”。

### equals 与哈希

集合框架接口中的许多方法都用 `Object.equals` 定义。例如，`containsKey` 的规范说“当且仅当存在键 `k` 满足 `(key==null ? k==null : key.equals(k))` 的映射时返回 `true`”。这条规范**不应**被理解为：用一个非 `null` 参数 `key` 调用 `Map.containsKey` 就一定会对某个键 `k` 调用 `key.equals(k)`。实现可以自由采用优化，例如先比较两个键的哈希码来避免 `equals` 调用（`Object.hashCode` 的约定保证哈希码不相等的两个对象必然不相等）。更一般地说，集合框架各接口的实现可以在认为合适的地方利用 `Object` 各方法的规定行为。

### 自引用与递归遍历

某些对 map 做递归遍历的操作，在 map 直接或间接包含自身时可能失败并抛出异常，这包括 `clone()`、`equals()`、`hashCode()` 和 `toString()` 方法。实现可以选择处理这种自引用场景，但当前大多数实现并没有处理。

### 类型参数

<dl class="api-list">
<dt><code>K</code></dt>
<dd>这个 map 维护的键的类型。</dd>
<dt><code>V</code></dt>
<dd>这个 map 映射的值的类型。</dd>
</dl>

这个接口是集合框架的一员。

## 示例

<!-- doctest java/util/Map/MapJob044.java#class-overview -->
```java
Map<String, Integer> overview = new HashMap<>();
overview.put("apple", 3);
overview.put("banana", 5);
overview.put("cherry", 2);
System.out.println("size -> " + overview.size() + "，isEmpty -> " + overview.isEmpty());
// => size -> 3，isEmpty -> false
System.out.println("get(\"banana\") -> " + overview.get("banana"));
// => get("banana") -> 5
System.out.println("keySet（排序后） -> " + new TreeSet<>(overview.keySet()));
// => keySet（排序后） -> [apple, banana, cherry]
System.out.println("values（排序后） -> " + new TreeSet<>(overview.values()));
// => values（排序后） -> [2, 3, 5]
Map<String, Integer> copy = new TreeMap<>(overview);
System.out.println("HashMap 与 TreeMap 内容 equals -> " + overview.equals(copy));
// => HashMap 与 TreeMap 内容 equals -> true
```
<!-- /doctest -->

{{Members java.util.Map}}

## 版本兼容性

{{Compat java.util.Map}}

{{MemberCompat java.util.Map}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`TreeMap`](../TreeMap/index.md) —— 按键有序的 map 实现
- [`HashMap`](../HashMap/index.md) —— 基于哈希表、不保证顺序的 map 实现
- [`Entry`](./Entry/index.md) —— map 中的单个键值对
- [`Set`](../Set/index.md) —— 不含重复元素的集合
- [`Collection`](../Collection/index.md) —— 集合框架的根接口
