---
title: Object
compat: java.lang.Object
---

# Object

**`Object`** 是 Java 类层次结构的根：每个类都直接或间接继承它。所有引用类型与生俱来的行为——`equals`、`hashCode`、`toString`、`getClass`、`clone`，以及线程间协作的 `wait` / `notify`——都在这里定义。

## 描述

`Object` 的成员不多，但每一个都是"所有 Java 对象共享的契约"。理解它们分三层：

- **身份与相等**：`equals` / `hashCode` / `toString` 默认实现都基于"对象身份"（是不是同一个对象），需要"按内容比较"的类自己覆写——覆写就必须三个一起考虑，这是全 Java 最重要的一条契约。
- **类型与复制**：`getClass()` 告诉你对象运行时的真实类型，`clone()` 提供按位复制的浅拷贝，两者都是 `final` / `protected`，后者几乎只给框架用。
- **线程协作**：`wait` / `notify` / `notifyAll` 是监视器模型的底层原语，必须在 `synchronized` 里调用；日常代码应该优先用 `java.util.concurrent` 里的工具。

### 通用契约：equals / hashCode / toString 一起覆写

下面这个 `Point` 类是"标准姿势"：`equals` 按内容比较，`hashCode` 用同一个字段算（保证相等的对象哈希相等），`toString` 给出可读形式。后面三个小节都会用它：

<!-- doctest java/lang/Object/ObjectBasics.java#point -->
```java
final class Point {
    final int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Point)) return false;
        Point p = (Point) other;
        return x == p.x && y == p.y;
    }
    @Override public int hashCode() { return 31 * x + y; }
    @Override public String toString() { return "Point(" + x + ", " + y + ")"; }
}
System.out.println("Point 定义好了，equals / hashCode / toString 三个小节都用它");
// => Point 定义好了，equals / hashCode / toString 三个小节都用它
```
<!-- /doctest -->

### Object.clone / Object.finalize 是 protected

`clone` 和 `finalize` 不在公开成员里：它们是**写给子类看的契约**——`clone` 要子类实现 `Cloneable` 并自己放开访问级别才能用，`finalize` 只允许子类在回收前做清理（JDK 9 起已废弃）。兼容表里用 `protected` 徽标标出这两条。

{{Members java.lang.Object}}

## 构造函数 {#group-constructors}

### Object(...) {#Object}

唯一的构造器，无参数，不做任何初始化。普通类即使不写构造器，编译器生成的默认构造器最后也链到它。

```java
public Object()
```

`new Object()` 本身很少直接出现——它的意义在于**任何类型都能当 `Object` 用**：装进 `Object[]`、接受 `Object` 参数、接受自动装箱后的基本类型。

<!-- doctest java/lang/Object/ObjectBasics.java#construct -->
```java
Object o = new Object();
System.out.println("new Object() 拿到的是 Object 的实例：" + (o instanceof Object));
// => new Object() 拿到的是 Object 的实例：true
System.out.println("\"abc\" 也是 Object：" + ("abc" instanceof Object));
// => "abc" 也是 Object：true
System.out.println("Integer.valueOf(42) 也是 Object：" + (Integer.valueOf(42) instanceof Object));
// => Integer.valueOf(42) 也是 Object：true
```
<!-- /doctest -->

## 实例方法 {#group-methods}

### clone() {#clone}

创建并返回本对象的一份拷贝。字段是**按位复制**的"浅拷贝"：字段里的引用（数组、别的对象）只复制引用本身，副本和原对象共享它们。

```java
protected Object clone() throws CloneNotSupportedException
```

**返回值**：拷贝出来的新对象，与 `this` 不是同一个引用；字段是浅复制。类没实现 `Cloneable` 时抛 `CloneNotSupportedException`。

**protected：默认只能在类内部用**

`Object.clone` 的访问级别是 `protected`，外部代码调不了 `obj.clone()`。想对外提供克隆的类必须自己覆写、放开成 `public`，并实现标记接口 `Cloneable`——没实现它，`super.clone()` 直接抛 `CloneNotSupportedException`。这套机制比构造器复制脆弱得多（不经过构造器、浅拷贝坑、`Cloneable` 与 `clone` 分离），现代代码更多用"复制构造器"或静态工厂替代。

**浅拷贝：引用字段还是同一个**

`super.clone()` 按位复制字段，数组这种引用字段在两份对象里指向同一个：

<!-- doctest java/lang/Object/ObjectBasics.java#clone-shallow -->
```java
final class Box implements Cloneable {
    int[] data = { 1, 2, 3 };
    @Override public Box clone() {
        try {
            return (Box) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);     // 实现了 Cloneable，永远到不了这里
        }
    }
}
Box box1 = new Box();
Box box2 = box1.clone();
System.out.println("clone 出来的是新对象：" + (box1 != box2));
// => clone 出来的是新对象：true
System.out.println("但数组字段还是同一个引用：" + (box1.data == box2.data) + "（浅拷贝）");
// => 但数组字段还是同一个引用：true（浅拷贝）
box2.data[0] = 99;
System.out.println("改克隆的数组，原对象也跟着变：" + box1.data[0]);
// => 改克隆的数组，原对象也跟着变：99
```
<!-- /doctest -->

**没实现 Cloneable 会怎样**

子类里可以调 `super.clone()`（protected 允许），但运行期要求类实现 `Cloneable`：

<!-- doctest java/lang/Object/ObjectBasics.java#clone-not-cloneable -->
```java
final class NoClone {
    Object copy() throws CloneNotSupportedException {
        return super.clone();      // Object.clone 是 protected，子类里能调
    }
}
boolean threw = false;
try {
    new NoClone().copy();
} catch (CloneNotSupportedException e) {
    threw = true;
}
System.out.println("没实现 Cloneable，super.clone() 抛 CloneNotSupportedException：" + threw);
// => 没实现 Cloneable，super.clone() 抛 CloneNotSupportedException：true
```
<!-- /doctest -->

**参见**

- [equals](#equals) / [hashCode](#hashCode) —— 拷贝出来的对象 `equals` 默认不等（新对象有新身份）
- [String](../String/index.md) —— 不可变类：复制本身没有意义，`String` 不实现 `Cloneable`

### equals() {#equals}

判断本对象与 `obj` 是否"相等"。`Object` 的默认实现就是 `==`：**同一个对象才相等**；需要按内容比较的类（`String`、`Integer`……）自己覆写。

```java
public boolean equals(Object obj)
```

**返回值**：`boolean`。默认实现下只有 `this == obj` 时为 `true`，`obj` 为 `null` 也是 `false`；覆写后由类的"相等"定义决定。

**默认实现比的是身份**

两个 `new` 出来的 `Object` 互不相等，哪怕字段全一样；`String` 覆写后变成内容比较：

<!-- doctest java/lang/Object/ObjectBasics.java#equals-default -->
```java
Object a = new Object();
Object b = new Object();
System.out.println("两个不同对象 equals -> " + a.equals(b));
// => 两个不同对象 equals -> false
System.out.println("同一个对象 equals 自己 -> " + a.equals(a));
// => 同一个对象 equals 自己 -> true
String s1 = new String("hi");
String s2 = new String("hi");
System.out.println("内容相同的两个 String equals -> " + s1.equals(s2)
        + "（String 覆写了 equals，比的是内容）");
// => 内容相同的两个 String equals -> true（String 覆写了 equals，比的是内容）
```
<!-- /doctest -->

**契约：自反、对称、传递、一致、`equals(null)` 是 `false`**

覆写 `equals` 时，`instanceof` 一次就同时挡掉"类型不对"和 `null`；先判 `this == other` 是廉价的快速路径：

<!-- doctest java/lang/Object/ObjectBasics.java#equals-contract -->
```java
Point p1 = new Point(1, 2);
Point p2 = new Point(1, 2);
Point p3 = new Point(1, 3);
System.out.println("p1.equals(p2) -> " + p1.equals(p2));
// => p1.equals(p2) -> true
System.out.println("p1.equals(p3) -> " + p1.equals(p3));
// => p1.equals(p3) -> false
System.out.println("p1.equals(\"不是点\") -> " + p1.equals("不是点"));
// => p1.equals("不是点") -> false
System.out.println("p1.equals(null) -> " + p1.equals(null));
// => p1.equals(null) -> false
```
<!-- /doctest -->

**参数类型永远是 `Object`**

把签名写成 `equals(Point other)` 不算覆写，只是重载：放进 `List<Point>` 里用 `contains` 时走的还是 `Object` 版本。`@Override` 注解能让这种笔误在编译期现形——所以覆写时永远带上它。

**参见**

- [hashCode](#hashCode) —— 与 `equals` 成对覆写，否则不能当哈希表的键
- {{Jref java.lang.String#equals}} —— 最经典的覆写实现，逐字符比较

### finalize() {#finalize}

GC 决定回收对象前调用一次的"清理钩子"。**JDK 9 起已废弃**，Java 8 基线下它存在，但任何正确性都不该建立在它身上。

```java
protected void finalize() throws Throwable
```

它不在公开成员里（`protected`，写给子类），用反射看真实签名：

<!-- doctest java/lang/Object/ObjectBasics.java#finalize-signature -->
```java
Method fin = Object.class.getDeclaredMethod("finalize");
System.out.println(fin.toGenericString());
// => protected void java.lang.Object.finalize() throws java.lang.Throwable
System.out.println("访问级别是 protected：" + Modifier.isProtected(fin.getModifiers()));
// => 访问级别是 protected：true
```
<!-- /doctest -->

**为什么废弃**

- **不保证执行**：JVM 正常退出时没被回收的对象，`finalize` 不会跑。
- **不保证及时**：清理排队跟不上分配速度，会拖垮甚至 `OutOfMemoryError`。
- **只调用一次**：`finalize` 里把 `this` 存回静态字段（复活）也只有这一次机会，第二次回收直接跳过。
- **异常被忽略**：抛出的任何异常都被丢弃，最多打一行日志。

替代方案：清理逻辑放 `try-with-resources` / `close()`（`AutoCloseable`）；`ReferenceQueue` + `PhantomReference` 处理对象销毁后的外部资源。

**参见**

- [clone](#clone) —— 同为 `protected` 契约，同样属于"看得见但不建议碰"的部分

### getClass() {#getClass}

返回对象**运行时**的 `Class` 对象——`Object` 上是 `final` 的，谁也覆写不了，所以拿它判断类型不会被"骗"，而 `instanceof` 会被子类命中。

```java
public final native Class<?> getClass()
```

**返回值**：对象运行时类型的 `Class` 对象，永不为 `null`；同一个类的所有实例拿到的是同一个 `Class`。

声明类型是 `Object` 也不影响它返回真实类型；`getClass()` 返回的 `Class` 和类字面量（`String.class`）是同一个实例：

<!-- doctest java/lang/Object/ObjectBasics.java#getclass -->
```java
Object str = "hello";
Object num = Integer.valueOf(42);
System.out.println("String 实例的运行时类型：" + str.getClass().getName());
// => String 实例的运行时类型：java.lang.String
System.out.println("不带包名：" + str.getClass().getSimpleName());
// => 不带包名：String
System.out.println("Integer 实例的运行时类型：" + num.getClass().getName());
// => Integer 实例的运行时类型：java.lang.Integer
System.out.println("getClass() 和类字面量是同一个 Class：" + ("x".getClass() == String.class));
// => getClass() 和类字面量是同一个 Class：true
Method gc = String.class.getMethod("getClass");
System.out.println("getClass() 是 final，覆写不了：" + Modifier.isFinal(gc.getModifiers()));
// => getClass() 是 final，覆写不了：true
```
<!-- /doctest -->

**参见**

- `Class` 的方法（`getName` / `getSimpleName` / `isInstance`……）—— 反射的入口，本站尚未收录
- [toString](#toString) —— `Object` 的默认实现就取自 `getClass().getName()`

### hashCode() {#hashCode}

返回本对象的哈希值。契约：**`equals` 相等的两个对象，`hashCode` 必须相等**；反过来不相等只是"允许"，不是要求。

```java
public native int hashCode()
```

**返回值**：`int` 哈希值，默认实现基于对象身份。同一对象在同一次运行中多次调用必须返回同一个值，但**不保证跨进程稳定**。

默认实现是**身份哈希**（基于对象地址，每次运行都不一样），所以 `Object` 默认语义下"相等的对象"就是同一个对象，契约自然成立。覆写 `equals` 之后就必须跟着覆写 `hashCode`，否则破坏契约：

<!-- doctest java/lang/Object/ObjectBasics.java#hashcode -->
```java
Point q1 = new Point(1, 2);
Point q2 = new Point(1, 2);
System.out.println("Point(1, 2).hashCode() -> " + q1.hashCode() + "（31 * x + y）");
// => Point(1, 2).hashCode() -> 33（31 * x + y）
System.out.println("equals 相等则 hashCode 必须相等：" + (q1.hashCode() == q2.hashCode()));
// => equals 相等则 hashCode 必须相等：true

final class BadPoint {
    final int x, y;
    BadPoint(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object other) {
        if (!(other instanceof BadPoint)) return false;
        BadPoint p = (BadPoint) other;
        return x == p.x && y == p.y;
    }
}
BadPoint b1 = new BadPoint(1, 2);
BadPoint b2 = new BadPoint(1, 2);
System.out.println("BadPoint 只覆写了 equals：" + b1.equals(b2));
// => BadPoint 只覆写了 equals：true
System.out.println("但两个哈希不相等：" + (b1.hashCode() != b2.hashCode()) + " —— 违反契约，不能当 HashMap 的键");
// => 但两个哈希不相等：true —— 违反契约，不能当 HashMap 的键
```
<!-- /doctest -->

`BadPoint` 这种"只覆写 `equals`"的类放进 `HashMap` 会直接失踪：两个相等的键落在不同哈希桶里，用其中一个存、另一个取，根本查不到。

**参见**

- [equals](#equals) —— 契约的另一半，两者成对覆写
- {{Jref java.lang.String#hashCode}} —— `h = 31 * h + c` 的标准多项式哈希

### notify() {#notify}

唤醒**一个**在这个对象的监视器上 `wait` 的线程（选哪个由 JVM 决定，不保证先后）。必须在 `synchronized(this 对象)` 里调用，否则抛 `IllegalMonitorStateException`。

```java
public final native void notify()
```

`notify` 只负责"发信号"，被唤醒的线程要**重新竞争锁**才能从 `wait` 返回。下面的握手展示了完整顺序：`wait` 释放锁 → 主线程拿到锁 `notify` → 醒来的线程重新拿到锁：

<!-- doctest java/lang/Object/ObjectWait.java#wait-notify -->
```java
final Object lock2 = new Object();
final List<String> log = Collections.synchronizedList(new ArrayList<String>());
Thread waiter = new Thread(new Runnable() {
    public void run() {
        synchronized (lock2) {
            log.add("waiter: 拿到锁，进入 wait，锁随之释放");
            try { lock2.wait(); } catch (InterruptedException e) { }
            log.add("waiter: 被 notify 唤醒，重新拿到锁");
        }
    }
});
waiter.start();
while (waiter.getState() != Thread.State.WAITING) Thread.yield();
synchronized (lock2) {
    log.add("main: 拿到锁，notify");
    lock2.notify();
}
waiter.join();
for (String line : log) {
    System.out.println(line);
// => waiter: 拿到锁，进入 wait，锁随之释放
// => main: 拿到锁，notify
// => waiter: 被 notify 唤醒，重新拿到锁
}
```
<!-- /doctest -->

`notify` 是 `notifyAll` 的"优化"，但省下的只是唤醒开销——醒了的线程照样要竞争锁，抢不到照样回去等。**拿不准就用 [notifyAll](#notifyAll)**。

**参见**

- [notifyAll](#notifyAll) —— 唤醒全部等待者
- [wait](#wait) —— 配对的原语，`notify` 唤醒的对象

### notifyAll() {#notifyAll}

唤醒**所有**在这个对象的监视器上 `wait` 的线程。与 `notify` 一样要求当前线程持有该对象的锁。

```java
public final native void notifyAll()
```

多个等待者时，`notifyAll` 让它们全部醒来重新竞争，不会漏掉任何"本该被选中"的线程：

<!-- doctest java/lang/Object/ObjectWait.java#notify-all -->
```java
final Object lock4 = new Object();
final AtomicInteger ready = new AtomicInteger();
final AtomicInteger woke = new AtomicInteger();
List<Thread> waiters = new ArrayList<Thread>();
for (int i = 0; i < 3; i++) {
    Thread t = new Thread(new Runnable() {
        public void run() {
            synchronized (lock4) {
                ready.incrementAndGet();
                try { lock4.wait(); } catch (InterruptedException e) { }
                woke.incrementAndGet();
            }
        }
    });
    t.start();
    waiters.add(t);
}
while (ready.get() < 3) Thread.yield();
synchronized (lock4) {
    System.out.println("三个线程都在 wait，用 notifyAll 一次唤醒全部");
// => 三个线程都在 wait，用 notifyAll 一次唤醒全部
    lock4.notifyAll();
}
for (Thread t : waiters) {
    t.join();
}
System.out.println("醒过来的线程数：" + woke.get());
// => 醒过来的线程数：3
```
<!-- /doctest -->

**参见**

- [notify](#notify) —— 只唤醒一个的版本，选择权交给 JVM
- [wait](#wait) —— 等待的一侧

### toString() {#toString}

返回对象的字符串表示。`Object` 的默认格式是 `类名@身份哈希的十六进制`，如 `java.lang.Object@1b6d3586`；覆写它主要是给人看日志、调试器、错误消息。

```java
public String toString()
```

**返回值**：非 `null` 的字符串，默认格式是 `类名@十六进制身份哈希`；原始 `Object.toString()` 从不抛异常。

`println` 与字符串拼接遇到对象会自动调它，所以覆写一次到处受益：

<!-- doctest java/lang/Object/ObjectBasics.java#tostring -->
```java
Point t = new Point(3, 4);
System.out.println(t);
// => Point(3, 4)
System.out.println("拼接 \"值是 \" + t -> " + ("值是 " + t));
// => 拼接 "值是 " + t -> 值是 Point(3, 4)
Object plain = new Object();
String s = plain.toString();
System.out.println("默认 toString 是 类名@十六进制 的形式：" + s.startsWith("java.lang.Object@"));
// => 默认 toString 是 类名@十六进制 的形式：true
```
<!-- /doctest -->

没覆写 `toString` 的类，日志里就是 `java.lang.Object@1b6d3586` 这种没法排查的形式；` getClass().getName() + '@' + Integer.toHexString(hashCode())` 就是默认实现的全部。

**参见**

- [getClass](#getClass) —— 默认实现里类名的来源
- {{Jref java.lang.String#concat}} —— 拼接内部就是 `String` 的 concat / `StringBuilder`

### wait() {#wait}

让当前线程在这个对象的监视器上**释放锁并等待**，直到被 `notify` / `notifyAll` 唤醒、被中断或（带超时的版本）超时。三个重载的差别只在等多久：

```java
public final void wait() throws InterruptedException

public final void wait(long timeoutMillis) throws InterruptedException

public final void wait(long timeoutMillis, int nanos) throws InterruptedException
```

**通用规则**

- **必须持有这个对象的锁**：在 `synchronized(obj)` 里才能调 `obj.wait()`，否则抛 `IllegalMonitorStateException`。
- **进入 `wait` 就释放锁**：别的线程可以拿到锁干活，`wait` 醒来时要**重新竞争**才继续。
- **醒来要重新检查条件**：`wait` 可能**虚假唤醒**（没人 notify 也醒），所以条件必须写进 `while` 循环，醒了再查一遍：

```java
synchronized (lock) {
    while (!条件成立) {          // 永远是 while，不是 if
        lock.wait();
    }
    // 条件成立，干活
}
```

**不持锁就调用**

<!-- doctest java/lang/Object/ObjectWait.java#wait-illegal-monitor -->
```java
final Object lock = new Object();
boolean waitThrew = false;
try {
    lock.wait();
} catch (IllegalMonitorStateException e) {
    waitThrew = true;
}
System.out.println("不持锁就调 wait()，抛 IllegalMonitorStateException：" + waitThrew);
// => 不持锁就调 wait()，抛 IllegalMonitorStateException：true
boolean notifyThrew = false;
try {
    lock.notify();
} catch (IllegalMonitorStateException e) {
    notifyThrew = true;
}
System.out.println("不持锁就调 notify()，同样抛 IllegalMonitorStateException：" + notifyThrew);
// => 不持锁就调 notify()，同样抛 IllegalMonitorStateException：true
```
<!-- /doctest -->

**三个重载的真实签名**

无参版和纳秒版直接看签名；毫秒版用稳定事实描述（JDK 21 起 `native` 修饰被移除，签名文本在 JDK 间有差异，这里不打印它）：

<!-- doctest java/lang/Object/ObjectWait.java#wait-signature -->
```java
Method w0 = Object.class.getDeclaredMethod("wait");
Method w1 = Object.class.getDeclaredMethod("wait", long.class);
Method w2 = Object.class.getDeclaredMethod("wait", long.class, int.class);
System.out.println(w0.toGenericString());
// => public final void java.lang.Object.wait() throws java.lang.InterruptedException
System.out.println("wait(long) 的参数：" + w1.getParameterTypes()[0].getSimpleName()
        + "（毫秒），final 修饰：" + Modifier.isFinal(w1.getModifiers()));
// => wait(long) 的参数：long（毫秒），final 修饰：true
System.out.println(w2.toGenericString());
// => public final void java.lang.Object.wait(long,int) throws java.lang.InterruptedException
```
<!-- /doctest -->

**日常代码别直接用它**

`wait` / `notify` 是监视器模型的底层原语，正确使用要同时处理好锁、条件、虚假唤醒和中断。`java.util.concurrent` 里的 `BlockingQueue`、`Condition`、`CountDownLatch` 封装了同一套能力，出错的余地小得多。

#### 逐重载说明

**Object.wait()**

<span id="wait-void"></span>

```java
public final void wait() throws InterruptedException
```

无限期等待，只能被 `notify` / `notifyAll` 或中断唤醒。上面握手示例用的就是它。

**Object.wait(long timeoutMillis)**

<span id="wait-long"></span>

```java
public final void wait(long timeoutMillis) throws InterruptedException
```

最多等 `timeoutMillis` 毫秒，没人唤醒也会自己回来——所以醒来**必须**重新检查条件，不能默认"醒了就是被通知了"：

<!-- doctest java/lang/Object/ObjectWait.java#wait-timeout -->
```java
Object lock3 = new Object();
long t0 = System.nanoTime();
synchronized (lock3) {
    lock3.wait(50);      // 最多等 50ms，没人 notify 也会自己醒来
}
long elapsed = (System.nanoTime() - t0) / 1_000_000;
System.out.println("等满了吗（40ms <= 实际耗时 < 5000ms）：" + (elapsed >= 40 && elapsed < 5000));
// => 等满了吗（40ms <= 实际耗时 < 5000ms）：true
```
<!-- /doctest -->

`timeoutMillis` 为 `0` 表示无限期；负数抛 `IllegalArgumentException`。

**Object.wait(long timeoutMillis, int nanos)**

<span id="wait-long-int"></span>

```java
public final void wait(long timeoutMillis, int nanos) throws InterruptedException
```

带纳秒补充的超时：实际等待时间约为 `timeoutMillis + nanos`（`nanos` 在 `[0, 999999]` 之外抛 `IllegalArgumentException`）。粒度上很少有系统能精确到纳秒，JVM 只保证**至少**等满要求的时间。

**参见**

- [notify](#notify) / [notifyAll](#notifyAll) —— 唤醒的另一侧
- [Thread](../Thread/index.md) —— 线程本体的协作 API（`join` / `sleep`）

## 版本兼容性

`Object` 从 JDK 1.0 就有（与语言同龄），12 个成员全部从 1.0 起提供：

{{Compat java.lang.Object}}

{{MemberCompat java.lang.Object}}

## 参见

- [equals](#equals) / [hashCode](#hashCode) / [toString](#toString) —— 必须一起理解的三个契约
- [wait](#wait) / [notify](#notify) / [notifyAll](#notifyAll) —— 监视器原语，日常优先 `java.util.concurrent`
- [String](../String/index.md) —— 把 `equals` / `hashCode` / `toString` 全部覆写的标准示范
- [`java.lang`](../index.md) —— 本包全部类型
