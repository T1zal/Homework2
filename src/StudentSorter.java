public class StudentSorter {

    public static void studentsSort(String[] students) {
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - 1 - i; j++) {
                if (students[j].compareTo(students[j + 1]) > 0) {
                    String temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        String[] students = {"Anna", "Bob", "Charlie", "Dave", "Alex"};
        studentsSort(students);

        for (String s : students) {
            System.out.println(s);
        }
    }
}
