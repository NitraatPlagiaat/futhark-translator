package org.example
import org.example.models.mapping.printFuthark
import controllers.romanInput
import controllers.runeInput
import java.lang.NumberFormatException
import kotlin.system.exitProcess

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//Show a multiple choice menu and let the user interat with it.
fun main() {
    print("Welcome to Rúnatýr\n")
    println()
    while (true) {

        print("""Make a choice:
            |1: Convert from alphabet to runes (Elder Futhark)
            |2: Convert from runes (Elder Futhark) to alphabet
            |3: Show the Elder Futhark runes
            |4: About
            |5: Exit program
            |
        """.trimMargin())
        print("Enter your choice: ")

        val choice: Int = try {
            readln().toInt()
        } catch(e: NumberFormatException) {
            0
        }

        when (choice) {
            1 -> alphabetToRunes()
            2 -> runesToAlphabet()
            3 -> printFuthark()
            4 -> about()
            5 -> exitProcess(0)
            else -> print("You didn't type in a number\n\n")
        }
    }
}

//Start the alphabet to runes converter
fun alphabetToRunes() {
    print("You are now converting alphabet to runes. To go back to the main menu, type ~\n")
    while (true) {
        print("Write text to convert to Elder Futhark: ")

        val text: String = readln()

        if (text == "~") { break }

        println(romanInput(text.lowercase()))
    }
}

//Start the rnues to alphabet converter
fun runesToAlphabet() {
    print("You are now converting runes to alphabet. To go back to the main menu, type ~\n")
    while (true) {
        print("Paste runic text to convert back to alphabet: ")

        val text: String = readln()

        if (text == "~") { break }

        println(runeInput(text))
    }
}

//Show the about page saying about the developer and the program information
fun about() {
    val aboutInfo = """
        |________________________________
        |ABOUT
        |
        |Rúnatýr
        |Programmed by Yirnick van Dijk
        |program version: 0.2-FEHU
        |________________________________
    """.trimMargin()

    println(aboutInfo)
}