// COMP2850 Portfolio: Week 2
// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here
fun isValidTriangle(shape: Triangle): Boolean {
	val (s1, s2, s3) = shape
	var isIt = false
	if ( ((s1+s2)>s3) && ((s2+s3)>s1) && ((s1+s3)>s2)) {
		isIt = true
	} else {
		isIt = false
	}
	return isIt
}
fun triangleArea(shape: Triangle): Double {
	if (!isValidTriangle(shape)) { // could use require check
		throw IllegalArgumentException("This ain't a triangle!")
	}
	val (s1,s2,s3) = shape
	var s = (s1+s2+s3)
	s = s*0.5
	s = sqrt(s*(s-s1)*(s-s2)*(s-s3))
	return s
}
