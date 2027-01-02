String s = "Hello World";

s.length();                  // 11
s.charAt(0);                 // 'H'
s.substring(1);              // "ello World"
s.substring(0, 5);            // "Hello" (end exclusive)
s.indexOf('o');              // 4 (first occurrence)
s.lastIndexOf('o');          // 7
s.contains("World");         // true
s.equals("Hello");           // false
s.equalsIgnoreCase("hello"); // false
s.toCharArray();             // convert into char[]
s.toLowerCase();
s.toUpperCase();
s.trim();                    // remove leading/trailing spaces
s.isEmpty();                 // true if length == 0
s.startsWith("He");          // true
s.endsWith("ld");            // true
s.replace('l', 'x');         // "Hexxo Worxd"
s.split(" ");                // split by space



//Important for LeetCode:
// Character to integer
char ch = '7';
int num = ch - '0';          // 7

// Integer to String
String str = String.valueOf(123);

// String to integer
int n = Integer.parseInt("123");

// Reverse a string
String rev = new StringBuilder(s).reverse().toString();