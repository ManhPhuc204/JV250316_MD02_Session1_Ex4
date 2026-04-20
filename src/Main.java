//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Nhập tử 1: ");
    int a = Integer.parseInt(sc.nextLine());
    System.out.println("Nhập mẫu 1: ");
    int b = Integer.parseInt(sc.nextLine());
    System.out.println("Nhập tử 2: ");
    int c = Integer.parseInt(sc.nextLine());
    System.out.println("Nhập mẫu 2");
    int d = Integer.parseInt(sc.nextLine());
    int tongTu = a*d + b*c;
    int mauChung = b*d;
    System.out.printf("Kết quả tổng của 2 phân số là: %d/%d",tongTu,mauChung);
}
