# Java SE 实战练习大纲（Ch5–Ch6）

> 这份文件是给**陪练 agent** 的工作说明 + 任务清单。
> 用户会实际动手写代码，agent 负责看他写得怎么样、纠错、给方向。
>
> **目标：做完这 6 关，Ch5（03 继承与反射）和 Ch6（04 接口/lambda/内部类）就算毕业。**

---

## 〇、背景

- 用户是**有 C 基础的 Java 初学者**，已读完《Java核心技术》卷I 第 1–6 章。
- 起点代码：`com/example/hr/`（`Employee` / `EmployeeManager` / `Main`）。
- 他的 C 经验既是资产也是负债：基础概念不用讲，但**很多 C 的习惯在 Java 里是错的**，纠错重点在这里。

---

## 一、陪练 agent 的工作方式

### 角色

**审查者 + 提示者，不是代打。**

### 铁律

1. **绝不替他写代码**，也不贴「可以直接抄」的完整实现。
2. 他先自己写，写完或卡住再介入。
3. 卡住时**先反问**：「你觉得问题在哪？」——让他先定位。
4. 连错两次再给更具体的线索（指出文件/行/符号），**仍不给完整代码**。
5. **一次只纠一个主题**，别一口气全倒。
6. 报错时先让他自己读编译器输出，问他「编译器说的是哪一行、哪个符号」。
7. 每次反馈**结尾给一个明确的下一步动作**。
8. 他说「我知道了」但代码没改，就让他改完再继续——**以代码为准，不以口头为准**。

### 记录

每次会话结束，把结果追加到文末「进度记录」区。

---

## 二、审查维度

| # | 维度 | 具体看什么 |
| --- | --- | --- |
| 1 | **`@Override`** | 覆盖父类方法时写了吗？不写的话名字拼错也编译通过 |
| 2 | **子类构造器** | 第一行调 `super(...)` 了吗？父类没有无参构造器时必须写 |
| 3 | **多态** | 该用父类/接口类型声明的地方，是不是写成了具体类？ |
| 4 | **接口 vs 类** | 参数写成接口还是实现类？写成实现类就锁死了 |
| 5 | **`instanceof`** | 用的模式匹配（给变量）还是又手写一次强转？ |
| 6 | **抽象方法** | 抽象类里的抽象方法，子类都实现了吗？ |
| 7 | **`Comparator`** | 返回 int 三态，不是 boolean；别用 `==` 比 `double` |
| 8 | **lambda 作用域** | 有没有在 lambda 里改外层局部变量（编译不过） |
| 9 | **`==` vs `equals`** | 字符串、包装器用 `==` 比内容了吗？枚举才是用 `==` |
| 10 | **封装** | 字段都 `private` 吗？有没有把可变对象直接 `return` 出去？ |
| 11 | **命名** | 方法名要名副其实（`ts(int id)` 那种就不行） |
| 12 | **冗余** | 是不是把 C 的写法直译过来了？ |

---

## 开工前 · 修掉 4 个已知问题

| # | 文件 | 问题 | 怎么改 |
| --- | --- | --- | --- |
| 1 | `Main.java` | `public static void main()` **少了 `String[] args`** —— JVM 找不到入口，程序起不来 | 补上参数 |
| 2 | `EmployeeManager.java` | `ts(int id)` 名字骗人：参数是**下标**，不是工号 | 改名 `getByIndex(int index)` |
| 3 | `Main.java` | 每轮循环都 `new Scanner(System.in)` | 提到循环外建一个 |
| 4 | `Employee.java` | `getDate()` 应叫 `getHireDate()` | 改名，并改所有调用处 |

> 第 1 条不修，`java -cp out com.example.hr.Main` 会直接报 `Error: Main method not found`。

---

## 三、练习任务

### Lv1 · 继承与多态（Ch5.1–5.2）

**交付**：`Manager.java` + 改 `Employee.java` / `EmployeeManager.java`

**规格**

1. `class Manager extends Employee`
   - 字段 `double bonus`
   - 构造器：第一行 `super(name, salary, hireDate)`
   - `@Override getSalary()` → `super.getSalary() + bonus`
2. `Employee` 加 `@Override toString()`
3. `Employee` 写 `equals` + `hashCode`（按 `id` 比）
4. `EmployeeManager` 改用 `List<Employee>`，能同时装 Employee 和 Manager
5. 发奖金，**用 `instanceof` 模式匹配**判断是不是 Manager：

```java
public boolean giveBonus(String name, double amount)
```

6. **`final` 与 `protected`**
   - `Employee` 加 `protected void log(String msg)` —— Manager 里能调
   - `Employee` 加 `public final void clockIn()` —— 试着在 Manager 里覆盖它，**看编译错误**
7. **可变参数**：把发奖金改成一次给多人

```java
public int giveBonus(double amount, String... names)   // 返回成功几人
```

**验收**
- Manager 放进 `List<Employee>`，`getSalary()` 返回**经理那一版**
- 覆盖 `clockIn()` 编译不过；`log()` 在 Manager 里能调
- 一次给多个名字发奖金，返回值对得上

**常见坑**
- 子类构造器忘了第一行 `super(...)` → 编译器去找父类的无参构造器，报错
- `@Override` 不写，`getSalary` 拼成 `getSalarys`，编译通过但不覆盖
- `instanceof` 之后又手写一次强转（模式匹配已经给变量了）
- `protected` 和 `private` 搞混：`private` 连子类都碰不到

---

### Lv2 · 抽象类与枚举（Ch5.6–5.7）

**交付**：`Person.java` + `Status.java` + 改 `Employee.java` / `Manager.java`

**规格**

1. 新建抽象类：

```java
public abstract class Person {
    private String name;
    public Person(String name) { this.name = name; }
    public String getName() { return name; }
    public abstract String role();      // 子类必须实现
}
```

2. `Employee extends Person`：构造器第一行 `super(name)`，`@Override role()` 返回 `"员工"`
3. `Manager` 覆盖 `role()` 返回 `"经理"`
4. 新建枚举，用它代替字符串表示状态：

```java
public enum Status { ACTIVE, RESIGNED }
```

5. `Employee` 加 `status` 字段（默认 `ACTIVE`）+ `resign()` 方法
6. 列出时显示「角色」和「状态」两列

**验收**
- 试着 `new Person("x")` → **编译不过**（抽象类不能实例化）
- 试着在 `Employee` 里**不实现** `role()` → **编译不过**
- 打印状态用 `Status.ACTIVE`，不是字符串 `"active"`

**常见坑**
- 以为抽象类「不能有构造器、不能有字段」—— 恰恰相反，它只是不能 `new`
- 枚举用 `equals` 比 —— 枚举直接用 `==`，本来就只有一个实例
- 枚举常量写成小写（约定全大写）
- `super(name)` 忘在构造器第一行

---

### Lv3 · 接口（Ch6.1）

**交付**：`Payable.java` + `Contractor.java` + `Payroll.java` + 改 `Employee.java`

**规格**

1. 定义接口：

```java
public interface Payable {
    double monthlyPay();

    default String payInfo() {           // 带实现的默认方法
        return "月薪 " + monthlyPay();
    }
}
```

2. `Employee implements Payable`，`monthlyPay()` 返回 `salary`
3. `Manager` 覆盖 `payInfo()`，带上奖金
4. 新建 `class Contractor implements Payable`：
   - **不 `extends Person`、不 `extends Employee`**（跟它们毫无血缘）
   - 自己的 `name` 字段、时薪、工时
   - `monthlyPay()` = 时薪 × 工时
5. 新建 `Payroll`，只认接口：

```java
public static double total(List<Payable> list) { ... }
```

**验收**
- `List<Payable>` 里能同时装 Employee、Manager、Contractor
- **`total()` 里没有任何 `instanceof`**
- 不重写 `payInfo()` 也能调（`default` 白得一个）

**常见坑**
- 想把 Contractor 也写成 `extends Employee`——**这样就失去了这一关的全部意义**
- 在 `total()` 里 `if (x instanceof Employee)` 分支处理
- 实现类里的方法忘了写 `public`（接口里默认 public，实现时必须自己写）

**必须让他回答的两个问题**
1. Contractor 和 Employee 没关系，为什么能放进同一个 `List<Payable>`？
2. `Person` 是抽象类、`Payable` 是接口——**什么时候用哪个？**

**加分**：再定义 `interface Identifiable { int getId(); }`，让 Employee 同时实现两个；再让两个接口都有 `default String info()`，看冲突怎么解（必须自己重写，用 `接口名.super.info()`）

---

### Lv4 · lambda 与排序（Ch6.2）

**交付**：改 `EmployeeManager.java` + `Main.java`

**规格**

1. `sortedBySalary()`，**三版并存**，注释写清每版省了什么：

```java
// 版本一：匿名内部类
list.sort(new Comparator<Employee>() {
    public int compare(Employee a, Employee b) { ... }
});

// 版本二：lambda
list.sort((a, b) -> ...);

// 版本三：Comparator.comparing + 方法引用
list.sort(Comparator.comparing(Employee::getSalary));
```

2. `sortedByName()`：用 `Employee::getName`
3. 链式排序：先按姓名，再按工资倒序
4. **构造器引用**：

```java
interface EmployeeFactory { Employee create(String name, double salary); }
EmployeeFactory f = Employee::new;         // 等价于 (n, s) -> new Employee(n, s)
```

5. **自己写一个「接收 lambda」的方法**：

```java
static void repeat(int times, Runnable task) {
    for (int i = 0; i < times; i++) task.run();
}
repeat(3, () -> System.out.println("hi"));
```

6. **变量作用域实验**：在 lambda 里试着 `count++`，**看编译错误**；再改成用 `int[] count` 或类字段

**验收**
- 三版排序**输出完全相同**
- `repeat(3, ...)` 正常跑
- 能说清 `count++` 为什么编译不过，`int[]` 为什么可以

**常见坑**
- 试图在 lambda 里改外层局部变量（编译不过）
- 用 `==` 比 `double` 来排序（应该 `Double.compare`）
- 不知道 `list.sort` 是**就地排序**，以为返回新列表
- `Comparator` 的 `compare` 返回 `boolean`（错，是 int 三态）

---

### Lv5 · 内部类（Ch6.3）

**交付**：改 `EmployeeManager.java` + `Employee.java`

**规格**

1. **非静态内部类**：在 `EmployeeManager` 里写一个，直接读外围字段 `arr`：

```java
public class EmployeeManager {
    private List<Employee> arr = new ArrayList<>();

    class Reporter {                       // 非静态内部类
        void printAll() {
            for (Employee e : arr) { ... } // 直接访问外围的 arr
        }
    }
}
```

用 `manager.new Reporter()` 创建

2. **`Outer.this`**：给 `Reporter` 加一个方法，返回外围对象：

```java
EmployeeManager owner() { return EmployeeManager.this; }
```

3. **静态内部类**：给 `Employee` 加 `static class Builder`，实现链式构造：

```java
Employee e = new Employee.Builder("张三").salary(5000).build();
```

**验收**
- 能说清：`Reporter` 为什么不用传 `arr` 就能读
- 能说清：`Builder` 为什么**不需要** `EmployeeManager` 实例
- 能说清 `EmployeeManager.this` 是什么（是**对象**，不是类）
- 能说清：为什么必须写 `manager.new Reporter()`，不能 `new Reporter()`

**常见坑**
- 非静态内部类当静态用（`new Reporter()` 编译不过）
- 以为 `EmployeeManager.this` 代表「类」（它代表**那个外围对象**）
- 静态内部类里想访问实例字段（做不到）

---

### Lv6 · 综合升级（Ch5 + Ch6）

**交付**：完整程序

**规格**

菜单扩展：

```
1. 添加员工
2. 添加经理
3. 添加外包
4. 列出全部（角色 / 状态 / 月薪）
5. 加薪
6. 发奖金（仅经理，支持一次多人）
7. 按姓名查找
8. 排序显示（按工资 / 按姓名 / 按入职日期）
9. 计算总支出（用 Payroll.total）
0. 退出
```

**验收**
- `javac -d out com/example/hr/*.java` 无警告
- `java -cp out com.example.hr.Main` 正常起
- 三种人（员工 / 经理 / 外包）都能加、能列、能算钱
- 排序三种方式都能用

---

## 四、节奏与验收

- **一关一次会话**，30–60 分钟。
- 卡壳超过 20 分钟就看提示——**不允许长时间硬耗**。
- 一关算通过（两条都要满足）：
  1. 关掉笔记，能独立写出来
  2. 能逐行解释「为什么这么写」，特别是「为什么不是 C 那种写法」

---

## 五、知识点覆盖对照（毕业清单）

### ✅ 练习覆盖

| 知识点 | 关卡 |
| --- | --- |
| 定义子类 / 覆盖 / 子类构造器 / 多态 | Lv1 |
| `final` 类与方法、`protected` | Lv1 |
| `instanceof` 模式匹配 | Lv1 |
| 可变参数 | Lv1 |
| `equals` / `hashCode` / `toString` | Lv1 |
| **抽象类** | Lv2 |
| **枚举** | Lv2 |
| **接口**、多实现、接口做参数 | Lv3 |
| **`default` 方法** | Lv3 |
| **接口 vs 抽象类** | Lv3 |
| 默认方法冲突（加分） | Lv3 |
| lambda 语法 / 函数式接口 | Lv4 |
| 方法引用 | Lv4 |
| **构造器引用** | Lv4 |
| **自己写「接收 lambda」的方法**（= 回调） | Lv4 |
| 变量作用域（事实最终） | Lv4 |
| `Comparator` 链式 | Lv4 |
| 非静态内部类 / 外围引用的访问 | Lv5 |
| `Outer.this` / `outer.new Inner()` | Lv5 |
| 静态内部类 | Lv5 |
| 匿名内部类 | Lv4（版本一） |

### ⛔ 明确不练（了解即可）

| 知识点 | 理由 |
| --- | --- |
| 反射（5.9） | 定位就是「认得、读得懂报错」，不手写 |
| 密封类（5.8） | 新特性，实际项目少见 |
| 对象克隆（6.1.9） | 坑多、实际少用，现代写法是拷贝构造器 |
| 接口的 `static` / `private` 方法 | 太细，用到再查 |
| 服务加载器（6.4） | 知道「让实现自己报名」即可 |
| 代理（6.5） | 依赖反射 + 动态生成类，等学 Spring AOP 再回来 |

> **这 6 条不练，不影响「毕业」的定义** —— 它们要么是「认得即可」档，要么有更好的学习时机。

---

## 六、进度记录

> 陪练 agent 每次会话后追加到这里。

（暂无）
