import kotlin.random.Random
import kotlin.math.PI

fun circleArea(radius: Double) = PI * radius * radius
// expression body
fun grade(mark: Int) = when (mark) {
    in 0..39   -> "Fail"
    in 40..69  -> "Pass"
    in 70..100 -> "Distinction"
    else       -> "?"
}
// block body
fun grade(mark: Int): String {
    when (mark) {
        in 0..39   -> return "Fail"
        in 40..69  -> return "Pass"
        in 70..100 -> return "Distinction"
        else       -> return "?"
    }
}

fun rollDie(sides: Int) {
    if (sides in setOf(4, 6, 8, 10, 12, 20, 100)) {
        println("Rolling a d$sides...")
        val result = Random.nextInt(1, sides + 1)
        println("You rolled $result")
    }
    else {
        println("Error: cannot have a $sides-sided die")
    }
}

fun main() {
    println("Hello, ${World.get()}!")
    rollDie(100)
    println(circleArea(4.0))
}

fun greet(target: String = "World") {
    println("Hello $target!")
}

/*
greet()        // prints Hello World!
greet("Joe")   // prints Hello Joe!
*/

fun processCsvFile(filename: String, skip: Int = 0, separator: Char = ',') {
    println("CSV PROCESSED")
}

/*
processCsvFile("data.csv")
processCsvFile("data.csv", skip=10)
processCsvFile("data.csv", separator='|')
processCsvFile("data.csv", skip=5, separator=':')
*/


/*
New template
import kotlin.random.Random
import kotlin.system.exitProcess
fun main(args: Array<String>) {
	val iteration = args.size
	
	if (iteration > 0) {
		val arr = arrayOf("","")
    		var xVals = true
		for (i in 0..iteration) {
			var parsedVal = ""
			try {
				val ParsedVal = ""
			} catch (nfe: NumberFormatException) {
			
			}
		}
	}
	else {
		println("No [] entered! [] required on command line!")
		exitProcess(1)
	}
}

*/

/*
Extension functions
- a function that we ‘plug in’ to an existing data type in order to extend its capabilities in some way.
-> in other languages we would achieve this by using inheritance to create a specialized version of an existing type
 |-> The desired behaviour would be implemented as a member function (method) of this new type
 |-> kotlin supports methods, but has the easier alternative: extension functions
    -> which is useful when all we want to do is add a small piece of functionality to an existing type
    -> Also, some types will explicitly deny us permission to extend them via inheritance. 
       In such cases, extension functions are our only option for adding functionality to the type.
*/

/*
"Is this int odd or not?" check, 3 lines

    if (n % 2 != 0) {
        ...
    }

Func ver, 1 line(s)*/
fun isOdd(n: Int) = n % 2 != 0
/*
Which then becomes used:

if (isOdd(n)) {
    ...
}

3rd option tho
We could think of testing for oddness as part of the behaviour of the Int type. 
This suggests a slightly different implementation, as an extension function of Int.
This is very easy to do:
    fun Int.isOdd() = this % 2 != 0
3 steps to cause this an extension function:

1. The name of the type being extended must be used as a prefix to the function name, 
with the two names separated by the period character (i.e., Int.isOdd)

2. The parameter list is now empty, because the integer value is no longer passed in 
as a function argument; instead it is the receiver of the function call

3. Within the function body, the receiver of the call is referenced as ```this```
The extension function is then used like so:

if (n.isOdd()) {
    ...
}
    the "Int" type/library has now been extended with a new capability. You can now "ask" 
    an int value whether it is odd anywhere in your code.
*/

// Extension properties

/*
Oddness is an intrinsic quality of integers, so it would be nice if it could 
be implemented as a property of integers,  rather than requiring an explicit function call. 
This is also fairly easy to do:
*/
val Int.isOdd: Boolean get() = this % 2 != 0
/*
Differences between this and the extension function:

- We define it using val rather than fun
- We specify the property’s type (Boolean, in this case) explicitly
- We use get() to define the ‘getter function’ that retrieves the value of the property

Making isOdd an extension property rather than an extension function allows us to omit the parentheses, 
which feels simpler and more natural:

if (n.isOdd) {
    ...
}
*/
/*
* Infix notation is a particular way of calling an extension function or member function, 
in which the call operator (the dot) and the parentheses are omitted. 
This can help to make the code more readable.

You’ve already seen an example of this:

for (n in 10 downTo 1) {
    ...
}
    ->  10 downTo 1 is infix notation for the call 10.downTo(1), which invokes the downTo() extension function on the value 10,
    passing it an argument of 1. 
    This function call returns an integer progression representing the sequence 10, 9, 8, ... 2, 1.

// Infix notation
To create an infix notation, begin its definition with the keyword 
                            infix
Note, your function must: 
    Be an extension function or member function
    Have a single parameter, for which an argument is always supplied
    
// Example
Here's an extension function for strings: longerThan().
This function returns true if the receiver contains more characters than the string supplied as an argument:
    fun String.longerThan(str: String) = this.length > str.length

This function could be used on two strings a and b like so:

    if (a.longerThan(b)) {
        ...
    }

To enable the use of infix notation here, all we need to do is add the infix keyword to the start of the function definition:

infix fun String.longerThan(str: String) = this.length > str.length

Now the function call can be simplified to

if (a longerThan b) {
    ...
}
*/
