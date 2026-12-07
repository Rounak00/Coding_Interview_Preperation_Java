//Print 1-N, N-1 -> not needed;
//Tail Recursion : A recursion is called tail recursion when the recursive call is the last operation performed by the function.
//Backtracking  means: 1. Make a choice. 2. Explore that choice recursively. 3. Undo the choice. 4. Try another possibility.

//1. sum of first n natural numbers -> done
// 2. Palindrome check using recursion ->
static boolean isPalindrome(String str, int start, int end) {
    if (start >= end) {
        return true;
    }
    return (str.charAt(start) == str.charAt(end))
            && isPalindrome(str, start + 1, end - 1);
}


//3. sum of digits
static int sumOfDigits(int n) {
    if (n == 0) {
        return 0;
    }
    return (n % 10) + sumOfDigits(n / 10);
}

//4. Rope cutting problem TC:O(3^n)
static int maxPieces(int n, int a, int b, int c) {
    if (n == 0) { return 0; }
    if (n < 0) { return -1; }
    int res = Math.max(
        maxPieces(n - a, a, b, c),
        Math.max(
            maxPieces(n - b, a, b, c),
            maxPieces(n - c, a, b, c)
        )
    );
    if (res == -1) { return -1; }
    return res + 1;
}
//5. Generate subset -> will do in advance DSA