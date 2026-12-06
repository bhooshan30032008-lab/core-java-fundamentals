package Unit1_To_3;

public class EXP6_Q4 {
interface Confidential {
}

static class PersonalDocument {
    String name;

    PersonalDocument(String name) {
        this.name = name;
    }
}

static class CompanyDocument implements Confidential {
    String name;

    CompanyDocument(String name) {
        this.name = name;
    }
}

static class GovernmentDocument implements Confidential {
    String name;

    GovernmentDocument(String name) {
        this.name = name;
    }
}

public static class Main {
    public static void main(String[] args) {

        Object[] documents = {
            new PersonalDocument("Personal Letter"),
            new CompanyDocument("Company Report"),
            new GovernmentDocument("Government File")
        };

        for (Object document : documents) {

            if (document instanceof Confidential) {
                System.out.println(
                    document.getClass().getSimpleName() +
                    " is Confidential"
                );
            } else {
                System.out.println(
                    document.getClass().getSimpleName() +
                    " is Not Confidential"
                );
            }
        }
    }
}
}
