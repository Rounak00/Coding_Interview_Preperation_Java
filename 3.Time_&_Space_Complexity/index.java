// Asymptotic Analysis (Theoritical and mathematical analysis)
// Order of growth of time 


// Cases 
-> Best[omega Ω], Average[Theta θ], Worst[Big O] (we use most time)
constant -> O(1)
linear -> O(n)
Logarithmic -> O(log n)
Quadrtic ->O(n^2)	
Cubic -> O(n^3)	
Exponential -> O(2^n), O(3^n)
Factorial -> O(n!)


//Demo for loops specially for O(√n) and O(log n)
for (int i = 1; i * i <= n; i++) {    System.out.println(i); } -> (√n)

for (int i = n; i > 1; i /= 2) { System.out.println(i); } -> (log n)

for (int i = 1; i < n; i *= 2) { System.out.println(i); } -> (log n)



//Strivers Time and space complexity

Time Complexity -> Already clear 
Space Complexity -> Auxilary Space Complexity (space to take solve problem) + Input Space = Space Complexity

Normally in server
1s = 10^8 operations