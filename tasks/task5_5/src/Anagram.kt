// Task 5.1.1: anagrams() function

infix fun String.anagramOf(first: String): Boolean {

    if (first.length != this.length) {

        return false

    }

    val firstChars = first.lowercase().toList().sorted()

    val theseChars = this.lowercase().toList().sorted()

    return firstChars == theseChars

}
