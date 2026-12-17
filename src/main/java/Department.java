import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Department {
    private Person boss;
    private List <Person> members;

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

    public void addMember(Person member) {
        if (members.contains(member)){
            System.out.println("Ya es miembro del departamento");
        }  else {
            members.add(member);
            System.out.println("Miembro añadido con exito");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(boss, that.boss);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(boss);
    }

    public void printInfo(){
        System.out.println("boss: " + boss.toString()+ "\n");
        members.stream().forEach(n -> System.out.println(n.toString() + "\n"));
    }
}
