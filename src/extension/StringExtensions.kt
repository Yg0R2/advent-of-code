package extension
private const val ESCAPE = '\u001B'
private const val RESET = "$ESCAPE[0m"

fun String.green(): String =
    "$ESCAPE[32m$this$RESET"

fun String.lightGray(): String =
    "$ESCAPE[37m$this$RESET"

fun String.red(): String =
    "$ESCAPE[31m$this$RESET"

fun String.yellow(): String =
    "$ESCAPE[33m$this$RESET"
