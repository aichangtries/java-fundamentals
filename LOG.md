# Engineering Log

## Day 1: Dec 16
**Shipped:** TECH-101 (workstation), TECH-102 (HelloBank)

**Learned:**
- What `javac` does: Compiles and turns the code into a bytecode
- What `java` does: The JVM runs the bytecode and with a terminal
- What PATH is: The destination or a list of doors you have to go through to get to a specific location (file)
- Why `double` is risky for money: Does not exactly produce the expected result because of the repeating decimals

**What broke and how I fixed it:**
- The double data type did not align with the expected results so I used the printf formatting. iNstead of showing 1250.50, it only showed 1250.5 so I used printf.

## Day 2: Dec 17
**Shipped:** TECH-103 (HackerRank warm-ups)

**Learned:**
- Why `nextLine()` returned an empty string after `nextDouble()`: A scanner has a virtual cursor and reads only until before the next \n which nextLine() is able to skip. nextDouble() and nextInt() don't consume the \n
- Why `N % 2 == 1` fails for negative numbers: It fails because odd negative numbers will not always equal exactly to 1 like -3. Only positive numbers are applicable.

**What broke and how I fixed it:**
- N % 2 == 1 worked for the specific situation but was not at all applicable for numbers like -3 which will equal to -1