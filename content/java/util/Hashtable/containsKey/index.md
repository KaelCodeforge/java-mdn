---
title: containsKey()
compat: java.util.Hashtable#containsKey
---

# containsKey()

```java
public boolean containsKey(Object key)
```

## 描述

`Hashtable` 的 **`containsKey(Object key)`** 方法测试指定对象是否是此哈希表中的一个键，键是否相等按 `equals` 方法判定。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要检查是否存在的键，不能为 <code>null</code>。</dd>
</dl>

## 返回值

当且仅当指定对象按 `equals` 判定是此哈希表中的一个键时返回 `true`，否则返回 `false`。即使表中条目数为 0，传入 `null` 也会抛异常而不是返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 为 `null` | `NullPointerException` |

## 示例

**按键查找**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#containsKey-basic -->
```java
Hashtable<String, Integer> table13 = new Hashtable<String, Integer>();
table13.put("a", 1);
System.out.println("containsKey(\"a\") -> " + table13.containsKey("a"));
// => containsKey("a") -> true
System.out.println("containsKey(\"b\") -> " + table13.containsKey("b"));
// => containsKey("b") -> false
System.out.println("containsKey(new String(\"a\")) -> " + table13.containsKey(new String("a")));
// => containsKey(new String("a")) -> true
try {
    table13.containsKey(null);
} catch (NullPointerException ex) {
    System.out.println("containsKey(null) -> " + ex.getClass().getName());
// => containsKey(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#containsKey}}

## 参见

- {{Jref java.util.Hashtable#get}} —— 读取键对应的值
- {{Jref java.util.Hashtable#containsValue}} —— 按值查找
- {{Jref java.util.Hashtable#put}} —— 放入映射
- [`Hashtable`](../index.md) —— 这个类型的全部成员
