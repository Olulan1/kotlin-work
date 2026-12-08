// COMP2850 Portfolio: Week 2
// Function to redact sensitive information in a string

fun redact(whole: String, part:String, replacement:Char='X'): String {
	var returnVal = ""
	if (whole.contains(part)) {
		 var partLen = part.length
		 partLen = partLen-1
		 var redaction = ""
		 for (i in 0..partLen) {
		 	redaction+=replacement.toString()
		 }
		 returnVal = whole.replace(part, redaction)
	} else {
		returnVal = whole
	}
	return returnVal
}
