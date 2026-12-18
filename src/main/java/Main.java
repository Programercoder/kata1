public class Main {
    public void main() {
        Person pepe = new Person("pepe", 40);
        Person pedro = new Person("pedro", 45);
        Person maria = new Person("maria", 23);

        Department department = new Department(pepe);

        department.addMember(pedro);
        department.addMember(maria);

        department.printInfo();

    }
}
