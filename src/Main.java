//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    Programmer programmer = new Programmer();
    System.out.println("Write your name: ");
    programmer.name = sc.nextLine();
    System.out.println("Write yourn surname: ");
    programmer.surname = sc.nextLine();
    System.out.println("Write your age: ");
    programmer.age = sc.nextInt();

    System.out.println();
    System.out.println("Name: " + programmer.name);
    System.out.println("Surname: " + programmer.surname);
    System.out.println("Age: " + programmer.age);
    System.out.println("Programmer's age: " + programmer.getBirthDate());


}
