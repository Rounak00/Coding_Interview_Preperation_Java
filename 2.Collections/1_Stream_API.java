// /Stream API is a feature introduced in Java 8 that allows us to process data from collections in a declarative way.
// import java.util.stream.*; [import differently like if you import "java.util.*" stream will not come]
/*
Instead of writing loops manually, we can use methods such as:
- filter() - Filter elements.
- map() - Transform elements.
- sorted() - Sort elements.
- distinct() - Remove duplicates.
- reduce() - Combine elements.
- collect() - Convert results into a collection.
- flatMap() - Nexted collections
- limit() -	Take first N elements	
- skip() -	Skip first N elements	
- peek() -	Inspect elements	
*/


// Example one 
// Without Stream API:
List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
for(int x : list) {
    if(x > 20) {
        System.out.println(x);
    }
}


// With Stream API:
List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
list.stream()
    .filter(x -> x > 20)
    .forEach(System.out::println);



//Example two
List<Integer> result = list.stream()
        .filter(x -> x > 10)
        .map(x -> x * 2)
        .sorted()
        .collect(Collectors.toList());



// How does Stream API work?
A Stream pipeline generally has three stages.
1. Source
Collection, Array, etc.
list.stream()
       |
2. Intermediate Operations
Filter, map, sorted, distinct...
filter().map().sorted()
       |
3. Terminal Operation
forEach, collect, count, reduce...
collect()



//flatMap()
List<List<Integer>> nums = Arrays.asList(
    Arrays.asList(1, 2),
    Arrays.asList(3, 4),
    Arrays.asList(5, 6)
);

nums.stream()
    .flatMap(List::stream)
    .forEach(System.out::println); // 1 2 3 4 5 6



//Terminal Operations we also have some terminal operators like Collect and foreach
Method	             Purpose
forEach()	     Iterate elements
collect()	     Convert into collection
toList()	     Return an unmodifiable List (Java 16+)
count()	         Count elements
reduce()	     Aggregate elements
min()	         Find minimum
max()	         Find maximum
findFirst()	     Get first element
findAny()	     Get any element
anyMatch()	     Check if any element matches
allMatch()	     Check if all elements match
noneMatch()	     Check if no element matches