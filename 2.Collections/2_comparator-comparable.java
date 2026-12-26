// Comparable - Comparable is an interface used to define the natural/default sorting order of a class. 
//              It has one important method: public int compareTo(T obj);
//            - java.lang.Comparable



//Comparator - Comparator is an interface used to define external/custom sorting logic.
//             Its main method is: int compare(T o1, T o2);
//             can be use, using Lambda Expressions
//           - java.util.Comparator
/*
Method	                         Purpose
comparing()	             Compare using an object field
comparingInt()	         Compare using an int field
comparingDouble()	     Compare using a double field
reversed()	             Reverse sorting order
thenComparing()	         Add another sorting condition
naturalOrder()	         Natural ascending order
reverseOrder()	         Natural descending order
nullsFirst()	         Place null values first
nullsLast()	             Place null values last
*/



// Comparable Example
/*
Return value	     Meaning
Negative	     this comes before other
Zero	         Both are equal in sorting order
Positive	     this comes after other
*/
class Student implements Comparable<Student> {
    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.id, other.id);
        // return this.age-other.age;
        //return this.name.compareTo(other.name);
        // Boolean.compare() / Float.compare() / Double.compare();
    }
}


// Comparator Example
Comparator<Student> sortByAge = new Comparator<Student>() {
    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.age, s2.age);
    }
};
students.sort(sortByAge);

// Modern Comparator syntax (Lambda)
Comparator<Student> sortByAge = (s1, s2) -> Integer.compare(s1.age, s2.age);
// or directly
students.sort((s1, s2) -> Integer.compare(s1.age, s2.age));


// with multi conditions, if else and channing both
Comparator<Student> customSort = (s1, s2) -> {
    // First compare ages.
    if (s1.age != s2.age) {
        return Integer.compare(s1.age, s2.age);
    }
    // If ages are equal, compare marks:
    return Integer.compare(s2.marks, s1.marks);
}
//or,
Comparator<Student> customSort =
        Comparator.comparingInt((Student s) -> s.age)
                .thenComparing(
                    Comparator.comparingInt(
                        (Student s) -> s.marks
                    ).reversed()
                );



//Important Methods
Method	                          Purpose
compareTo()	                Compare objects using Comparable
compare()	                Compare objects using Comparator
Collections.sort(list)	    Sort using natural ordering
list.sort(comparator)	    Sort using custom ordering
Comparator.comparing()	    Sort using a property
thenComparing()	            Add a secondary sorting condition
reversed()	                Reverse sorting order
Comparator.comparingInt()	Compare integer properties

//Note Note : -> TreeSet and TreeMap use comparison results to determine ordering and uniqueness.