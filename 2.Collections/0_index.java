// Collection Frameworks
/**
 * ">" start with this means Interface
 * "-" start with this means class
 * "*" in the head means not important
 */
> Interface
- class

1. >Collection

  1.1. >List ---> -ArrayList, -LinkedList, -Stack, -Vector*
  1.2. >Set ---> -EnumSet*, -HashSet, -LinkedHashSet, -Treeset
  1.3. >Queue ---> -ArrayDeque, -LinkedList, -PriorityQueue

2. >Map --> -HashMap, -TreeMap, -LinkedHashMap, -EnumMap*, -WeakHashMap*

3. >Iterator --> >ListIterator*


/**
 * More Proper tree
 * Iterable (Interface)
│
└── Collection (Interface)
    │
    ├── SequencedCollection (Interface)
    │   │
    │   ├── List (Interface)
    │   │   ├── ArrayList (Class)
    │   │   ├── LinkedList (Class)
    │   │   └── Vector (Class) *
    │   │       └── Stack (Class) *
    │   │
    │   └── SequencedSet (Interface)
    │       └── LinkedHashSet (Class)
    │
    ├── Set (Interface)
    │   ├── HashSet (Class)
    │   ├── EnumSet (Abstract Class) *
    │   └── SortedSet (Interface)
    │       └── NavigableSet (Interface)
    │           └── TreeSet (Class)
    │
    ├── Queue (Interface)
    │   ├── PriorityQueue (Class)
    │   └── Deque (Interface)
    │       ├── ArrayDeque (Class)
    │       └── LinkedList (Class)
    │
    └── AbstractCollection (Abstract Class)


Map (Interface) [Separate hierarchy]
│
├── HashMap (Class)
├── LinkedHashMap (Class)
├── WeakHashMap (Class) *
├── IdentityHashMap (Class) *
├── EnumMap (Class) *
├── Hashtable (Class) *
│
└── SequencedMap (Interface)
    ├── LinkedHashMap (Class)
    └── SortedMap (Interface)
        └── NavigableMap (Interface)
            └── TreeMap (Class)


Iterator (Interface)
│
└── ListIterator (Interface) *


Concurrent Collections
│
├── BlockingQueue (Interface)
│   ├── ArrayBlockingQueue (Class)
│   ├── LinkedBlockingQueue (Class)
│   ├── PriorityBlockingQueue (Class)
│   ├── DelayQueue (Class)
│   └── SynchronousQueue (Class)
│
├── BlockingDeque (Interface)
│   └── LinkedBlockingDeque (Class)
│
├── ConcurrentMap (Interface)
│   ├── ConcurrentHashMap (Class)
│   └── ConcurrentSkipListMap (Class)
│
├── CopyOnWriteArrayList (Class)
├── CopyOnWriteArraySet (Class)
├── ConcurrentSkipListSet (Class)
└── ConcurrentLinkedQueue (Class)


Utility Classes (Not Collection Implementations)
│
├── Collections
├── Arrays
├── Objects
├── Comparator (Interface)
└── Comparable (Interface)
 */



//ArrayList (java.util.ArrayList)
ArrayList<Integer> a[]=new ArrayList<>();
a.add(10); //insert at end
a.add(index:1,element:20); // insert particular portion
a.addAll(newA); // insert another list
a.get(index:1);// get a index element
a.remove(index:0); // remove element by index
a.remove(Integer.valueOf(10));// remove element by value, only first occurance
a.clear()l // full empty
a.set(index:2,value:1000);//update a position
a.contains(value:20); // return true and false
a.size();//size
System.out.println(a); //it will print the array by invoking toString method by default

for(Integer ele: a) print(a); //normal print
//using iterator
Iterator<Integer>it=a.iterator();
while(it.hasNext()){print(it.next())};



// Stacks (java.utils.Stack)
Stack<Integer>st=new Stack<>();
st.push(element:10); //insert
st.push(3);
st.peek(); // top elemenet that is 3
st.pop(); //remove top 3



//Linkedlist
// can get both under Queue and List
Queue<Integer> q=new LinkedList<>();
q.offer(element:12);//add elements and return true and false
// we have add also as in false it throws error 
q.offer(13);
q.peek(); // front 12 else null
//q.element(); // return front, throw error if empty
q.poll(); // remove and return 12, else null
//q.remove() same but it also throw error

//--> all array list functions use for Linklist using List


//PriorityQueue
PriorityQueue <Inner> pq=new PriorityQueue<>();// default min heap
offer(), poll(), peek(); //[same function]

PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Comparator.reverseOrder());

// Make a prioryt queue based on age of this class
class Student {
    int age;
    String name;
    int standard;
    }
// based on this minheap -> 
PriorityQueue<Student> pq = new PriorityQueue<>(
    Comparator.comparingInt(s -> s.age)
    //Comparator.comparing(s -> s.name)
);    
// based on this max heap
PriorityQueue<Student> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(b.age, a.age)
    //Comparator.comparing((Student s) -> s.name).reversed()
);






//Dequeue (under queue)
Deque <Integer>=new ArrayDeque<>();
offer()// already know add in last
offerFirst() & offerLast()
poll() // already know but remove from first
pollFirst() & pollLast()
peek()//already know but view the first
peekFirst() & peekLast()




//SET [Duplicate not allowed]
//Hashset [No order] [All operation -> O(1)]
Set<Integer> hs=new HashSet<>();
hs.add(10);
hs.add(20);
hs.add(30);
hs.remove(10);
hs.contains(10); //T/F
hs.empty(); //T/F
hs.size(); // number
hs.clear(); //clear the test


//LinkedHashSet -> Same code only order will be insetion order
//TreeSet -> Sorted [All Operations -> O(logN)]
// if we wanna make set for a class then need to have hassCode function
class Student {
    int age;
    String name;
    int standard;

    Student(int age, String name, int standard) {
        this.age = age;
        this.name = name;
        this.standard = standard;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;

        Student s = (Student) obj;

        return age == s.age &&
               standard == s.standard &&
               name.equals(s.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, name, standard);
    }
}






//Map [key and value pair but also no key duplicate]
//Allows one null key and multiple null values.
// HashMap
Map <String, Integer> hm=new HashMap<>();
hm.put("one",1);
hm.put("two",2);
hm.put("three",3);
hm.containsKey("key"); // T/F
hm.containsValue(2);// T/F
hm.putIfAbsent("key", 10);// another better way
hm.isEmpty();
hm.clear();
hm.remove(key:"two");
// map iterate
for(Map.Entry<String, Integer> e:hm.entrySet()){ // instead entryset() can use keySet(), Values() for only keys
    print(e);
    print(e.getKey());
    print(e.getValue());
}

 map.put(str, map.getOrDefault(str, 0) + 1);//It checks whether str exists as a key in the HashMap.Increments the existing frequency by 1.

//treeMap -> Sorted based on key
//LinkedHashMap -> insertion order



//------------------------------------------------------------------------------------------------------------------------------------

// array class 
int index=Arrays.binarySearch(array, key)
Array.sort(array);
Array.fill(array, value);


//Collections class
Collections.min(list);
Collections.max(list);
Collections.frequency(list, key);
Collections.sort(list, Comparator.reverseOrder());// descendeing
Collections.sort(list); // asc
//sort a class student
class Student implements Comparable<Student>{
    int age;
    String name;
    int standard;

    Student(int age, String name, int standard) { ... }

    @Override
    public int compareTo(Student that){// 0 means both same, neg means that greater
        return this.rollNo-that.rollNo;
        // if string it will be
        //return this.name.CompareTo(that.name)
    }
}
Collections.sort(list)
// comparable only use with one filed 
// but if want multiple field 
// then we have comparator
Collections.sort(list, new Comparator<Student>(){
    @Override
    public int compare(Student o1, Student o2){
        // 0 means both same, neg means o2 greater
        return o1.name.compareTo(o2.name);
    }
})
//same in lambda
Collections.sort(list, (o1,o2)-> o1.name.compareTo(o2.name));




