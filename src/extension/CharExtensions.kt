package extension

fun Char.repeat(count: Int?): CharSequence? =
    count?.let {
        "".padEnd(count, this)
    }
