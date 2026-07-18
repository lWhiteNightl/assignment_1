
# Data Design Documentation

**1. What data structure did you use to store the lines read from the input file?**
The original lines are stored in a `List<String>`

**2. What data structure did you use to store the circularly shifted lines (or their indexes)?**
The circularly shifted lines are stored in a `List<ShiftedLine>`. Each ShiftedLine object stores its own original line index as an int. 

**3. What data structure did you use to store the sorted lines (or their indexes)?**
Sorting is done in an existing `List<ShiftedLine>`. For the Keyword Index, keywords are automatically sorted alphabetically by a TreeMap, and their line numbers are kept in numerical order by a TreeSet

# KWIC (Key Word in Context) System

## How to compile the program
Go to the root of the project directory and run:
`javac -d out src/*.java`

## How to run the program
After compiling, run the program by providing an input text file:
`java -cp out Main inputs/sample.txt`

## How to use the console commands
Once the program is running, it will prompt you for commands:
- `kwic`: 
    - Generate all circular shifts of each sentence.
    - Output all circularly shifted sentences in alphabetical order
    - Append the original line number to each shifted line.
- `search <keyword>`: 
    - The user enters a keyword via the console.
    - The system returns all original sentences containing the keyword.
    - In each returned sentence, the keyword must be highlighted.
    - The system also reports the total number of lines containing the keyword.
- `index`:
    - All keywords are listed in alphabetical order.
    - Each keyword is followed by the line number(s) of the original sentence(s) in which it appears.
    - If a keyword appears in multiple lines, all corresponding line numbers must be listed.
- `quit`: Exits the application.