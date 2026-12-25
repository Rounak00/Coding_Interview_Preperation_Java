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

// Make a priiryt queue based on age of this class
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
offerFirst() and offerLast()
poll() // already know but remove from first
pollFirst() and pollLast()
peek()//already know but view the first
peekFirst() and peekLast()
