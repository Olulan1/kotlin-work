// Task 5.5: main program
import kotlin.random.Random
import kotlin.system.exitProcess

fun main(args: Array<String>) {
	if (args.size == 2) {
		// println(args[0])
    		val arr = arrayOf("","")
    		var twoWords = true
		try {
			for (i in 0..1) {
		    		var parsedString = args[i]
		       		/*println("The parsed double is $parsedDouble")*/
				arr[i] = parsedString
		        }
       		} catch (nfe: NumberFormatException) {
       			println("Cannot be made to double.")
       			twoWords = false
       		 }
       		 if (twoWords == true) {
       		 	var x = arr[0]+","+arr[1]
				if (arr[0] anagramOf arr[1]) {
					println("Anagrams: $x")
				}
				else {
					println("Not an anagram")
				}
       		 	
       		}
	} else {
		exitProcess(1)
	}
}
