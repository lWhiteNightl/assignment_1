@startuml

abstract class InputReader {
    {abstract} +readLines(aFilePath: String, aStorage: LineStorage): void
}

class TxtInputReader {
    + {static} RESET: String
    + {static} RED: String
    +readLines(aFilePath: String, aStorage: LineStorage): void
}


class LineStorage {
    -lines: List<String>
    +getLineText(aLineIndex: int): String
    +addLineText(aText: String): void
    +getLineCount(): int
}

class LineShifter {
    -shiftedLines: List<ShiftedLine>
    +shiftLineWords(aStorage: LineStorage): void
    +getShiftedLines(): List<ShiftedLine>
}


class ShiftedLine {
    -shiftedText: String
    -originalIndex: int
    +ShiftedLine(aShiftedText: String, anOriginalIndex: int)
    +getShiftedText(): String
    +getOriginalIndex(): int
    +compareTo(aShiftedLine: ShiftedLine): int
}


class KeywordIndex {
    -mapIndex: Map<String, Set<Integer>>
    +KeywordIndex()
    +buildIndex(aStorage: LineStorage): void
    +searchKeyword(aKeyword: String, aStorage: LineStorage): List<String>
    +getMapIndex(): Map<String, Set<Integer>>
}

abstract class Sorter {
    {abstract} +sortLines(aList: List<ShiftedLine>): void
}

class AlphabeticalSorter {
    +sortLines(aList: List<ShiftedLine>): void
}


abstract class OutputWriter {
    {abstract} +writeKwic(aSortedLines: List<ShiftedLine>): void
    {abstract} +writeSearch(aKeyword: String, aResults: List<String>): void
    {abstract} +writeIndex(anIndexMap: Map<String, Set<Integer>>): void
    {abstract} +writeMessage(aMessage: String): void
}

class ConsoleOutputWriter {
    + {static} BOLD: String
    + {static} RESET: String
    +writeKwic(aSortedLines: List<ShiftedLine>): void
    +writeSearch(aKeyword: String, aResults: List<String>): void
    +writeIndex(anIndexMap: Map<String, Set<Integer>>): void
    +writeMessage(aMessage: String): void
}
OutputWriter <|-- ConsoleOutputWriter

class Main {
    + {static} main(args: String[]): void
    - {static} processCommands(aStorage: LineStorage, aShifter: LineShifter, anIndex: KeywordIndex, aSorter: Sorter, aWriter: OutputWriter): void
}

' Relationships & Dependencies
Main --> InputReader
Main --> LineStorage
Main --> LineShifter
Main --> KeywordIndex
Main --> Sorter
Main --> OutputWriter

LineShifter *-- ShiftedLine
LineShifter ..> LineStorage

KeywordIndex ..> LineStorage

InputReader ..> LineStorage
TxtInputReader ..> LineStorage

Sorter ..> ShiftedLine
AlphabeticalSorter ..> ShiftedLine

OutputWriter ..> ShiftedLine
ConsoleOutputWriter ..> ShiftedLine

Sorter <|-- AlphabeticalSorter
InputReader <|-- TxtInputReader

note left of InputReader
  Create a subclass to handle input format changes.
end note

note left of KeywordIndex
  Create a method in KeywordIndex to handle index generation policy changes.
end note

note left of Sorter
  Create a subclass to handle alphabetizing policy changes.
end note

note left of OutputWriter
  Create a subclass to handle output method changes in the future.
end note

@enduml