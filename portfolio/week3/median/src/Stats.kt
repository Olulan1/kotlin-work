
fun median(list: List<Float> ): Float {
	val emptyList = list.isEmpty()
	if (emptyList) throw IllegalArgumentException("Empty list.")
	var x = 0
	
	if (list.size % 2 == 0) {
		var a = (list.sorted()[(list.size/2)-1] + list.sorted()[list.size/2]) /2
		return a
	} else {
		var a = list.sorted()[(list.size-1)/2]
		return a
	}
	
}
