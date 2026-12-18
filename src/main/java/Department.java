import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Department {
    private Person boss;
    private List<Person> members;

    public Department(Person person) {
        this.boss = person;
        this.members = new ArrayList<>();
    }

    public Person getBoss() {
        return boss;
    }

    public List<Person> getMembers() {
        return members;
    }

    public void setBoss(Person boss) {
        this.boss = boss;
    }

    public void setMembers(List<Person> members) {
        this.members = members;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(members, that.members);
    }

    @Override
    public String toString() {
        return "Department{" +
                "Person='" + boss + '\'' +
                ", members=" + members +
                '}';
    }

    public void printInfo(){
        System.out.println("boss: " + boss.toString() + "\n");
        members.stream().forEach(n->System.out.println(n.toString() + "\n"));
    }

    public void addMember(Person person){
        if (members.contains(person)){
            System.out.println("El miembro ya esta en el grupo");
        } else {
            members.add(person);
            System.out.println("Miembro añadido con exito");
        }
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(members);
    }
}
