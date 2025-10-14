
Files:


How to compile and run (PowerShell on Windows):

```powershell
# Compile
javac src/Main.java -d out

# Run with defaults
java -cp out Main

# Run with two numbers
java -cp out Main 10 20
```

Notes:
 
Hex to ASCII conversion

```powershell
# Convert a hex string to ASCII (no spaces needed)
javac src/Main.java -d out; java -cp out Main 48656c6c6f

# Or provide hex with spaces
java -cp out Main "48 65 6c 6c 6f"

# Expected output: Hex -> ASCII: Hello
```
