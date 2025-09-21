class Assert {
    companion object {
        fun <T>assertThat(expected: T): BaseAssertion<T> = BaseAssertion(expected)
    }
}

class BaseAssertion<T>(private val actual: T) {
    infix fun isEqualTo(expected: T) {
        if (actual != expected) {
            throw AssertionError("Expected <$expected>, but got <$actual>")
        }
    }
}
