import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Department {
    private Person boss;
    private List<Person> members;

    public Department(Person boss) {
        this.boss = boss;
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
    public String toString() {
        return "Department{" +
                "boss=" + boss +
                ", members=" + members +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(members, that.members);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(members);
    }

    public void addMember(Person member) {
        if (members.contains(member)){
            System.out.println("El miembro ya es parte del departamento");
        } else {
            members.add(member);
            System.out.println("El miembro se ha añadido exitosamente");
        }

    }

    public void printInfo(){
        System.out.println("boss: " + boss.getName() + "\n");
        members.stream().forEach(n -> System.out.println(n.toString() + "\n"));
    }


}
