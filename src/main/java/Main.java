public class Main {
    static void main() {
        Person pepe = new Person("pepe",40);
        Person pedro = new Person("pedro",40);
        Person maria = new Person("maria",40);

        Department department = new Department(pepe);

        department.addMember(pedro);
        department.addMember(maria);
        department.printInfo();
    }
}
