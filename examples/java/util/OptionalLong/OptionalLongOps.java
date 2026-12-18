import java.util.NoSuchElementException;
import java.util.OptionalLong;
import java.util.function.LongSupplier;

/** OptionalLong 的成员示例：创建、判断、取值、默认值、异常与比较 */
public class OptionalLongOps {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("overview");
        OptionalLong count = OptionalLong.of(42L);
        System.out.println("有值: isPresent=" + count.isPresent() + "，getAsLong=" + count.getAsLong());
        OptionalLong missing = OptionalLong.empty();
        System.out.println("空值: isPresent=" + missing.isPresent() + "，orElse=" + missing.orElse(-1L));
        final StringBuilder overviewSeen = new StringBuilder();
        count.ifPresent(v -> overviewSeen.append(v));
        missing.ifPresent(v -> overviewSeen.append("不该执行"));
        System.out.println("ifPresent 收到: " + overviewSeen);

        section("empty");
        OptionalLong emptyA = OptionalLong.empty();
        OptionalLong emptyB = OptionalLong.empty();
        System.out.println("isPresent: " + emptyA.isPresent());
        System.out.println("两个 empty 用 equals 比较: " + emptyA.equals(emptyB));
        String gotEmpty;
        try {
            gotEmpty = "getAsLong: " + emptyA.getAsLong();
        } catch (NoSuchElementException e) {
            gotEmpty = "getAsLong 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
        }
        System.out.println(gotEmpty);

        section("of");
        OptionalLong ofValue = OptionalLong.of(1234567890123L);
        System.out.println("isPresent: " + ofValue.isPresent() + "，值: " + ofValue.getAsLong());
        OptionalLong zero = OptionalLong.of(0L);
        System.out.println("0 也是「有值」: " + zero.isPresent() + "，getAsLong: " + zero.getAsLong());
        OptionalLong min = OptionalLong.of(Long.MIN_VALUE);
        System.out.println("Long.MIN_VALUE 也能包装: " + min.getAsLong());

        section("is-present");
        OptionalLong ispPresent = OptionalLong.of(1L);
        OptionalLong ispAbsent = OptionalLong.empty();
        System.out.println("of(1).isPresent() -> " + ispPresent.isPresent());
        System.out.println("empty().isPresent() -> " + ispAbsent.isPresent());
        System.out.println("能安全取值吗: " + (ispPresent.isPresent() ? "可以" : "不可以"));

        section("get-as-long");
        OptionalLong getPresent = OptionalLong.of(3L);
        System.out.println("有值: " + getPresent.getAsLong());
        OptionalLong getMissing = OptionalLong.empty();
        String gotGet;
        try {
            gotGet = "返回: " + getMissing.getAsLong();
        } catch (NoSuchElementException e) {
            gotGet = "空时抛 " + e.getClass().getName() + "，消息: " + e.getMessage();
        }
        System.out.println(gotGet);

        section("if-present");
        OptionalLong ifpPresent = OptionalLong.of(2L);
        final StringBuilder ifpSeen = new StringBuilder();
        ifpPresent.ifPresent(v -> ifpSeen.append(v));
        System.out.println("有值: 回调收到 " + ifpSeen);
        OptionalLong ifpEmpty = OptionalLong.empty();
        ifpEmpty.ifPresent(v -> ifpSeen.append("不该执行"));
        System.out.println("空值: 回调后的内容仍是 " + ifpSeen);
        String ifpNullGot = "没有抛异常";
        try {
            ifpPresent.ifPresent(null);
        } catch (NullPointerException e) {
            ifpNullGot = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("有值时传 null consumer: " + ifpNullGot);
        String ifpEmptyNull = "没有抛异常";
        try {
            ifpEmpty.ifPresent(null);
        } catch (NullPointerException e) {
            ifpEmptyNull = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("空值时传 null consumer: " + ifpEmptyNull);

        section("or-else");
        OptionalLong orPresent = OptionalLong.of(7L);
        OptionalLong orAbsent = OptionalLong.empty();
        System.out.println("有值: " + orPresent.orElse(0L));
        System.out.println("空值: " + orAbsent.orElse(0L));
        System.out.println("空值时换一个默认值: " + orAbsent.orElse(-1L));

        section("or-else-get");
        final int[] ogCalls = {0};
        LongSupplier supplier = () -> {
            ogCalls[0]++;
            return -1L;
        };
        OptionalLong ogPresent = OptionalLong.of(5L);
        OptionalLong ogAbsent = OptionalLong.empty();
        long ogGotPresent = ogPresent.orElseGet(supplier);
        System.out.println("有值: 结果 " + ogGotPresent + "，supplier 调用 " + ogCalls[0] + " 次");
        long ogGotAbsent = ogAbsent.orElseGet(supplier);
        System.out.println("空值: 结果 " + ogGotAbsent + "，supplier 调用 " + ogCalls[0] + " 次");
        String ogGotNull;
        try {
            ogGotNull = "结果 " + ogAbsent.orElseGet(null);
        } catch (NullPointerException e) {
            ogGotNull = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
        }
        System.out.println(ogGotNull);
        OptionalLong ogPresentNull = OptionalLong.of(8L);
        String ogWithNull = "没有抛异常";
        try {
            ogWithNull = "结果 " + ogPresentNull.orElseGet(null);
        } catch (NullPointerException e) {
            ogWithNull = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("有值传 null supplier: " + ogWithNull);

        section("or-else-throw");
        OptionalLong otPresent = OptionalLong.of(9L);
        System.out.println("有值: " + otPresent.orElseThrow(IllegalStateException::new));
        OptionalLong otAbsent = OptionalLong.empty();
        String otMsg;
        try {
            otAbsent.orElseThrow(() -> new IllegalStateException("缺少计数"));
            otMsg = "没有抛异常";
        } catch (IllegalStateException e) {
            otMsg = "空值抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
        }
        System.out.println(otMsg);
        String otNullMsg;
        try {
            otAbsent.orElseThrow(null);
            otNullMsg = "没有抛异常";
        } catch (NullPointerException e) {
            otNullMsg = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
        }
        System.out.println(otNullMsg);

        section("equals");
        OptionalLong eqAbsent1 = OptionalLong.empty();
        OptionalLong eqAbsent2 = OptionalLong.empty();
        System.out.println("两个空值: " + eqAbsent1.equals(eqAbsent2));
        OptionalLong eqPresent1 = OptionalLong.of(1L);
        OptionalLong eqPresent2 = OptionalLong.of(1L);
        System.out.println("相同值: " + eqPresent1.equals(eqPresent2));
        System.out.println("不同值: " + eqPresent1.equals(OptionalLong.of(2L)));
        System.out.println("有值与空值: " + eqPresent1.equals(eqAbsent1));
        System.out.println("与其他类型: " + eqPresent1.equals(Long.valueOf(1L)));
        System.out.println("与 null: " + eqPresent1.equals(null));

        section("hash-code");
        OptionalLong hcPresent = OptionalLong.of(1L);
        System.out.println("有值: " + hcPresent.hashCode() + "，与 Long.hashCode(1L) 相同: "
                + (hcPresent.hashCode() == Long.hashCode(1L)));
        System.out.println("相同值的两个实例哈希一致: "
                + (hcPresent.hashCode() == OptionalLong.of(1L).hashCode()));
        OptionalLong hcAbsent = OptionalLong.empty();
        System.out.println("空值: " + hcAbsent.hashCode());

        section("to-string");
        OptionalLong tsPresent = OptionalLong.of(42L);
        OptionalLong tsAbsent = OptionalLong.empty();
        System.out.println("有值: " + tsPresent);
        System.out.println("空值: " + tsAbsent);
        System.out.println("都不为空串: " + (!tsPresent.toString().isEmpty() && !tsAbsent.toString().isEmpty()));
        System.out.println("两者不同: " + !tsPresent.toString().equals(tsAbsent.toString()));
    }
}
