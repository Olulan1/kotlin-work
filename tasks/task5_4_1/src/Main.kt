// Task 5.4.1: main program
import kotlin.system.exitProcess
fun main(args: Array<String>) {
	val iteration = args.size
	val index = iteration-1
	
	if (iteration > 0) {
		val arr = arrayOf(0)
    	// var xVals = true
		for (i in 0..index) {
			println("Index: $i")
			var parsedVal = args[i]
			try {
				println(args[i].isTooLong())
			} catch (nfe: NumberFormatException) {
				print("Not a string. \n Converting...")
				println(args[i].isTooLong())
			}
			/*if (xVals == true) {
				print("That's a string")
			} else {
				print("That's either not a string or too short.")
			}
			xVals = true*/
		}
	}
	else {
		println("No String entered! String required on command line!")
		exitProcess(1)
	}
}