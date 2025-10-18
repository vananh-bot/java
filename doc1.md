# Buổi 1: Java
## I. Tổng quan về Java 
### 1. Ngôn ngữ java là gì?
* Java là ngôn ngữ lập trình bậc cao, hướng đối tượng, được phát triển bởi Sun Microsystems (nay thuộc Oracle).
### 2. Lí do ra đời của Java
**Java** ra đời năm **1995**, nhằm giải quyết các vấn đề của C/C++:
* C/C++ phụ thuộc vào nền tảng → Java tạo ra JVM để code chạy được mọi nơi.
* C/C++ dễ lỗi về bộ nhớ (con trỏ, giải phóng thủ công) → Java có Garbage Collector tự động quản lý bộ nhớ.
* Java hỗ trợ lập trình hướng đối tượng rõ ràng, dễ bảo trì và mở rộng.
### 3. Cách Java hoạt động, điều gì xảy ra khi chạy code Java (.java)
Quá trình hoạt động của Java gồm *4 bước* chính:
1. **Viết mã nguồn:** file *Main.java*
2. **Biên dịch:**
```css
javac Main.java
```
→ tạo ra file bytecode *Main.class*
3. **Chạy chương trình:**
```css
java Main
```
JVM đọc *file .class*, dịch **bytecode** sang mã máy thật để thực thi.
4. **JVM (Java Virtual Machine)** chịu trách nhiệm chạy chương trình, quản lý bộ nhớ, và bảo mật.
### 4. Cấu trúc 1 chương trình Java
Một chương trình Java thông thường gồm các phần sau:
```java
// 1. Khai báo package (tùy chọn)
package com.example.demo;
// 2. Import các thư viện cần dùng (tùy chọn)
import java.util.Scanner;
// 3. Khai báo class chính

public class HelloWorld {
    // 4. Hàm main() — điểm bắt đầu của chương trình
    public static void main(String[] args) {
        // 5. Các câu lệnh trong thân hàm main
        System.out.println("Hello PROPTIT");
    }
}
```
### 5. Package là gì?
**Package** là cách Java nhóm ***các lớp (class)*** có liên quan vào cùng một gói để dễ quản lý và tránh trùng tên.
Ví dụ:
```java
package com.example.demo; //Tên package
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from package!");
    }
}
```
Các class trong cùng package có thể dễ dàng truy cập nhau.
## II. Syntax cơ bản:
### 1. Khai báo biến nguyên thủy:
|Kiểu dữ liệu| Kích thước |Ví dụ                 |
|--------|--------------|-----------------|
|    int     |    4 byte          |      int a=10;           |
|    double    |       8 byte       |       double pi=3.14;        |
|      char  |     2 byte         | char c='A';                 |
|     boolean  |  1 bit              |      boolean ok=true;      |

### 2. Vòng lặp:
```java
for (int i = 1; i <= 5; i++) {
    System.out.println("i = " + i);
}
int j = 1;
while (j <= 3) {
    System.out.println("Hello");
    j++;
}
```
### 3.Câu lệch rẽ nhánh 
```java
int x = 10;
if (x > 0) {
    System.out.println("Số dương");
} else if (x < 0) {
    System.out.println("Số âm");
} else {
    System.out.println("Bằng 0");
}
```
### 4.Mảng trong Java
``` java
int[] arr = {1, 2, 3, 4, 5};
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```
## III. Tổng quan về Class và Object

### 1. Class (lớp)
* Là khuôn mẫu để tạo ra các đối tượng (object).
```java
public class Student {
    String name;
    int age;
    // Constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // Method
    public void showInfo() {
        System.out.println(name + " - " + age);
    }
}
```
### 2. Object (đối tượng)
```java
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("An", 20);
        s1.showInfo();
    }
}

```
### 3. Từ khóa *this*
* **this** đại diện cho đối tượng hiện tại trong class.
```java
public class Student {
    String name;
    public Student(String name) {
        this.name = name; // phân biệt giữa biến của class và biến truyền vào
    }
}
```
### 4. Constructor
*Là hàm khởi tạo, tự động chạy khi tạo đối tượng.
```java
public Student(String name) {
    this.name = name;
}
```
### 5. Access modifier (phạm vi truy cập)
|  Từ khóa  |Phạm vi truy cập   |
|---|---|
|  public  |mọi nơi    |
|  protected | trong cùng package haocj lớp con   |
|  (default) |  Trong cùng package |
|  private |  Chỉ trong class đó  |
### 6. Getter và Setter
* Dùng để lấy và gán giá trị cho thuộc tính private.
```java
public class Person {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
```
### 7. Từ khóa static
* static thuộc về class, không thuộc về riêng đối tượng nào.
```java
public class MathUtil {
    static int sum(int a, int b) {
        return a + b;
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println(MathUtil.sum(3, 4)); // không cần tạo đối tượng
    }
}
```
