//============================================================================
// Name        : Assignment 2.cpp
// Author      : Anita Rashidian
// Course      : CSC 450 - Module 2 Critical Thinking
// Description : Reads two strings from the user, concatenates them, and
//               prints the result. Repeats 3 times for strings of
//               different lengths.
//============================================================================

#include <iostream>
#include <string>
#include <cstdlib>   // for exit()

using namespace std;

// Number of times the user is asked for two strings
const int NUM_ROUNDS = 3;

// Largest string length accepted, to limit memory use from huge input
const size_t MAX_LENGTH = 1000;

// Reads one line of text from the user and keeps asking until it is valid
string readString(const string& prompt) {
    string input;

    while (true) {
        cout << prompt;

        // getline reads the whole line, including spaces
        if (!getline(cin, input)) {
            // Input stream closed or failed, stop asking
            cout << endl << "No more input. Ending program." << endl;
            exit(1);
        }

        if (input.empty()) {
            cout << "Input cannot be empty. Please try again." << endl;
        } else if (input.length() > MAX_LENGTH) {
            cout << "Input is too long (max " << MAX_LENGTH
                 << " characters). Please try again." << endl;
        } else {
            return input;
        }
    }
}

int main() {
    cout << "=== String Concatenation Program ===" << endl;

    for (int round = 1; round <= NUM_ROUNDS; round++) {
        cout << endl << "--- Round " << round << " of " << NUM_ROUNDS << " ---" << endl;

        string firstString = readString("Enter the first string: ");
        string secondString = readString("Enter the second string: ");

        // std::string grows automatically, so there is no buffer overflow
        string combined = firstString + secondString;

        cout << "Concatenated result: " << combined << endl;
        cout << "Length: " << firstString.length() << " + "
             << secondString.length() << " = " << combined.length()
             << " characters" << endl;
    }

    cout << endl << "Program complete." << endl;
    return 0;
}


