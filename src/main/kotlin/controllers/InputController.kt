package controllers
import org.example.models.mapping.checkWritingRules
import org.example.controllers.getLetterFromRune
import org.example.controllers.odinNames

var skipLetter = false

/*
get input sentence and check the writing rules
based on what comes before and after the current letter
return the converted rune sentence
 */
fun romanInput(input: String): String {
    var futharkConversion = ""
    var text = input.lowercase()

    if (text == "alvader") {
        text = odinNames.lowercase()
    }

    for (letter in text.indices) {
        if (skipLetter){
            skipLetter = false
            continue
        }

        if (text[letter] == ' ') {
            futharkConversion += " "
        }
        else {
            if (text[letter] in 'a'..'z') {
                futharkConversion += checkWritingRules(text, letter)
            }
        }
    }
    return futharkConversion
}

/*
Get input sentence which is written in runes
and return the conversion from runes to roman alphabet
 */
fun runeInput(text: String): String {
    var alphabetConversion = ""
    for (rune in text) {
        if (rune == ' ') {
            alphabetConversion += " "
        }
        alphabetConversion += getLetterFromRune(rune)
    }
    return alphabetConversion
}