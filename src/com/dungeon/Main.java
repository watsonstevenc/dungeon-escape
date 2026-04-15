package com.dungeon;

// Every Java program starts here. The JVM (Java Virtual Machine) looks for this exact signature.
//
// Comparison:
//   Python:      if __name__ == "__main__": main()
//   C#:          static void Main(string[] args) { }
//   JavaScript:  no entry point — just runs top to bottom
//   C/C++:       int main(int argc, char* argv[]) { }
//   Java:        public static void main(String[] args) { }
//
// Key Java specifics:
//   - "public"  → accessible from outside this class (JVM needs to call it)
//   - "static"  → belongs to the class, not an instance (no object needed to call it)
//   - "void"    → no return value (unlike C/C++ which return int)
//   - String[]  → array of strings (command-line arguments), like Python's sys.argv[1:]

public class Main {

    public static void main(String[] args) {
        new Game().start();
    }
}
