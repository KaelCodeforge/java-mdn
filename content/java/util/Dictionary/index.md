---
title: Dictionary
compat: java.util.Dictionary
---

# Dictionary

**`Dictionary`** 是把键映射到值的类的抽象父类，例如 `Hashtable`；每个键至多关联一个值，任意非 `null` 对象都可以作键或值。它是遗留类，新实现应改为实现 `Map` 接口。

## 描述

`Dictionary` 是任何把键映射到值的类（例如 `Hashtable`）的抽象父类。每个键和每个值都是对象；在同一个 `Dictionary` 对象里，每个键最多关联一个值。给定一个 `Dictionary` 和一个键，就可以查出与之关联的元素。任何非 `null` 对象都可以用作键和值。

```java
public abstract class Dictionary<K, V>
```

按惯例，本类的实现应当使用 `equals` 方法来判断两个键是否相同。

**注意：本类已废弃。** 新的实现应当实现 [`Map`](../Map/index.md) 接口，而不是继承 `Dictionary`。现有实现（如 `Hashtable`）仍然继承它，所以理解这套抽象契约有助于读写这些遗留代码。

| 操作 | 成员 | 说明 |
|---|---|---|
| 存入与取出 | {{Jref java.util.Dictionary#put}}、{{Jref java.util.Dictionary#get}} | 键和值都不能为 `null`，取不到返回 `null` |
| 删除 | {{Jref java.util.Dictionary#remove}} | 键不在字典里时什么也不做 |
| 查看大小 | {{Jref java.util.Dictionary#size}}、{{Jref java.util.Dictionary#isEmpty}} | 条目数量与是否为空 |
| 遍历 | {{Jref java.util.Dictionary#keys}}、{{Jref java.util.Dictionary#elements}} | 返回键与值各自的 `Enumeration` |

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#class-overview -->
```java
Dictionary<String, String> overview = new MiniDictionary<String, String>();
overview.put("cn", "中国");
System.out.println("size -> " + overview.size());
// => size -> 1
System.out.println("get(\"cn\") -> " + overview.get("cn"));
// => get("cn") -> 中国
System.out.println("keys 的第一个键 -> " + overview.keys().nextElement());
// => keys 的第一个键 -> cn
```
<!-- /doctest -->

{{Members java.util.Dictionary}}

## 版本兼容性

{{Compat java.util.Dictionary}}

{{MemberCompat java.util.Dictionary}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Map`](../Map/index.md)：新代码应当实现的接口
- [`Hashtable`](../Hashtable/index.md)：继承 `Dictionary` 的遗留哈希表实现
- [`Enumeration`](../Enumeration/index.md)：`keys` 与 `elements` 返回的遍历器
