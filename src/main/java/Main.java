public class Main {
    static void main() {
        Person pepe = new Person("pepe", 40);
        Person pedro = new Person("pedro", 45);
        Person maria = new Person("maria", 30);

        Department department = new Department(pepe);

        department.addMember(pedro);
        department.addMember(maria);

        department.printInfo();
    }
}
