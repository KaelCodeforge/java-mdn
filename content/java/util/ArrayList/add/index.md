---
title: add()
compat: java.util.ArrayList#add
---

# add()

`ArrayList` 的 **`add`** 往列表里放一个元素：不带下标就是追加到末尾，带下标就是插进去、后面的元素依次后移一位。

```java
public boolean add(E element)
public void add(int index, E element)
```

这是两个**不同签名**的重载，不是同一个方法换了返回值：`add(Object)` 是 `List` 接口要求的（必须返回 `boolean`，方便别的实现拒绝插入），`add(int, Object)` 没有返回值。`ArrayList` 永远允许插入，所以第一个总是返回 `true`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要追加到末尾的元素。可以是 <code>null</code>，<code>ArrayList</code> 允许存 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>插入位置，取值 <code>0..size()</code>。等于 <code>size()</code> 就是追加到末尾；等于 0 就是插到最前面。</dd>
<dt><code>element</code></dt>
<dd>要插进列表的元素。整个列表长度 +1，原来下标 <code>&gt;= index</code> 的元素全部后移一位。</dd>
</dl>

## 返回值

| 重载 | 返回值 |
|---|---|
| `add(E)` | 恒为 `true`（`Collection.add` 约定返回「集合有没有因此改变」，`ArrayList` 每次都会改变） |
| `add(int, E)` | 没有返回值 |

## 性能

- 追加（`add(e)`）：**均摊常数**。数组满了会扩容到原来的 1.5 倍并把老元素拷过去，但这次昂贵操作被摊到每次 `add` 上，平均下来是常数。
- 中间插入（`add(i, e)`）：**`O(n - i)`**。插在 0 号位要把所有元素整体后移，插在末尾则什么都不用搬。

所以「每次都往 0 号位插」是典型的性能陷阱，那种需求应该反过来攒完再 `Collections.reverse`，或者换成 `LinkedList` / `Deque`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |

注意是 `index > size()` 才越界，`index == size()` 合法。

## 示例

**追加到末尾**

<!-- doctest java/util/ArrayList/Basics.java#add-append -->
```java
ArrayList<String> list = new ArrayList<String>();
System.out.println("add 的返回值: " + list.add("甲"));
// => add 的返回值: true
list.add("乙");
list.add("丙");
System.out.println("依次追加三个: " + list);
// => 依次追加三个: [甲, 乙, 丙]
```
<!-- /doctest -->

`add` 的返回值不用接，日常都直接 `list.add(x);` 当语句用。

**插到指定下标**

<!-- doctest java/util/ArrayList/Basics.java#add-at -->
```java
ArrayList<String> queue = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
queue.add(1, "插队");
System.out.println("插到下标 1: " + queue);
// => 插到下标 1: [甲, 插队, 乙, 丙]
queue.add(queue.size(), "末尾");
System.out.println("插到 size 位置 = 追加: " + queue);
// => 插到 size 位置 = 追加: [甲, 插队, 乙, 丙, 末尾]
try {
    queue.add(99, "越界");
} catch (IndexOutOfBoundsException e) {
    System.out.println("index > size 时: " + e.getClass().getSimpleName());
// => index > size 时: IndexOutOfBoundsException
}
```
<!-- /doctest -->

插到下标 1 时，原来的 `乙`、`丙` 都往后挪了一位；`add(size(), x)` 完全等价于追加。

## 版本兼容性

{{Compat java.util.ArrayList#add-T, java.util.ArrayList#add-int-T}}

## 参见

- {{Jref java.util.ArrayList#addAll}} —— 一次插一批
- {{Jref java.util.ArrayList#set}} —— 只想替换某个位置的元素，不想让长度 +1
- {{Jref java.util.ArrayList#ensureCapacity}} —— 要连续塞很多元素时，先把容量撑够
