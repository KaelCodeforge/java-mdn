---
title: remove()
compat: java.util.Dictionary#remove
---

# remove()

```java
public abstract V remove(Object key)
```

## 描述

`Dictionary` 的 **`remove(Object key)`** 从字典中删除键 `key` 及其对应的值。如果这个键不在字典里，方法什么也不做。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要删除的键，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `V`：这个键原先映射到的值；如果这个键原本没有映射，返回 `null`。返回的是被删掉的值对象本身（引用）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#remove-existing-missing -->
```java
Dictionary<String, String> withRemove = new MiniDictionary<String, String>();
withRemove.put("a", "apple");
System.out.println("remove(\"a\") 返回 -> " + withRemove.remove("a"));
// => remove("a") 返回 -> apple
System.out.println("删除后 get -> " + withRemove.get("a"));
// => 删除后 get -> null
System.out.println("remove 不存在的键 -> " + withRemove.remove("missing"));
// => remove 不存在的键 -> null
System.out.println("删除后大小 -> " + withRemove.size());
// => 删除后大小 -> 0
try {
    withRemove.remove(null);
} catch (NullPointerException e) {
    System.out.println("remove(null) -> " + e.getClass().getSimpleName());
// => remove(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#remove}}

## 参见

- {{Jref java.util.Dictionary#put}}：存入或覆盖键值对
- {{Jref java.util.Dictionary#get}}：查询键对应的值
- [`Dictionary`](../index.md)：这个类型的全部成员
