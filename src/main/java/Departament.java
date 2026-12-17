import java.util.List;
import java.util.Objects;

public class Departament {
    private List<Person> members;
    private Person boss;

    public Departament(List<Person> members, Person boss) {
        this.members = members;
        this.boss = boss;
    }

    public void addMember(Person member) {
        if (members.contains(member)) {
            System.out.println("Ya es miembro del departamento");
        } else {
            System.out.println("Añadido con exito");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Departament that = (Departament) o;
        return Objects.equals(members, that.members);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(members);
    }

    public List<Person> getMembers() {
        return members;
    }

    public Person getBoss() {
        return boss;
    }

    public void setMembers(List<Person> members) {
        this.members = members;
    }

    public void setBoss(Person boss) {
        this.boss = boss;
    }

    public void printInfo() {
        System.out.println("boss: " boss.toString() + "\n");

        members.stream().forEach( m->System.out.println(m.toString() + "\n"));
    }




}
