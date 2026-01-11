Problem 1: Algorithm Properties and Correctness

a)Evaluation of Algorithms using Fundamental Properties
Algorithm A
Input:
temperature[1…n], integer n → Well-defined
Output:
average → Single, clear output
Definiteness:
Each step is clear and unambiguous 
Finiteness:
Loop runs from 1 to n and stops 
Effectiveness:
Uses basic arithmetic and looping 
Algorithm A satisfies all five fundamental properties.

Algorithm B
Input:
temperature[1…n], integer n
Output:
sum (intended as average)
Definiteness:
Steps are clear, but logic is flawed
Finiteness:
Both loops terminate 
Effectiveness:
Uses basic operations
Algorithm B satisfies structural properties but fails correctness, so it is not a valid algorithm.

b) Step-by-Step Execution
Input
temperatures = [20, 25, 22, 24, 21]
n = 5
Algorithm A Execution
total = 0
i=1 → total = 20
i=2 → total = 45
i=3 → total = 67
i=4 → total = 91
i=5 → total = 112
average = 112 / 5 = 22.4
Correct Output: 22.4

Algorithm B Execution
sum = 20
i=2 → sum = 45
i=3 → sum = 67
i=4 → sum = 91
i=5 → sum = 112

i=1 → sum = 112 / 5 = 22.4
i=2 → sum = 22.4 / 5 = 4.48
i=3 → sum = 4.48 / 5 = 0.896
i=4 → sum = 0.896 / 5 = 0.1792
i=5 → sum = 0.1792 / 5 = 0.03584
Incorrect Output: 0.03584

c) Logical Error in Algorithm B
Error: The algorithm divides the sum by n repeatedly inside a loop instead of dividing once.
Violated Principle: Associativity of division does NOT hold
Result: Repeated division causes exponential reduction of value.

d) Comparison of Algorithms
Criterion	     Algorithm A	              Algorithm B
Simplicity	    Simple & clear	        Unnecessarily complex
Correctness	    Always correct	            Incorrect
Efficiency	         O(n)	                    O(n^2)
Reliability	        High                         Low
Recommended for Production: Algorithm A, because Correct for all valid inputs, Simple Efficient, reliable and maintainable.

e) Test Strategy (Minimum 5 Test Cases)
Test Case	            Input	            Expected Output
Normal case	        [20,25,22,24,21], n=5	    22.4
Single value	            [30], n=1	        30
Zero days	                 [], n=0	       Error
Negative temps	        [-5, -10, -3], n=3  	-6
Mixed values	        [10, -5, 15], n=3	    6.67
These tests ensure correctness, robustness, and edge-case handling.
