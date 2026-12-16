// COMP2850 Portfolio: Week 3
// Tests for median()

import io.kotest.core.spec.style.FreeSpec
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.floats.plusOrMinus

const val tolerance = 0.000001f

@Suppress("Unused")
class MedianTest : FreeSpec({
    "Exception when size=0" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    // Write four more tests here
    
    "Validate for list size 1" {
    	median(listOf(1f)) shouldBe 1f
    }
    "Validate correct median for an odd length list" {
    	median(listOf(8f, 3f, 1f, 6f, 4f)) shouldBe 4f
    }
    "Validate correct median for an even length list" {
    	median(listOf(2f, 5f, 3f, 6f)) shouldBe 4f plusOrMinus tolerance
    }
    "Check to see if order matters" {
    	median(listOf(8f, 2f, 5f, 1f, 4f, 3f).shuffled()) shouldBe 3.5f plusOrMinus tolerance
    }
})
