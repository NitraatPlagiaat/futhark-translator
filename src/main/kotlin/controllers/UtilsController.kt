package org.example.controllers
import org.example.models.mapping.elderFutharkRunes
import org.example.models.mapping.romanToFuthark
import controllers.runeInput

val odinNames: String =
    """Fimbulthulur
    Fjoelnir
    Udhur
    Ulfroegni
    Thekur
    Thudur
    Onski
    Ofnir
    Rognir
    Raudhir
    Grimnir
    Goendlir
    Hlefreyr
    Hangatyr
    Njolstapi
    Naudhvindir
    Jolfudhr
    Jafnhaur
    Atridhir
    Alfadhir
    Sidgrani
    Sigfadhir
    Dughirgjafi
    Dresvarpir
    Bileygur
    Biflidhi
    Margvisir
    Midhvitnis
    Longdungr
    Launhirdir
    Yggr
    Yungir"""

//Get the letter from the corresponding rune
fun getLetterFromRune(value: Char): String {
    val unicodeRunes = elderFutharkRunes.values
    val runeNames = elderFutharkRunes.keys
    val letters = romanToFuthark.keys
    var runeName = ""
    var finalLetter = ""

    for ((index, rune) in unicodeRunes.withIndex()) {
        if (rune == value) {
            runeName = runeNames.elementAt(index)
            break
        }
    }
    for ((index, runeNameInSet) in romanToFuthark.values.withIndex()) {
        if (runeNameInSet == runeName) {
            finalLetter = letters.elementAt(index)
            break
        }
    }

    return finalLetter
}