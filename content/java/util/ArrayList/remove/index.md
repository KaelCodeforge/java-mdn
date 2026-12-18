---
title: remove()
compat: java.util.ArrayList#remove
---

# remove()

```java
public boolean remove(Object object)
public E remove(int index)
```

## 描述

`ArrayList` 的 **`remove`** 有两个重载，一个是**按下标删**（返回被删的元素），一个是**按值删**（返回是否删到了）。名字一样、参数类型不同，选错重载是 `ArrayList` 最常见的 bug 来源。

在 `List<Integer>` 上写 `list.remove(1)`，删掉的是**下标 1**，不是值为 1 的元素。想按值删必须把 `int` 装成 `Integer`：`list.remove(Integer.valueOf(1))`。

`remove(int)` 返回旧值这点很实用：可以一边删一边用。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要删的元素值。删的是<strong>第一个</strong> <code>equals</code> 相等的元素；不存在就什么都不做。因为参数类型是 <code>Object</code>，传 <code>null</code> 合法——删的是列表里第一个 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>要删的位置，取值 <code>0..size() - 1</code>。后面的元素整体前移一位。</dd>
</dl>

## 返回值

| 重载 | 返回值 | 没成功时 |
|---|---|---|
| `remove(Object)` | 是否真的删掉了（`boolean`） | 返回 `false`，不抛异常 |
| `remove(int)` | **被删掉的那个元素**（`E`） | 越界直接抛异常，没有「返回 null 表示失败」 |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |
| 在增强 `for` 循环里调用 `remove` | `ConcurrentModificationException`（下一次迭代时抛） |

## 示例

**按下标删**

<!-- doctest java/util/ArrayList/Search.java#remove-index -->
```java
ArrayList<String> nums = new ArrayList<String>(Arrays.asList("x", "y", "z"));
String removed = nums.remove(1);
System.out.println("删掉的元素: " + removed);
// => 删掉的元素: y
System.out.println("剩下: " + nums);
// => 剩下: [x, z]
```
<!-- /doctest -->

`remove(1)` 返回 `y`（被删掉的那个），列表变成 `[x, z]`。

**按值删**

<!-- doctest java/util/ArrayList/Search.java#remove-object -->
```java
ArrayList<String> words = new ArrayList<String>(Arrays.asList("x", "y", "x"));
System.out.println("删第一个 x 成功: " + words.remove("x"));
// => 删第一个 x 成功: true
System.out.println("只剩一个 x: " + words);
// => 只剩一个 x: [y, x]
System.out.println("再删不存在的 q: " + words.remove("q"));
// => 再删不存在的 q: false
```
<!-- /doctest -->

列表本来是 `[x, y, x]`，`remove("x")` 只删掉第一个 `x`；再删 `"q"` 返回 `false` 而不是抛异常。

**边遍历边删的坑**

<!-- doctest java/util/ArrayList/Search.java#remove-while-iterating -->
```java
ArrayList<String> unsafe = new ArrayList<String>(Arrays.asList("a", "b", "c"));
try {
    for (String s : unsafe) {
        if ("a".equals(s)) {
            unsafe.remove(s);
        }
    }
} catch (RuntimeException e) {
    System.out.println("边遍历边 remove 直接抛: " + e.getClass().getSimpleName());
// => 边遍历边 remove 直接抛: ConcurrentModificationException
}
Iterator<String> safe = unsafe.iterator();
while (safe.hasNext()) {
    if ("a".equals(safe.next())) {
        safe.remove();
    }
}
System.out.println("改用 iterator().remove() 才安全: " + unsafe);
// => 改用 iterator().remove() 才安全: [b, c]
```
<!-- /doctest -->

增强 `for` 循环背后是迭代器，列表被「绕过迭代器」改动后，迭代器下一次取元素就抛 `ConcurrentModificationException`。正确做法是用迭代器自己的 `remove()`，或者干脆用 {{Jref java.util.ArrayList#removeIf}}。

**`Integer` 列表的重载陷阱**

```java
List<Integer> nums = new ArrayList<>(Arrays.asList(10, 20, 30));
nums.remove(1);                        // 删下标 1，得到 [10, 30]
nums.remove(Integer.valueOf(20));      // 删值为 20 的元素
```

## 版本兼容性

{{Compat java.util.ArrayList#remove-Object, java.util.ArrayList#remove-int}}

## 参见

- {{Jref java.util.ArrayList#removeIf}} —— 按条件批量删，不用自己管迭代器
- {{Jref java.util.ArrayList#removeAll}} —— 删掉另一个集合里出现的所有元素
- {{Jref java.util.ArrayList#iterator}} —— 确需边遍历边删时，用它
