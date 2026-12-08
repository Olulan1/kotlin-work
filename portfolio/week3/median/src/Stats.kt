
fun median(list: List<Float> ): Pair<Float, Float?> {
	val emptyList = list.isEmpty()
	if (emptyList) throw IllegalArgumentException("Empty list.")
	var x = 0
	var listFloatPair = Pair(3.14f,3.14f)
	var listFloatNullPair = Pair(3.14f,null)
	if (list.size % 2 == 0) {
		listFloatPair = Pair(list.sorted()[(list.size/2)-1], list.sorted()[list.size/2])
		x = 0
	} else {
		listFloatNullPair = Pair(list.sorted()[(list.size-1)/2],null)
		x = 1
	}
	if (x==0) {
		return listFloatPair
	} else {
		return listFloatNullPair
	}
}
