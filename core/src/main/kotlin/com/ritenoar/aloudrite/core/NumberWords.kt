package com.ritenoar.aloudrite.core

// The English words of a run of ASCII digits, without an "and": "416" is four hundred sixteen. A run that starts with a zero
// before other digits, or that is longer than the names of the thousands reach, is said digit by digit
internal fun numberWordsOf(digits: String): List<String> {
    if (digits.length > MOST_DIGITS_OF_A_NUMBER || (digits.length > 1 && digits.startsWith('0'))) return digits.map { SMALL_NUMBERS[it.digitToInt()] }
    if (digits == "0") return listOf(SMALL_NUMBERS[0])
    val groups = digits.reversed().chunked(DIGITS_OF_A_GROUP) { it.reversed().toString().toInt() }
    return groups.indices.reversed().flatMap { index -> groupWordsOf(groups[index], NAMES_OF_THE_THOUSANDS[index]) }
}

private fun groupWordsOf(group: Int, name: String?): List<String> =
    if (group == 0) emptyList() else wordsBelowAThousand(group) + listOfNotNull(name)

private fun wordsBelowAThousand(number: Int): List<String> {
    val hundreds = if (number >= 100) listOf(SMALL_NUMBERS[number / 100], "hundred") else emptyList()
    return hundreds + wordsBelowAHundred(number % 100)
}

private fun wordsBelowAHundred(number: Int): List<String> = when {
    number == 0 -> emptyList()
    number < SMALL_NUMBERS.size -> listOf(SMALL_NUMBERS[number])
    number % 10 == 0 -> listOf(TENS[number / 10 - 2])
    else -> listOf(TENS[number / 10 - 2], SMALL_NUMBERS[number % 10])
}

private val SMALL_NUMBERS = listOf(
    "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
    "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen",
)

private val TENS = listOf("twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety")

// The name of each group of three digits from the last, of which the last has none
private val NAMES_OF_THE_THOUSANDS = listOf(null, "thousand", "million", "billion", "trillion", "quadrillion")

private const val DIGITS_OF_A_GROUP = 3

private val MOST_DIGITS_OF_A_NUMBER = NAMES_OF_THE_THOUSANDS.size * DIGITS_OF_A_GROUP
